package it.cnr.contab.inventario01.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Modalità test firma T/R: il documento viene inviato in firma due volte
 * all'utente che ha inserito il documento.
 */
@Service
public class DocTraspRientFirmaTestService {

    private static final int NUM_FIRMATARI_TEST = 2;

    @Value("${doc.trasp.rient.happysign.test.enabled:false}")
    private boolean attiva;

    /** Solo test: CF di fallback se quello del creatore non è disponibile. */
    @Value("${doc.trasp.rient.happysign.test.signerFiscalCode:}")
    private String signerFiscalCode;

    /** Solo test: email di fallback se quella del creatore non è disponibile. */
    @Value("${doc.trasp.rient.happysign.test.emailCreatore:}")
    private String emailCreatore;

    public boolean isAttiva() {
        return attiva;
    }

    /**
     * Firmatari di test: il CF del creatore (o, se assente, quello di fallback)
     * ripetuto {@value #NUM_FIRMATARI_TEST} volte. Null se nessuno dei due è disponibile.
     */
    public List<String> firmatariTest(String codiceFiscaleCreatore) {
        String cf = isBlank(codiceFiscaleCreatore) ? signerFiscalCode : codiceFiscaleCreatore;
        if (isBlank(cf))
            return null;
        return new ArrayList<>(Collections.nCopies(NUM_FIRMATARI_TEST, cf.trim().toUpperCase(Locale.ROOT)));
    }

    /** Email di fallback per le notifiche (solo in test), altrimenti null. */
    public String getEmailUC() {
        return attiva && !isBlank(emailCreatore) ? emailCreatore.trim() : null;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
