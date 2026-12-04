Gestione Ordini
===============

Il modulo Ordini si occupa di gestire il processo di acquisto dal contratto fino alla registrazione dei relativi documenti amministrativi.

L’ordine (di acquisto o di servizio) veicola i conti che determinano le scritture contabili in fase di riscontro Ordine-Documento Amministrativo.

**Non sono gestiti:**

- Ordini Attivi;
- Ordini Esteri (quindi fatture Intra-Ue, Extra-UE, San Marino con IVA e senza IVA);
- Ordini per i quali è previsto un compenso (Ordini per professionisti e collaboratori);
- Ordini legati a Documenti generici.

Aspetti funzionali della Gestione Ordini
----------------------------------------

Il processo acquisti realizzato in Sigla prevede i seguenti passi:

1. Gestione del Contratto (come attualmente gestito con aggiunta di alcune informazioni utili agli ordini);
2. Gestione dell’Ordine (contabilità parallela ed economico patrimoniale pura) – con l’attivazione modulo Ordini in Sigla;
3. Evasione ordine con eventuale alimentazione automatica del magazzino con la relativa gestione manuale delle movimentazioni di carico/scarico;
4. Gestione Riscontro a valore – Riscontro Ordine/Fattura.

Gestione Ordini in contabilità parallela
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

La gestione degli Ordini (e Magazzino) è collegata ai contratti e non è obbligatoria ai fini della Fatturazione.

Nel momento in cui il modulo Ordini risulta attivato, si possono avere ugualmente acquisti non da ordini. Un documento può essere qualificato ‘da ordini’ anche se durante la fase di riscontro a valore può generare righe ‘non da ordini’ per le quali va gestito l’impegno da assumere (vedi *Casi di Riscontro a valore*).

Se l’ordine non esiste è comunque possibile legare il contratto alla Fattura attraverso l’impegno (caso di Fattura non da Ordine).

L’ordine, attraverso l’impegno obbligatorio, detrae disponibilità che non viene poi detratta in fase di fatturazione.

Nella creazione dell’ordine l’impegno può essere associato, se già esistente, oppure può essere creato ed associato contestualmente.

Durante l’associazione dell’ordine alla fattura, il conto associato sui dettagli ordine viene proposto e veicola la relativa scrittura contabile. 

Gestione Ordini in contabilità economico patrimoniale
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

Con l’introduzione dell’economico patrimoniale le funzionalità degli Ordini veicolano i conti sia in fase di evasione ordini (bolla) che in caso di riscontro a valore (fattura). Anche in fase di inventariazione (se la fattura è da ordini) i conti associati ai dettagli dell'ordine gestiscono la proposta relativa alla scrittura contabile (tramite l'associazione dei conti all'articolo oggetto di acquisto).

Evasione Ordine
~~~~~~~~~~~~~~~

L’evasione dell’ordine gestisce la prestazione resa o la ricezione della merce e quindi la gestione del magazzino e dell'inventario.

L’evasione forzata di una riga di consegna prevede l’assenza dell’evasione (che dovrà essere annullata nel caso fosse già presente) e determina il ripristino della disponibilità di spesa (azzerando o riducendo la scadenza impegno a seconda se la consegna è l’unico importo dell’ordine associato all’impegno oppure no).

L’evasione delle righe di consegna ordine gestiscono l’inventariazione, se prevista per la tipologia di bene. Questa operazione inserisce nel ‘transito inventario’ i beni che successivamente saranno dal consegnatario presi in carico ed inventariati.

L'evasione aggiorna anche il magazzino per movimento di carico/scarico e lotti.

Sull'operazione di evasione vengono rilevati i costi dei beni acquistati (o onti patrimoniali se si tratta di beni da inventariare) e viene rilevato il conto 'fatture da ricevere' in attesa del riscontro a valore (arrivo fattura e associazione all'ordine).

**Nota impportante**
L’annullamento dell’evasione riga ordine deve essere bloccata se i beni sono già stati inventariati e non sono più presenti nel transito beni (oppure gestire la separazione del movimento di inventariazione dal movimento di evasione). Se i beni risiedono nel transito bisogna eliminarli dal transito con l’annullamento dell’evasione e poi eventualmente, se si chiude la consegna con evasione forzata, bisogna creare un movimento di carico manuale per il bene da inventariare.


Riscontro Ordine-Fattura
~~~~~~~~~~~~~~~~~~~~~~~~

La parte finale di riscontro a valore si occupa dell’associazione Ordine-Fattura (compreso Nota Credito/Debito). La fattura può essere di due tipi:

**Fattura non da Ordini:**

Questa casistica prevede:

- Aggiornamento disponibilità attraverso l’impegno (contabilità parallela) o controlla il budget (economica pura);
- Aggiornamento del fatturato su Impegno;
- Gestione dell’inventariazione (anche la fattura 'non da ordini' può gestire un bene inventariabile ed in questo caso alimenta il transito beni come avviene per una fattura da ordini).

**Fattura da Ordini:**

- Richiede obbligatoriamente l’Ordine;
- Riporta il riferimento all’Ordine (e quindi al contratto) sul documento amministrativo;
- Aggiorna gli estremi della fattura sull’ordine;
- Aggiorna gli estremi della fattura sull’inventario (eventuale);
- Viene verificata la quadratura rispetto all’ordine di riferimento e al documento elettronico ricevuto.

Fattura da Ordini - Casi di Riscontro a valore
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

L’associazione della fattura elettronica all’ordine presuppone innanzitutto che siano superati tutti i controlli della fattura che si sta registrando rispetto al documento elettronico ricevuto.

