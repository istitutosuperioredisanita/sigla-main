/*
 * Copyright (C) 2020  Consiglio Nazionale delle Ricerche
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

package it.cnr.contab.ordmag.magazzino.comp;

import it.cnr.contab.anagraf00.core.bulk.TerzoBulk;
import it.cnr.contab.anagraf00.ejb.TerzoComponentSession;
import it.cnr.contab.docamm00.docs.bulk.Fattura_passivaBulk;
import it.cnr.contab.docamm00.docs.bulk.Fattura_passivaHome;
import it.cnr.contab.docamm00.tabrif.bulk.*;
import it.cnr.contab.inventario00.docs.bulk.Transito_beni_ordiniBulk;
import it.cnr.contab.inventario00.tabrif.bulk.*;
import it.cnr.contab.ordmag.magazzino.bulk.LottoMagBulk;
import it.cnr.contab.ordmag.magazzino.bulk.LottoMagHome;
import it.cnr.contab.ordmag.magazzino.bulk.MovimentiMagBulk;
import it.cnr.contab.ordmag.ordini.bulk.*;
import it.cnr.contab.ordmag.ordini.dto.ImportoOrdine;
import it.cnr.contab.ordmag.ordini.dto.ParametriCalcoloImportoOrdine;
import it.cnr.contab.ordmag.ordini.ejb.OrdineAcqComponentSession;
import it.cnr.contab.util.Utility;
import it.cnr.jada.UserContext;
import it.cnr.jada.bulk.OggettoBulk;
import it.cnr.jada.comp.CRUDComponent;
import it.cnr.jada.comp.ComponentException;
import it.cnr.jada.comp.ICRUDMgr;
import it.cnr.jada.persistency.IntrospectionException;
import it.cnr.jada.persistency.PersistencyException;
import it.cnr.jada.persistency.sql.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class TransitoBeniOrdiniComponent extends CRUDComponent implements ICRUDMgr, Cloneable, Serializable {
	@Override
	public OggettoBulk inizializzaBulkPerRicerca(UserContext usercontext, OggettoBulk oggettobulk) throws ComponentException {
		Transito_beni_ordiniBulk bene = (Transito_beni_ordiniBulk)super.inizializzaBulkPerRicerca(usercontext, oggettobulk);
		try{
			bene.setCondizioni(getHome(usercontext, Condizione_beneBulk.class).findAll());
		} catch ( PersistencyException pe){
			throw new it.cnr.jada.comp.ComponentException(pe);
		}
		try{
			bene.setInventario(caricaInventario(usercontext));
		}
		catch(it.cnr.jada.persistency.PersistencyException pe){
		}
		catch (it.cnr.jada.persistency.IntrospectionException ie){
		}
		return bene;
	}
	@Override
	public OggettoBulk inizializzaBulkPerModifica(UserContext usercontext, OggettoBulk oggettobulk) throws ComponentException {
		Transito_beni_ordiniBulk bene = (Transito_beni_ordiniBulk)super.inizializzaBulkPerModifica(usercontext, oggettobulk);
		try{
			Tipo_ammortamentoHome tipo_ammortamentoHome = (Tipo_ammortamentoHome)getHome(usercontext, Tipo_ammortamentoBulk.class);
			bene.setTi_ammortamenti(((Tipo_ammortamentoHome)getHome(usercontext, Tipo_ammortamentoBulk.class)).findTipiAmmortamentoFor(usercontext, bene.getMovimentiMag().getLottoMag().getBeneServizio().getCategoria_gruppo()));
			if (bene.getTi_ammortamento() != null && bene.getTi_ammortamenti() != null){
				for (Object obj : bene.getTi_ammortamenti()){
					Tipo_ammortamentoBulk tipo = (Tipo_ammortamentoBulk)obj;
					if (tipo.getTi_ammortamento().equals(bene.getTi_ammortamento())){
						bene.setTipo_ammortamento(tipo);
						break;
					}
				}
			}
			try {
				if (Utility.createConfigurazioneCnrComponentSession().isGestioneEtichettaInventarioBeneAttivo(usercontext))
				{
					if(bene.getCd_condizione_bene() == null){
						if(bene.getCondizioneBene()==null) {
							bene.setCondizioneBene(new Condizione_beneBulk());
						}
						bene.setCd_condizione_bene("4");
					}


				}
			} catch (RemoteException | ComponentException e) {

			}

		} catch (PersistencyException | IntrospectionException pe){
			throw new it.cnr.jada.comp.ComponentException(pe);
		}
		return bene;
	}
	public Id_inventarioBulk caricaInventario(UserContext aUC)
			throws ComponentException,
			it.cnr.jada.persistency.PersistencyException,
			it.cnr.jada.persistency.IntrospectionException
	{

		Id_inventarioHome inventarioHome = (Id_inventarioHome) getHome(aUC, Id_inventarioBulk.class);
		Id_inventarioBulk inventario = inventarioHome.findInventarioFor(aUC,false);

		// NON ESISTE UN INVENTARIO ASSOCIATO ALLA UO DI SCRIVANIA
		if (inventario == null)
			throw new it.cnr.jada.comp.ApplicationException("Attenzione: non esiste alcun inventario associato alla UO");


		return inventario;
	}

	@Override
	public OggettoBulk modificaConBulk(UserContext usercontext, OggettoBulk oggettobulk) throws ComponentException {
		Transito_beni_ordiniBulk bulk = (Transito_beni_ordiniBulk)oggettobulk;
		if (bulk.getTipo_ammortamento() != null){
			bulk.setTi_ammortamento(bulk.getTipo_ammortamento().getTi_ammortamento());
		}
		bulk = (Transito_beni_ordiniBulk)super.modificaConBulk(usercontext, oggettobulk);
		return bulk;
	}

	protected void validaModificaConBulk(UserContext usercontext, OggettoBulk oggettobulk) throws ComponentException {
		super.validaCreaModificaConBulk(usercontext, oggettobulk);
		Transito_beni_ordiniBulk bulk = (Transito_beni_ordiniBulk)oggettobulk;

		if(bulk.getFl_transito_canc() && (bulk.getNota_canc()== null ||bulk.getNota_canc().isEmpty())){
			throw new it.cnr.jada.comp.ApplicationException("Attenzione: per cancellare il bene dal transito è necessario impostare la nota di cancellazione");
		}

	}

	public void gestioneTransitoInventario(UserContext userContext, MovimentiMagBulk movimentoCarico)  throws ComponentException  {
		try {
			Bene_servizioHome bene_servizioHome = (Bene_servizioHome)getHome(userContext, Bene_servizioBulk.class);
			Bene_servizioBulk bene_servizioBulk = (Bene_servizioBulk)bene_servizioHome.findByPrimaryKey(movimentoCarico.getLottoMag().getBeneServizio());
			if (bene_servizioBulk.getFl_gestione_inventario()){
				List<Transito_beni_ordiniBulk> beneList = new ArrayList<>();

				OrdineAcqHome ordineAcqHome = (OrdineAcqHome)getHome(userContext, OrdineAcqBulk.class);
				OrdineAcqBulk ordineAcqBulk = (OrdineAcqBulk) ordineAcqHome.findByPrimaryKey(movimentoCarico.getLottoMag().getOrdineAcqConsegna().getOrdineAcqRiga().getOrdineAcq());

				for (int i = 0; i < movimentoCarico.getQuantita().intValue(); i++){
					Transito_beni_ordiniBulk bene = new Transito_beni_ordiniBulk();
					Id_inventarioHome inventarioHome = (Id_inventarioHome) getHome(userContext, Id_inventarioBulk.class);
					Id_inventarioBulk inventario = inventarioHome.findInventarioFor(userContext,false);

					// NON ESISTE UN INVENTARIO ASSOCIATO ALLA UO DI SCRIVANIA
					if (inventario == null)
						throw new it.cnr.jada.comp.ApplicationException("Attenzione: non esiste alcun inventario associato alla UO");
					bene.setInventario(inventario);
					bene.setMovimentiMag(movimentoCarico);
					bene.setStato(Transito_beni_ordiniBulk.STATO_INSERITO);
					LottoMagHome lottoMagHome = (LottoMagHome)getHome(userContext, LottoMagBulk.class);
					LottoMagBulk lottoMagBulk = (LottoMagBulk) lottoMagHome.findByPrimaryKey(movimentoCarico.getLottoMag());
					bene.setDs_bene(bene_servizioBulk.getDs_bene_servizio());
					bene.setDt_acquisizione(movimentoCarico.getDtRiferimento());
					bene.setValore_iniziale(lottoMagBulk.getCostoUnitario().setScale(2, RoundingMode.HALF_UP));
					bene.setTi_commerciale_istituzionale(ordineAcqBulk.getTiAttivita());

					Categoria_gruppo_inventHome catHome = (Categoria_gruppo_inventHome)getHome(userContext, Categoria_gruppo_inventBulk.class);
					Categoria_gruppo_inventBulk cat = (Categoria_gruppo_inventBulk) catHome.findByPrimaryKey(bene.getMovimentiMag().getLottoMag().getBeneServizio().getCategoria_gruppo());

					if (cat != null && cat.getFl_ammortamento()){
						Collection tiAmmortamenti = ((Tipo_ammortamentoHome)getHome(userContext, Tipo_ammortamentoBulk.class)).findTipiAmmortamentoFor(userContext, cat);
						if (tiAmmortamenti != null && tiAmmortamenti.size() == 1){
							Tipo_ammortamentoBulk tipo = (Tipo_ammortamentoBulk)tiAmmortamenti.iterator().next();
							bene.setTi_ammortamento(tipo.getTi_ammortamento());
							bene.setFl_ammortamento(true);
						}
					}
					bene.setToBeCreated();
					beneList.add(bene);
				}

				ImportoOrdine importo = getImportoTotaleOrdinePerMagazzino(userContext, movimentoCarico.getLottoMag().getOrdineAcqConsegna());
				BigDecimal importoTotaleOrdine = importo.getPrezzoUnitario().setScale(2, RoundingMode.HALF_UP);

				BigDecimal importoTotaleTransito = beneList.stream().map(Transito_beni_ordiniBulk::getValore_iniziale).reduce(BigDecimal.ZERO, BigDecimal::add);
				BigDecimal importoDiff = importoTotaleOrdine.subtract(importoTotaleTransito);
				if (importoDiff.compareTo(BigDecimal.ZERO)!=0) {
					//scarico tutto sull'ultimo bene
					Transito_beni_ordiniBulk lastBene = beneList.getLast();
					lastBene.setValore_iniziale(lastBene.getValore_iniziale().add(importoDiff));
				}
				//Creo gli oggetti
				for (Transito_beni_ordiniBulk bene:beneList)
					creaConBulk(userContext, bene);
			}
		} catch (ComponentException | PersistencyException | IntrospectionException e) {
			throw new ComponentException(e);
		}
	}

	private ImportoOrdine getImportoTotaleOrdinePerMagazzino(UserContext userContext, OrdineAcqConsegnaBulk consegna) throws ComponentException {
		try {
			OrdineAcqComponentSession ordineComponent = Utility.createOrdineAcqComponentSession();
			Fattura_passivaHome fatpasHome = (Fattura_passivaHome) getHome(userContext, Fattura_passivaBulk.class);

			//Ricarico i figli dell'ordine se necessario
			consegna.setOrdineAcqRiga((OrdineAcqRigaBulk) fatpasHome.loadIfNeededObject(consegna.getOrdineAcqRiga()));
			OrdineAcqRigaBulk riga = consegna.getOrdineAcqRiga();
			riga.setOrdineAcq((OrdineAcqBulk) fatpasHome.loadIfNeededObject(riga.getOrdineAcq()));
			OrdineAcqBulk ordine = riga.getOrdineAcq();

			ParametriCalcoloImportoOrdine parametri = new ParametriCalcoloImportoOrdine();
			parametri.setIvaCommerciale(ordine.isCommerciale());
			parametri.setCambio(ordine.getCambio());
			parametri.setDivisa(ordine.getDivisa());
			parametri.setDivisaRisultato(getEuro(userContext));
			parametri.setPercProrata(ordine.getPercProrata());
			parametri.setCoefacq(riga.getCoefConv());
			parametri.setPrezzo(riga.getPrezzoUnitario());
			parametri.setSconto1(riga.getSconto1());
			parametri.setSconto2(riga.getSconto2());
			parametri.setSconto3(riga.getSconto3());
			parametri.setVoceIva(riga.getVoceIva());
			parametri.setQtaOrd(consegna.getQuantita());
			parametri.setArrAliIva(consegna.getArrAliIva());
			parametri.setCalcolaInteroOrdine(Boolean.TRUE);
			return ordineComponent.calcoloImportoOrdinePerMagazzino(userContext,parametri);
		} catch (ComponentException | RemoteException e) {
			throw new ComponentException(e);
		}
	}
	private DivisaBulk getEuro(UserContext userContext) throws ComponentException {
		try {
			DivisaBulk divisaDefault = ((DivisaHome) getHome(userContext, DivisaBulk.class)).getDivisaDefault(userContext);
			Optional.ofNullable(divisaDefault)
					.map(DivisaBulk::getCd_divisa)
					.orElseThrow(() -> new it.cnr.jada.comp.ApplicationException("Impossibile caricare la valuta di default! Prima di poter inserire un ordine, immettere tale valore."));
			return divisaDefault;
		} catch (jakarta.ejb.EJBException | PersistencyException e) {
			throw handleException(e);
		}
	}

	@Override
	protected Query select(UserContext usercontext, CompoundFindClause compoundfindclause, OggettoBulk oggettobulk) throws ComponentException, PersistencyException {
		if (compoundfindclause == null) {
			if (oggettobulk != null) {
				compoundfindclause = oggettobulk.buildFindClauses((Boolean)null);
			}
		}
		Transito_beni_ordiniBulk transito = (Transito_beni_ordiniBulk)oggettobulk;

		if(transito.getFl_search_ann()){
			FindClause clause;
			clause = new SimpleFindClause("search_ann", it.cnr.jada.persistency.sql.SQLBuilder.EQUALS, transito.getFl_search_ann());
			compoundfindclause = CompoundFindClause.and(compoundfindclause, clause);
		}

		return super.select(usercontext,compoundfindclause,oggettobulk);
	}

	/**
	 * Ricerca ASSEGNATARIO delegando al componente Terzo (TerzoBulk diretto).
	 */
	public SQLBuilder selectAssegnatarioByClause(
			UserContext userContext,
			Transito_beni_ordiniBulk transito,
			TerzoBulk terzo,
			CompoundFindClause clause)
			throws ComponentException, RemoteException {
		try {
			TerzoComponentSession sess = (TerzoComponentSession)
					it.cnr.jada.util.ejb.EJBCommonServices.createEJB(
							"CNRANAGRAF00_EJB_TerzoComponentSession",
							TerzoComponentSession.class);
			return sess.findTerziDipendentiByClause(userContext, terzo, clause);
		} catch (PersistencyException | IntrospectionException e) {
			throw new ComponentException(e);
		}
	}
}
