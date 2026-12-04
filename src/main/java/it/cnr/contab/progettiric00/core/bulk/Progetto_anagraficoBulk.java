/*
 * Created by BulkGenerator 2.0 [07/12/2009]
 * Date 26/08/2021
 */
package it.cnr.contab.progettiric00.core.bulk;
import it.cnr.contab.anagraf00.core.bulk.AnagraficoBulk;

public class Progetto_anagraficoBulk extends Progetto_anagraficoBase {
	/**
	 * [ANAGRAFICO ]
	 **/
	private AnagraficoBulk anagrafico =  new AnagraficoBulk();
	private ProgettoBulk progetto = new ProgettoBulk();

	private Integer esercizio;
	private String tipo_fase;
	/**
	 * Created by BulkGenerator 2.0 [07/12/2009]
	 * Table name: PROGETTO_ANAGRAFICO
	 **/
	public Progetto_anagraficoBulk() {
		super();
		this.tipo_fase="2";
	}
	/**
	 * Created by BulkGenerator 2.0 [07/12/2009]
	 * Table name: PROGETTO_ANAGRAFICO
	 **/
	public Progetto_anagraficoBulk(Long idPrgAnagrafico) {
		super(idPrgAnagrafico);
		this.tipo_fase="2";
	}
	public AnagraficoBulk getAnagrafico() {
		return anagrafico;
	}
	public void setAnagrafico(AnagraficoBulk anagrafico)  {
		this.anagrafico=anagrafico;
	}

	public ProgettoBulk getProgetto() {
		return progetto;
	}

	public void setProgetto(ProgettoBulk progetto) {
		this.progetto = progetto;
	}

	/**
	 * Created by BulkGenerator 2.0 [07/12/2009]
	 * Restituisce il valore di: [Codice entità anagrafica di primo livello]
	 **/
	public Integer getCdAnag() {
		AnagraficoBulk anagrafico = this.getAnagrafico();
		if (anagrafico == null)
			return null;
		return getAnagrafico().getCd_anag();
	}
	/**
	 * Created by BulkGenerator 2.0 [07/12/2009]
	 * Setta il valore di: [Codice entità anagrafica di primo livello]
	 **/
	public void setCdAnag(Integer cdAnag)  {
		this.getAnagrafico().setCd_anag(cdAnag);
	}


	public java.lang.String getDs_anagrafico() {
		if ( getAnagrafico() != null && getAnagrafico() != null &&
				getAnagrafico().getCognome()!=null )
			return getAnagrafico().getCognome() + " " + getAnagrafico().getNome();
		return "";
	}

	public boolean isROImporto(){
		return isFl_tempo_ind();
	}
	public Integer getPgProgetto() {
		if(getProgetto() != null)
			return getProgetto().getPg_progetto();
		return super.getPgProgetto();
	}
	/**
	 * Created by BulkGenerator 2.0 [07/12/2009]
	 * Setta il valore di: [Progressivo del progetto di ricerca]
	 **/
	public void setPgProgetto(Integer pgProgetto)  {
		if(getProgetto() != null)
			getProgetto().setPg_progetto(pgProgetto);
		super.setPgProgetto(pgProgetto);
	}
	public java.lang.String getNome() {
		if ( getAnagrafico() != null )
			return getAnagrafico().getNome();
		return "";
	}
	public java.lang.String getCognome() {
		if ( getAnagrafico() != null )
			return getAnagrafico().getCognome();
		return "";
	}

	public java.lang.Integer getEsercizio() {
		if ( getProgetto() != null )
			return getProgetto().getEsercizio();
		return null;
	}
	public java.lang.String getCd_Progetto() {
		if ( getProgetto() != null )
			return  getProgetto().getCd_progetto();
		return "";
	}

	public void setEsercizio(Integer esercizio) {
		if ( getProgetto() != null )
			getProgetto().setEsercizio(esercizio);
		this.esercizio = esercizio;
	}

	public String getTipo_fase() {
		if ( getProgetto() != null )
			return getProgetto().getTipo_fase();
		return null;

	}

	public void setTipo_fase(String tipo_fase) {
		if(getProgetto() != null)
			getProgetto().setTipo_fase(tipo_fase);

	}
}