Nel documento elettronico è possibile che il fornitore abbia indicato anche i dati dell’ordine e questi vengono resi disponibili all’utente in visualizzazione esclusivamente come guida nella scelta dell’ordine da associare.

I casi di riscontro possono essere:

1. **Importo Fattura minore di Importo Ordine:**

   In questo caso è possibile modificare l’ordine (nel prezzo unitario o codice IVA o imponibile/IVA rettificati per arrotondamenti o altro). Questo nel caso in cui davvero l’ordine deve diminuire e non restano fatture da ricevere per le consegne associate alle righe di fattura.
Valorrizzando una modifica all'imponibile viene proposta relativa modifica al prezzo unitario (importante per l'aggiornamento dei prezzi sul magazzino che poi determinano il valore delle rimanenze).
Si può tollerare uno scostamento di massimo 3 centesimi tra l'importo imponibile e il prezzo unitario rettificato e arrotondato di conseguenza.

   La rettifica ordine determina una correzione delle righe di consegna, così come modificate durante il riscontro a valore, una conseguente modifica delle disponibilità di spesa (legate alla consegna), mentre restano invariate le righe ordini così come erano indicate sull’ordine definitivo, firmato e inviato al fornitore.

   *Sulle righe di associazione Ordine-Fattura vengono conservati gli importi originari delle righe di consegna e le rettifiche operate*

   Nel caso invece la consegna ordine è stata fatturata parzialmente (a fronte di una bolla totale per la consegna) bisogna rifiutare la fattura e chiedere una nuova fattura per tutta la consegna (bolla) effettuata. Non si può dividere in due una riga di consegna evasa a quantità. La suddivisione della consegna in più dettagli avviene esclusivamente in fase di evasione a quantità (bolla), fase in cui se l’evasione è parziale la procedura automaticamente spezza la riga di consegna dividendo in due righe la quantità evasa da quella da evadere.

2. **Importo Fattura maggiore di Importo Ordine:**

   L’importo della fattura potrebbe essere superiore all’ordine per due motivi:

   **Il primo** riguarda un errore da parte del fornitore e quindi se si decide di accettare il documento elettronico ricevuto, si può indicare in fase di riscontro un determinato importo per ‘attesa di nota credito’.

   - Non ci sono rettifiche dell’ordine;
   - L’imponibile ‘in attesa nota credito’ da indicare è l’imponibile della riga fattura su cui si aggancerà la nota credito;
   - Dopo l’indicazione dell’importo ‘in attesa nota credito’ bisogna effettuare il ‘fine riscontro a valore’;
   - Bisogna creare manualmente il dettaglio relativo all’importo nota credito;
   - Quando arriverà la nota credito sarà registrata associandola alla fattura e stornando il relativo dettaglio.

   **Il secondo** caso riguarda effettivi incrementi di prezzi, o accordi diversi intercorsi con il fornitore dopo l’invio dell’ordine, che determina un importo fattura maggiore dell’ordine. In questo caso si associano le righe di fattura alle righe dell’ordine e resta un determinato importo non coperto da ordine.

   - Se possibile si rettifica l’ordine;
   - L’impegno legato alla riga di ordine/consegna viene aumentato per coprire il nuovo importo rettificato;
   - Nel secondo caso, nel momento in cui si effettua il ‘fine riscontro a valore’ senza aver rettificato l’ordine, la differenza di importo della fattura rispetto all’ordine va indicata su una nuova riga di fattura (senza ordine e quindi senza impegno), che va opportunamente coperta dall’associazione di un nuovo impegno per poter registrare e rendere liquidabile la fattura.

Bisogna tener presente che nel momento in cui la fattura ha una riga non coperta da impegno (casistiche indicate al punto 2), non potrebbe essere registrata e questo causa problemi alla fase di registrazione documenti elettronici nei termini dei 15 giorni prima della ‘decorrenza termini’.

Il problema è stato superato consentendo la registrazione del documento, con righe senza l’associazione all’impegno. Dettaglio che deve però rimanere in stato ‘Non liquidabile’, mentre la fattura in generale può essere resa liquidabile e i dettagli 'liquidabili' possono essere pagati.
In questo modo non si blocca il pagamento dell'intera fattura per dettagli 'in attesa di note credito'.

Ai fini delle scritture di economico patrimoniale, queste seguono sempre gli importi della fattura (al di là degli scostamenti rispetto all’ordine).

In questa fase vengono operate scritture che chiudono quelle aperte in fase di evasione (fatture da ricevere) e nasce l'effettivo debito verso il fornitore, oltre a tutte le casistiche relative alla gestione IVA.

Il riscontro a valore non può essere chiuso senza quadratura.
L'unico caso in cui è tollerata la squadratura è il caso di Autofattura (ad esempio fattura senza IVA, commerciale, Natura IVA N6). In queste situazioni l'IVA viene calcolata e aggiunta manualmente in fase di registrazione fattura (non compare sul documento elettronico) e la quadratura rispetto all'ordine non tiene conto dell'IVA aggiunta sulla fattura (l'IVA commerciale che sarebbe detraile viene rilevata in dare ed in avere grazie all'autofattura ed il costo è al netto di IVA come indicato anche sull'orrdine).

durante le rettifiche del riscontro a valore bisogna:

- Aggiornare il magazzino, e i lotti, in caso di rettifica prezzi unitari (conseguenti anche a variazione dell'imponibile);
- Aggiornare il bene (eventualmente oggetto della fattura) sia se presente sul transito sia se già inserito in inventario;
- Aggiornare le consegne e conservare le rettifiche come indicato nei punti precedenti.
