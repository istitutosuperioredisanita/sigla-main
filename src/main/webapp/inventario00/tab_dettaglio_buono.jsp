<%@ page pageEncoding="UTF-8"
	import="
		it.cnr.jada.action.*,
		it.cnr.contab.inventario01.bulk.*,
		it.cnr.contab.inventario00.docs.bulk.Inventario_beniBulk,
		it.cnr.contab.inventario01.bp.*"
%>
<% CRUDCaricoInventarioBP bp = (CRUDCaricoInventarioBP)BusinessProcess.getBusinessProcess(request);
    Buono_carico_scarico_dettBulk riga =null;
    if(bp.getDettaglio() != null){
        riga = (Buono_carico_scarico_dettBulk)bp.getDettaglio().getModel();
    }
   Inventario_beniBulk bene = null;

   if (riga != null){
        bene = riga.getBene();
   }
   if (riga!= null && riga.getBuono_cs().isByOrdini()){
        bp.getDettaglio().writeHTMLTable(pageContext,"righeSetPerOrdine",bp.isCRUDAddButtonEnabled(),false,bp.isCRUDDeleteButtonEnabled(),"100%","200px");
   }else{
        bp.getDettaglio().writeHTMLTable(pageContext,"righeSetConCodice",bp.isCRUDAddButtonEnabled(),false,bp.isCRUDDeleteButtonEnabled(),"100%","200px");
   }
%>
<div class="Group card p-2 m-1">
    <div class="form-row">
        <div class="col-md-6">
            <% bp.getDettaglio().writeFormLabel(out, "find_categoria_bene");%>
			<% bp.getDettaglio().writeFormInput(out,null,"find_categoria_bene",(bp.isEditing() || bp.isBy_fattura()||(riga!=null && riga.isBeneAccessorio())),null,null); %>
		</div>
        <div class="col-md-3">
            <% bp.getDettaglio().writeFormLabel(out, "targa");%>
			<% bp.getDettaglio().writeFormInput(out,null,"targa",(bp.isEditing()|| (bene!=null && bene.isROtarga())),null,null); %>
		</div>
        <div class="col-md-3">
            <% bp.getDettaglio().writeFormLabel(out, "seriale");%>
			<% bp.getDettaglio().writeFormInput(out,null,"seriale",(bp.isEditing()|| (bene!=null && bene.isROseriale())),null,null); %>
		</div>
    </div>
    <div class="form-row">
        <div class="col-md-12">
			<% bp.getDettaglio().writeFormLabel(out,"ds_bene"); %>
			<% bp.getDettaglio().writeFormInput(out,null,"ds_bene",bp.isEditing(),null,null); %>
		</div>
	</div>

    <% if (bp.isInserting()) { %>
        <div class="form-row">
            <div class="col-md-4 h-100">
                <% bp.getDettaglio().writeFormField(out,"condizione",Boolean.FALSE); %>
            </div>
            <div class="col-md-4">
                <% bp.getDettaglio().writeFormField(out,"cd_barre",Boolean.FALSE); %>
            </div>
            <% if (bp.isAttivaEtichettaInventarioBene()) { %>
                <div class="col-md-4">
                    <% bp.getDettaglio().writeFormLabel(out, "etichetta"); %>
                    <%
                       boolean isEtichettaReadOnly = (riga != null && riga.isBeneAccessorio());
                       bp.getDettaglio().writeFormInput(out, null, "etichetta", isEtichettaReadOnly, null, null);
                    %>
                </div>
            <% } %>
        </div>
    <% } else { %>
        <div class="form-row">
            <div class="col-md-4 h-100">
                <% bp.getDettaglio().writeFormField(out,"condizione_notIns",Boolean.FALSE); %>
            </div>
            <div class="col-md-4">
                <% bp.getDettaglio().writeFormLabel(out,"cd_barre"); %>
				<% bp.getDettaglio().writeFormInput(out,null,"cd_barre",bp.isEditing(),null,null); %>
            </div>
            <% if (bp.isAttivaEtichettaInventarioBene()) { %>
                <div class="col-md-4">
                    <% bp.getDettaglio().writeFormLabel(out, "etichetta"); %>
                    <% bp.getDettaglio().writeFormInput(out,null,"etichetta",bp.isEditing(),null,null); %>
                </div>
            <% } %>
        </div>
    <% } %>

    <div class="form-row">
        <div class="col-md-3 h-100">
    	    <% bp.getDettaglio().writeFormLabel(out,"ti_istituzionale_commerciale"); %>
			<% bp.getDettaglio().writeFormInput(out,null,"ti_istituzionale_commerciale",(bp.isEditing() || bp.isBy_fattura()||bp.isBy_documento()),null,"onClick=\"submitForm('doDefault')\""); %>
		</div>
	</div>
