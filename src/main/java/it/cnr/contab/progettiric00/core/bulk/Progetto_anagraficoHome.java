/*
 * Created by BulkGenerator 2.0 [07/12/2009]
 * Date 26/08/2021
 */
package it.cnr.contab.progettiric00.core.bulk;
import java.sql.Connection;

import it.cnr.jada.bulk.BulkHome;
import it.cnr.jada.bulk.OggettoBulk;
import it.cnr.jada.persistency.PersistencyException;
import it.cnr.jada.persistency.PersistentCache;
import it.cnr.jada.persistency.sql.CompoundFindClause;
import it.cnr.jada.persistency.sql.FindClause;
import it.cnr.jada.persistency.sql.PersistentHome;
import it.cnr.jada.persistency.sql.SQLBuilder;

public class Progetto_anagraficoHome extends BulkHome {
	public Progetto_anagraficoHome(Connection conn) {
		super(Progetto_anagraficoBulk.class, conn);
	}
	public Progetto_anagraficoHome(Connection conn, PersistentCache persistentCache) {
		super(Progetto_anagraficoBulk.class, conn, persistentCache);
	}



	public void initializePrimaryKeyForInsert(it.cnr.jada.UserContext userContext, OggettoBulk bulk) throws PersistencyException, it.cnr.jada.comp.ComponentException {
		try {

			((Progetto_anagraficoBulk)bulk).setIdPrgAnagrafico(
					Long.valueOf(
							((Long)findAndLockMax( bulk, "idPrgAnagrafico", Long.valueOf(0) )).longValue()+1
					)
			);
		} catch(it.cnr.jada.bulk.BusyResourceException e) {
			throw new it.cnr.jada.comp.ApplicationException("Operazione effettuata al momento da un'altro utente, riprovare successivamente.");
		}
	}
	public SQLBuilder findAnagraficheProgetti(it.cnr.jada.UserContext userContext, CompoundFindClause clause) throws PersistencyException {
		SQLBuilder sql = createSQLBuilder();
		sql.resetColumns();

		sql.addTableToHeader("PROGETTO");
		sql.addTableToHeader("ANAGRAFICO");

		sql.addColumn("ID_PRG_ANAGRAFICO");
		sql.addColumn("PROGETTO.ESERCIZIO");
		sql.addColumn("PROGETTO.CD_PROGETTO");
		sql.addColumn("ANAGRAFICO.NOME");
		sql.addColumn("ANAGRAFICO.COGNOME");
		sql.addColumn("DATA_INIZIO");
		sql.addColumn("DATA_FINE");
		sql.addColumn("IMPORTO");
		sql.addColumn("FL_TEMPO_IND");



		sql.addSQLJoin("PROGETTO_ANAGRAFICO.CD_ANAG", "ANAGRAFICO.CD_ANAG");
		sql.addSQLJoin("PROGETTO_ANAGRAFICO.PG_PROGETTO", "PROGETTO.PG_PROGETTO");
		sql.addSQLClause(FindClause.AND,"PROGETTO.TIPO_FASE",SQLBuilder.EQUALS,ProgettoBulk.TIPO_FASE_NON_DEFINITA);
		sql.addSQLClause(FindClause.AND,"PROGETTO.LIVELLO",SQLBuilder.EQUALS,2);

		sql.addClause(clause);

		return sql;
	}
}