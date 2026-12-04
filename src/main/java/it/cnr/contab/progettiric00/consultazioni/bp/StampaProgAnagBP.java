/*
 * Copyright (C) 2019  Consiglio Nazionale delle Ricerche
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

package it.cnr.contab.progettiric00.consultazioni.bp;

import it.cnr.contab.doccont00.consultazioni.bulk.FlussiDiCassaDtoBulk;
import it.cnr.contab.prevent01.consultazioni.ejb.ConsPDGPDipfoComponentSession;
import it.cnr.contab.progettiric00.consultazioni.ejb.ConsProgEcoVociGaeComponentSession;
import it.cnr.contab.progettiric00.core.bulk.Progetto_anagraficoBulk;

import it.cnr.contab.progettiric00.ejb.ProgettoRicercaComponentSession;
import it.cnr.contab.utenze00.bp.CNRUserContext;
import it.cnr.jada.action.ActionContext;
import it.cnr.jada.action.BusinessProcessException;
import it.cnr.jada.bulk.OggettoBulk;
import it.cnr.jada.ejb.CRUDComponentSession;
import it.cnr.jada.persistency.sql.CompoundFindClause;
import it.cnr.jada.persistency.sql.SQLBuilder;
import it.cnr.jada.util.RemoteIterator;
import it.cnr.jada.util.action.ConsultazioniBP;

import java.util.Optional;


public class StampaProgAnagBP extends ConsultazioniBP
{
	public CRUDComponentSession createComponentSession() throws BusinessProcessException {
		return (ConsProgEcoVociGaeComponentSession) createComponentSession("CNRPROGETTIRIC00_EJB_ConsProgEcoVociGaeComponentSession", ConsProgEcoVociGaeComponentSession.class);
	}

	protected void init(it.cnr.jada.action.Config config, it.cnr.jada.action.ActionContext context)
			throws BusinessProcessException {
		try {
			CompoundFindClause clauses = new CompoundFindClause();
			int annoSelezionato = CNRUserContext.getEsercizio(context.getUserContext()).intValue();
			clauses.addClause("AND","esercizio", SQLBuilder.EQUALS, annoSelezionato);
			setBaseclause(clauses);
			setColumns(it.cnr.jada.bulk.BulkInfo.getBulkInfo(Progetto_anagraficoBulk.class).getColumnFieldPropertyDictionary("stampa_anag_prog"));
			super.init(config,context);
		} catch (Throwable e) {
			throw new BusinessProcessException(e);
		}
	}

	public RemoteIterator search(ActionContext context, CompoundFindClause compoundfindclause, OggettoBulk oggettobulk) throws BusinessProcessException {
		try {
			setFindclause(compoundfindclause);
			return createProgettoRicercaComponentSession().findAnagraficheProgetti(context.getUserContext(),compoundfindclause);
		}catch(Throwable e) {
			throw new BusinessProcessException(e);
		}
	}

	public void openIterator(it.cnr.jada.action.ActionContext context) throws it.cnr.jada.action.BusinessProcessException {
		try	{

			setIterator(context,createProgettoRicercaComponentSession().findAnagraficheProgetti(context.getUserContext(),getBaseclause()));
		}catch(Throwable e) {
			throw new BusinessProcessException(e);
		}
	}

	public ProgettoRicercaComponentSession createProgettoRicercaComponentSession() throws jakarta.ejb.EJBException,java.rmi.RemoteException {

		return (ProgettoRicercaComponentSession)it.cnr.jada.util.ejb.EJBCommonServices.createEJB("CNRPROGETTIRIC00_EJB_ProgettoRicercaComponentSession", ProgettoRicercaComponentSession.class);
	}


}