</div>
<div class="Group card p-2 m-1">
    <% //da eliminare altrimenti quando inventariamo da ordine non è possibile censire beni come accessori
		if (riga!= null ) { %>
        <div class="form-row">
            <div class="col-md-3 h-100">
				<% bp.getDettaglio().writeFormLabel(out,"fl_bene_accessorio"); %>
				<% bp.getDettaglio().writeFormInput(out,null,"fl_bene_accessorio",(bp.isEditing() || riga!=null && riga.isROfl_accessorio()),null,((riga!=null && riga.isBeneAccessorio())?"onClick=\"submitForm('doDeselezionaBeneAccessorio')\"":"onClick=\"submitForm('doSelezionaBeneAccessorio')\"")); %>
    		</div>

	    	<% if (riga!=null && riga.isBeneAccessorio() && (!bp.isEditing()) && (!bp.isBy_fattura() && !bp.isBy_documento())){ %>
                <div class="col-md-3">
                    <% bp.getDettaglio().writeFormLabel(out,"fl_accessorio_contestuale"); %>
                    <% bp.getDettaglio().writeFormInput(out,null,"fl_accessorio_contestuale",bp.isEditing(),null,(!riga.isAccessorioContestuale()?"onClick=\"submitForm('doFindAccessoriContestuali')\"":"onClick=\"submitForm('doDeselezionaAccessoriContestuali')\"")); %>
                </div>
    		<% } %>
   		</div>
		<% } %>
        <div class="form-row">
            <div class="col-md-12">
            <% if (riga!=null && riga.isBeneAccessorio() && !riga.isAccessorioContestuale()) { %>
                <% bp.getDettaglio().writeFormLabel(out,"find_bene_principale"); %>
                <% bp.getDettaglio().writeFormInput(out,null,"find_bene_principale",bp.isEditing(),null,null); %>
        	<% } else if (riga!=null && riga.isBeneAccessorio() && riga.isAccessorioContestuale()) { %>
    			<% bp.getDettaglio().writeFormLabel(out,"ds_bene_principale_contestuale"); %>
				<% bp.getDettaglio().writeFormInput(out,null,"ds_bene_principale_contestuale",bp.isEditing(),null,null); %>
			<% } %>
		    </div>
    	</div>
</div>
<div class="Group card p-2 m-1">
    <div class="form-row">
        <div class="col-md-6">
            <% bp.getDettaglio().writeFormLabel(out,"find_ubicazione"); %>
			<% bp.getDettaglio().writeFormInput(out,null,"find_ubicazione",bp.isEditing(),null,null); %>
        </div>
        <div class="col-md-6">
            <% bp.getDettaglio().writeFormLabel(out,"findTerzoAssegnatario"); %>
			<% bp.getDettaglio().writeFormInput(out,null,"findTerzoAssegnatario",bp.isEditing(),null,null); %>
        </div>
    </div>
    <div class="form-row">
        <div class="col-md-12">
            <% bp.getDettaglio().writeFormLabel(out,"collocazione"); %>
			<% if (riga!=null) bene = riga.getBene();
			   bp.getDettaglio().writeFormInput(out,null,"collocazione",(bp.isEditing() ||  (bene != null?!bene.isPubblicazione():true)),null,null); %>
        </div>
    </div>
    <div class="form-row">
        <div class="col-md-3">
    		<% bp.getDettaglio().writeFormLabel(out,"quantita"); %>
			<% bp.getDettaglio().writeFormInput(out,null,"quantita",(bp.isEditing() || bp.isBy_fattura()||bp.isBy_documento() || bp.isAttivaEtichettaInventarioBene() ),null,"");%>
        </div>
        <div class="col-md-3">
			<% bp.getDettaglio().writeFormLabel(out,"valore_unitario"); %>
			 <% bp.getDettaglio().writeFormInput(out,null,"valore_unitario",bp.isValore_unitarioRO(HttpActionContext.getUserContext(session)),null,"");%>
        </div>
    </div>
    <div class="form-row">
        <div class="col-md-3">
			<% bp.getDettaglio().writeFormField(out,"valore_totale", Boolean.FALSE); %>
        </div>
		<% if (riga!= null && !riga.getBuono_cs().isByOrdini()) { %>
            <div class="col-md-6">
                <% bp.getDettaglio().writeFormLabel(out,"imponibile_ammortamento"); %>
                <% bp.getDettaglio().writeFormInput(out,null,"imponibile_ammortamento",(riga!=null && riga.isTotalmenteScaricato()),null,null); %>
            </div>
		<% } %>
    </div>
</div>
