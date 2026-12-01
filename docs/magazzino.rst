Gestione Magazzino
==================

La gestione del Magazzino è strettamente legata alla gestione Ordini e le operazioni possibili non cambiano rispetto alla presenza dell'Economico Patrimoniale, se non per le regole e procedure di valorizzazione giacenze finali ai fini del Bilancio Civilistico.

L’obiettivo fondamentale della gestione di Magazzino è tenere sotto controllo le giacenze, per articoli e Magazzino a giacenza, e poter effettuare gli ordini in tempo e secondo necessità, soprattutto per articoli di cui l’Ente non può restare sprovvisto e di cui deve sempre sapere le quantità disponibili. Chiaramente ai fini del Bilancio civilistico diventa importante il valore delle giacenze come anche il valore patrimoniale dei beni in inventario.

In Sigla la gestione del magazzino avviene in automatico se legata all’evasione degli Ordini di Acquisto:

- Per Ordini che riguardano Magazzini di Transito viene generato in automatico con l’evasione il movimento di carico e quello di scarico relativo al magazzino di transito specificato;
- Per Magazzini a giacenza l’evasione dell’ordine crea il movimento di carico secondo le informazioni della Bolla di carico e del dettaglio Ordine.

Durante la fase di evasione Ordine (in cui viene registrata praticamente la Bolla), si seleziona la riga consegna da evadere e si specifica la quantità, l’unità di misura di carico (che può essere diversa da quella dell’ordine) e il coefficiente di conversione (rispetto all’unità di misura minima indicata in anagrafica dell’articolo) dei singoli beni che si stanno caricando.

Se il bene riguarda un bene da inventariare viene alimentato il ‘transito beni’ da cui parte la fase dell’inventariazione definitiva.

L’evasione dell’ordine a quantità alimenta, quindi, sia gli archivi specifici di evasione (Testata = dati della bolla, dettaglio = ai beni oggetto di evasione, cioè righe di bolla), sia i movimenti di magazzino (Carico/Scarico se Magazzino di transito, solo carico se Magazzino a giacenza), sia i lotti.

I lotti rappresentano le effettive giacenze. Ogni movimento di carico crea un movimento di Lotto con numerazione automatica e data scadenza.

Ogni movimento di scarico sottrae quantità al lotto in base al Magazzino/articolo scaricando il lotto in ordine di scadenza più vecchia.

Il movimento di carico (ed eventualmente quello di scarico) riportano l’unità di misura di carico e le quantità caricate secondo questa unità di misura.

Sul Lotto, invece, viene caricata la giacenza secondo l’unità minima del bene specificata sull’anagrafica dell’articolo (qualunque sia l’unità di misura di carico) e viene conservato il prezzo unitario degli articoli secondo l’unità di misura minima.

Durante la fase di carico l’utente può specificare anche il ‘lotto fornitore’ indicato sulla Bolla per tenere traccia dello specifico lotto sulle giacenze in magazzino (utile esclusivamente per informazione).

L’evasione forzata di una riga di consegna ovviamente richiede l’annullamento dell’evasione a quantità.

L’evasione lascia la riga di consegna in stato ‘EVASA’ e ancora non associata a fattura.

L’annullamento del movimento di evasione (annullamento dei movimenti di magazzino collegati), riporta la riga di consegna in stato ‘INS’, inserita, e crea i movimenti di magazzino contrari a quelli creati in origine, annullando il lotto generato in fase di carico.

Successivamente all’evasione a quantità è possibile procedere con il ‘Riscontro a valore’ ovvero l’associazione dell’ordine alla fattura per la sua liquidazione (vedi *Evasione Ordine*).

Ai fini delle scritture contabili in partita doppia, a fine anno automaticamente deve essere generata una scrittura per le rimanenze finali di merce, valorizzate secondo il prezzo unitario e le giacenze a fine anno, presenti sui lotti.
