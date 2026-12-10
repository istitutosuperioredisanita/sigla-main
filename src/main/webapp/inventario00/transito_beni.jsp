<%@page import="it.cnr.jada.UserContext"%>
<%@page import="it.cnr.contab.util.Utility"%>
<%@ page pageEncoding="UTF-8"
	import="it.cnr.jada.util.jsp.*,
		it.cnr.jada.action.*,
		java.util.*,
		it.cnr.jada.util.action.*,
		it.cnr.contab.inventario00.tabrif.bulk.*,
		it.cnr.contab.inventario00.docs.bulk.*,
		it.cnr.contab.inventario00.bp.*"
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">

<html>
<head>
<% JSPUtils.printBaseUrl(pageContext); %>
<script language="JavaScript" src="scripts/util.js"></script>
<script language="javascript" src="scripts/css.js"></script>

<% CRUDTransitoBeniOrdiniBP bp = (CRUDTransitoBeniOrdiniBP)BusinessProcess.getBusinessProcess(request);
   Transito_beni_ordiniBulk bene = (Transito_beni_ordiniBulk)bp.getModel();
   bp.openFormWindow(pageContext);
   if (bene!=null && bene.getNota_canc() != null && !bene.getNota_canc().isEmpty()) {
      bene.setFl_transito_canc(true);
   }
%>
<% if ( bp.getMapping().getConfig().getInitParameter("RICERCA_ANNULLATI") != null) { %>
    <title>Beni Annullati dal Transito</title>
<% } else { %>
    <title>Transito Beni da Ordini</title>
<%	} %>
</head>

<body class="Form">
<div class="Group card p-2 mb-2">
    <div class="Group card p-2 mb-2">
        <div class="form-row form-group form-inline">
            <div class="col-md-6 mt-3">
                <% bp.getController().writeFormLabel(out,"pg_inventario"); %>
                <% bp.getController().writeFormInput(out,null,"pg_inventario",true,null,null); %>
            </div>
            <div class="col-md-4 mt-3 text-end">
				<% bp.getController().writeFormLabel(out,"stato"); %>
				<% bp.getController().writeFormInput(out,null,"stato",true,null,null); %>
            </div>
        </div>
    </div>

    <div class="Group card p-2 mb-2">
        <div class="form-row">
            <div class="col-md-12"><% bp.getController().writeFormField(out, "ds_bene", Boolean.FALSE);%></div>
        </div>
    </div>

    <div class="Group card p-2 mb-2">
        <div class="form-row">
            <div class="col-md-6">
                <% bp.getController().writeFormField(out,"find_categoria_bene"); %>
            </div>
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"targa"); %>
            </div>
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"seriale"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-4 h-100">
                <% bp.getController().writeFormField(out,"condizioni"); %>
            </div>
            <div class="col-md-3 offset-md-1">
                <% bp.getController().writeFormField(out,"cd_barre"); %>
            </div>
            <div class="col-md-3 offset-md-1 mt-2">
                <% bp.getController().writeFormField(out,"ti_istituzionale_commerciale"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-3 d-flex align-items-center" style="gap: 1rem;">
                <% bp.getController().writeFormField(out,"flOnereConsegnaOrd"); %>
            </div>
        </div>
    </div>
    <div class="Group card p-2 mb-2">
        <div class="form-row">
            <div class="col-md-6">
                <% bp.getController().writeFormField(out,"find_ubicazione"); %>
            </div>
            <div class="col-md-6">
                <% bp.getController().writeFormField(out,"findAssegnatario"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-12">
                <% bp.getController().writeFormField(out,"collocazione"); %>
            </div>
        </div>
    </div>
    <div class="Group card p-2 mb-2">
        <div class="form-row">
            <div class="col-md-3 d-flex align-items-center" style="gap: 1rem;">
                <% bp.getController().writeFormField(out,"fl_ammortamento"); %>
            </div>
            <div class="col-md-3 h-100">
                <% bp.getController().writeFormField(out,"tipo_ammortamento"); %>
            </div>
            <div class="col-md-3 offset-md-3">
                <% bp.getController().writeFormField(out,"valore_iniziale"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"dataBolla"); %>
            </div>
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"numeroBolla"); %>
            </div>
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"dtRiferimento"); %>
            </div>
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"cd_bene_servizio"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-3">
                <% bp.getController().writeFormField(out,"ordine"); %>
            </div>
            <div class="col-md-9">
                <% bp.getController().writeFormField(out,"notaRiga"); %>
            </div>
        </div>
        <div class="form-row">
            <div class="col-md-6">
                <% bp.getController().writeFormField(out,"find_terzo"); %>
            </div>
            <div class="col-md-6">
                <% bp.getController().writeFormField(out,"findUnitaOperativa"); %>
            </div>
        </div>
    </div>
    <div class="Group card p-2 mb-2">
        <div class="form-row">
            <div class="col-md-3 d-flex align-items-center" style="gap: 1rem;">
                <% bp.getController().writeFormField(out,"fl_transito_canc"); %>
            </div>
            <div class="col-md-8 offset-md-1">
                <% bp.getController().writeFormField(out,"nota_canc"); %>
            </div>
        </div>
    </div>
 </div>
</body>
</html>
