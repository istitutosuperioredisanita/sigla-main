/*
 * Copyright (C) 2022  Consiglio Nazionale delle Ricerche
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

package it.cnr.contab.web.rest.resource.config00;

import it.cnr.contab.utente00.nav.ejb.GestioneLoginComponentSession;
import it.cnr.contab.utenze00.bp.CNRUserContext;
import it.cnr.contab.utenze00.bulk.UtenteBulk;
import it.cnr.contab.utenze00.bulk.Utente_unita_ruoloBulk;
import it.cnr.contab.web.rest.config.SIGLARoles;
import it.cnr.contab.web.rest.exception.InvalidPasswordException;
import it.cnr.contab.web.rest.exception.UnprocessableEntityException;
import it.cnr.contab.web.rest.local.config00.AccountLocal;
import it.cnr.contab.web.rest.model.AccountDTO;
import it.cnr.contab.web.rest.model.PasswordDTO;
import it.cnr.contab.web.rest.resource.util.AbstractResource;
import it.cnr.jada.ejb.CRUDComponentSession;
import it.cnr.jada.util.ejb.EJBCommonServices;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.wildfly.security.auth.server.SecurityDomain;
import org.wildfly.security.auth.server.SecurityIdentity;
import org.wildfly.security.authz.Attributes;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Stateless
public class AccountResource implements AccountLocal {
    public static final String FIND_UTENTE_BY_UID = "findUtenteByUID";
    private final Logger LOGGER = LoggerFactory.getLogger(AccountResource.class);
    @Context
    SecurityContext securityContext;

    @EJB
    CRUDComponentSession crudComponentSession;
    @EJB
    private GestioneLoginComponentSession gestioneLoginComponentSession;

    public AccountDTO getAccountDTO(HttpServletRequest request) throws Exception {
        CNRUserContext userContext = AbstractResource.getUserContext(securityContext, request);

        Attributes ldapAttributes = Optional.ofNullable(SecurityDomain.getCurrent())
                .map(SecurityDomain::getCurrentSecurityIdentity)
                .map(SecurityIdentity::getAttributes)
                .orElse(Attributes.EMPTY);

        /*
        TODO KEYCLOAK WILDFLY
        final Optional<KeycloakPrincipal> keycloakPrincipal = Optional.ofNullable(securityContext.getUserPrincipal())
                .filter(KeycloakPrincipal.class::isInstance)
                .map(KeycloakPrincipal.class::cast);

         */

        AccountDTO accountDTO = null;
        if (ldapAttributes.containsKey("mail")) {
            LOGGER.info("Try to find user: {}", securityContext.getUserPrincipal().getName());
            final List<UtenteBulk> findUtenteByUID = crudComponentSession.find(
                    userContext,
                    UtenteBulk.class,
                    FIND_UTENTE_BY_UID,
                    userContext,
                    securityContext.getUserPrincipal().getName()
            );
            final Optional<UtenteBulk> utenteBulk1 = findUtenteByUID.stream().findFirst();
            if (utenteBulk1.isPresent()) {
                accountDTO = new AccountDTO(utenteBulk1.get());
                accountDTO.setLogin(securityContext.getUserPrincipal().getName());
                accountDTO.setUsers(findUtenteByUID.stream().map(AccountDTO::new).collect(Collectors.toList()));
                accountDTO.setEmail(ldapAttributes.getFirst("mail"));
                accountDTO.setFirstName(ldapAttributes.getFirst("cnrnome"));
                accountDTO.setLastName(ldapAttributes.getFirst("cnrcognome"));
                accountDTO.setLdap(Boolean.TRUE);
                accountDTO.setAbilitatoLdap(Boolean.TRUE);
                accountDTO.setUtenteMultiplo(findUtenteByUID.size() > 1);
            } else {
                LOGGER.warn("User {} not found!", securityContext.getUserPrincipal().getName());
                request.logout();
                throw new UnprocessableEntityException("");
            }
        /*
        TODO KEYCLOAK WILDFLY
        } else if (keycloakPrincipal.isPresent()) {
            final IDToken idToken = Optional.ofNullable(keycloakPrincipal.get().getKeycloakSecurityContext().getIdToken())
                    .orElse(keycloakPrincipal.get().getKeycloakSecurityContext().getToken());
            final String uid = Optional.ofNullable(idToken.getOtherClaims())
                    .flatMap(stringObjectMap -> Optional.ofNullable(stringObjectMap.get(SpringUtil.getBean(UtilService.class).getPreferredUsername())))
                    .filter(String.class::isInstance)
                    .map(String.class::cast)
                    .orElse(idToken.getPreferredUsername());
            final List<UtenteBulk> findUtenteByUID = crudComponentSession.find(
                    userContext,
                    UtenteBulk.class,
                    FIND_UTENTE_BY_UID,
                    userContext,
                    uid
            );
            final Optional<UtenteBulk> utenteBulk1 = findUtenteByUID.stream().findFirst();
            if (!utenteBulk1.isPresent()) {
                throw new UnprocessableEntityException(idToken);
            }
            accountDTO = new AccountDTO(utenteBulk1.get());
            accountDTO.setLogin(idToken.getPreferredUsername());
            accountDTO.setUsers(findUtenteByUID.stream().map(utenteBulk -> new AccountDTO(utenteBulk)).collect(Collectors.toList()));
            accountDTO.setEmail(idToken.getEmail());
            accountDTO.setFirstName(idToken.getGivenName());
            accountDTO.setLastName(idToken.getFamilyName());
            accountDTO.setUtenteMultiplo(findUtenteByUID.size() > 1);
            accountDTO.setLdap(Boolean.TRUE);
            accountDTO.setAbilitatoLdap(gestioneLoginComponentSession.isUtenteAbilitatoLdap(userContext, uid, Boolean.TRUE));

         */
        } else {
            final UtenteBulk utenteBulk = (UtenteBulk) crudComponentSession.findByPrimaryKey(
                    userContext,
                    new UtenteBulk(securityContext
                            .getUserPrincipal()
                            .getName()
                            .toUpperCase()
                    )
            );
            accountDTO = new AccountDTO(utenteBulk);
            accountDTO.setLogin(securityContext.getUserPrincipal().getName());
            accountDTO.setUsers(Stream.of(utenteBulk).map(AccountDTO::new).collect(Collectors.toList()));
            accountDTO.setLdap(Boolean.FALSE);
            accountDTO.setAbilitatoLdap(Boolean.FALSE);
            accountDTO.setUtenteMultiplo(Boolean.FALSE);
        }
        /**
         * Cerco il ruoli assegnati all'utenza
         */
        final List<Utente_unita_ruoloBulk> ruoli = ((List<?>) crudComponentSession.find(
                        userContext,
                        Utente_unita_ruoloBulk.class,
                        "findRuoliByCdUtente",
                        userContext,
                        accountDTO.getUsername(),
                        null))
                .stream()
                .map(Utente_unita_ruoloBulk.class::cast)
                .toList();
        accountDTO.setApplicationRole(ruoli
                .stream()
                .map(Utente_unita_ruoloBulk::getCd_ruolo)
                .map(s -> String.format("APPLICATION_ROLE_%s", s))
                .distinct()
                .toList());
        accountDTO.setUoResponsabile(ruoli
                .stream()
                .filter(r -> SIGLARoles.RESPONSABILE_UO.equals(r.getCd_ruolo()))
                .map(Utente_unita_ruoloBulk::getCd_unita_organizzativa)
                .distinct()
                .sorted()
                .toList());
        accountDTO.setEsercizio(userContext.getEsercizio());
        accountDTO.setCds(userContext.getCd_cds());
        accountDTO.setUo(userContext.getCd_unita_organizzativa());
        accountDTO.setCdr(userContext.getCd_cdr());
        return accountDTO;
    }

    @Override
    public Response get(HttpServletRequest request) throws Exception {
        try {
            if (Optional.ofNullable(securityContext.getUserPrincipal()).isPresent())
                return Response.status(Response.Status.OK).entity(getAccountDTO(request)).build();
            return Response.status(Response.Status.UNAUTHORIZED).build();
        } catch (UnprocessableEntityException _ex) {
            return Response.status(422).entity(_ex.getEntity()).build();
        }
    }

    @Override
    public Response getUsername(HttpServletRequest request, String username) throws Exception {
        if (Optional.ofNullable(securityContext.getUserPrincipal()).isPresent()) {
            final AccountDTO accountDTO = getAccountDTO(request);
            accountDTO.changeUsernameAndAuthority(username);
            return Response.status(Response.Status.OK).entity(accountDTO).build();
        }
        return Response.status(Response.Status.UNAUTHORIZED).build();
    }

    @Override
    public Response changePassword(HttpServletRequest request, PasswordDTO passwordDTO) throws Exception {
        CNRUserContext userContext = AbstractResource.getUserContext(securityContext, request);
        final String newPassword = Optional.ofNullable(passwordDTO.getNewPassword())
                .filter(s -> s.length() >= 4)
                .filter(s -> s.length() < 50)
                .orElseThrow(() -> new InvalidPasswordException(passwordDTO.getNewPassword()));
        final UtenteBulk utente = (UtenteBulk) crudComponentSession.findByPrimaryKey(
                userContext,
                new UtenteBulk(securityContext
                        .getUserPrincipal()
                        .getName()
                        .toUpperCase()
                )
        );
        byte[] buser = utente.getCd_utente().getBytes();
        byte[] bpassword = newPassword.toUpperCase().getBytes();
        byte h = 0;
        for (int i = 0; i < bpassword.length; i++) {
            h = (byte) (bpassword[i] ^ h);
            for (int j = 0; j < buser.length; j++)
                bpassword[i] ^= buser[j] ^ h;
        }
        utente.setPassword(Base64.getEncoder().encodeToString(bpassword));
        utente.setDt_ultima_var_password(EJBCommonServices.getServerTimestamp());
        utente.setToBeUpdated();
        crudComponentSession.modificaConBulk(userContext, utente);
        return Response.ok().build();
    }
}
