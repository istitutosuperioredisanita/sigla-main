/*
 * Copyright (C) 2026  Consiglio Nazionale delle Ricerche
 *
 *     This program is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU Affero General Public License as
 *     published by the Free Software Foundation, either version 3 of the
 *     License, or (at your option) any later version.
 *
 *     This program is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU Affero General Public License for more details.
 *
 *     You should have received a copy of the GNU Affero General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package it.cnr.contab.web.rest.resource.util;

import it.cnr.contab.utenze00.bp.CNRUserContext;
import it.cnr.contab.utenze00.bulk.Utente_unita_ruoloBulk;
import it.cnr.contab.web.rest.config.SIGLARoles;
import it.cnr.contab.web.rest.exception.RestException;
import it.cnr.jada.action.HttpActionContext;
import it.cnr.jada.ejb.CRUDComponentSession;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Regole di visibilità dei servizi del cruscotto.
 * <p>
 * Gli utenti con uno dei ruoli di "visione completa" (es. SUPER) vedono i dati di tutto l'Ente.
 * Gli utenti con il solo ruolo {@link SIGLARoles#RESPONSABILE_UO} vedono esclusivamente i dati
 * dell'Unità Organizzativa presente nel contesto, a condizione che il ruolo sia loro assegnato
 * proprio su quella UO (tabella UTENTE_UNITA_RUOLO).
 * <p>
 * La UO di contesto è letta dall'header {@code X-sigla-cd-unita-organizzativa}; se assente
 * si usa quella del contesto salvato in sessione.
 */
public final class ResponsabileUOHelper {

    public static final String FIND_RUOLI_BY_CD_UTENTE = "findRuoliByCdUtente";

    private ResponsabileUOHelper() {
    }

    /**
     * @param ruoliVisioneCompleta ruoli che consentono di vedere i dati senza restrizioni
     * @return {@link Optional#empty()} se l'utente non ha restrizioni, altrimenti la UO a cui limitare i dati
     * @throws RestException (403) se l'utente non ha un ruolo di visione completa e non è RESPONSABILE_UO
     *                       della UO di contesto, o se la UO di contesto non è valorizzata
     */
    public static Optional<String> uoVincolata(CRUDComponentSession crudComponentSession,
                                               CNRUserContext userContext,
                                               HttpServletRequest request,
                                               String... ruoliVisioneCompleta) throws Exception {
        final List<Utente_unita_ruoloBulk> ruoli = crudComponentSession.find(
                userContext,
                Utente_unita_ruoloBulk.class,
                FIND_RUOLI_BY_CD_UTENTE,
                userContext,
                userContext.getUser(),
                null
        );
        final Set<String> completi = Set.of(ruoliVisioneCompleta);
        if (ruoli.stream().map(Utente_unita_ruoloBulk::getCd_ruolo).anyMatch(completi::contains)) {
            return Optional.empty();
        }
        final String uo = uoContesto(userContext, request)
                .orElseThrow(() -> new RestException(Response.Status.FORBIDDEN,
                        "Unità Organizzativa di contesto non valorizzata: selezionarla prima di accedere al cruscotto."));
        final boolean responsabile = ruoli.stream()
                .anyMatch(r -> SIGLARoles.RESPONSABILE_UO.equals(r.getCd_ruolo()) && uo.equals(r.getCd_unita_organizzativa()));
        if (!responsabile) {
            throw new RestException(Response.Status.FORBIDDEN,
                    "L'utente " + userContext.getUser() + " non ha il ruolo " + SIGLARoles.RESPONSABILE_UO +
                            " sull'Unità Organizzativa " + uo + ".");
        }
        return Optional.of(uo);
    }

    /**
     * Restituisce la UO da usare come filtro: quella vincolata se presente, altrimenti quella richiesta.
     */
    public static String uoFiltro(Optional<String> uoVincolata, String uoRichiesta) {
        return uoVincolata.orElse(uoRichiesta);
    }

    private static Optional<String> uoContesto(CNRUserContext userContext, HttpServletRequest request) {
        return Optional.ofNullable(userContext.getCd_unita_organizzativa())
                .filter(s -> !s.isBlank())
                .or(() -> Optional.ofNullable(request)
                        .map(r -> r.getSession(false))
                        .map(session -> HttpActionContext.getUserContext(session))
                        .map(uc -> CNRUserContext.getCd_unita_organizzativa(uc))
                        .filter(s -> !s.isBlank()));
    }
}
