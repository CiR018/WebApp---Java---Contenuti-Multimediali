package it.prog3.vendita.exception;

/**
 * Segnala che username o password inseriti durante il login non sono corretti.
 */
public class CredenzialiNonValideException extends Exception {

    // un'eccezione si può convertire in byte per salvarla su file o mandarla in
    // rete, e poi ricostruirla
    private static final long serialVersionUID = 1L;

    /**
     * Crea l'eccezione con un messaggio che spiega perché il login non è riuscito.
     *
     * @param messaggio descrizione dell'errore
     */
    public CredenzialiNonValideException(String messaggio) {
        super(messaggio);
    }
}
