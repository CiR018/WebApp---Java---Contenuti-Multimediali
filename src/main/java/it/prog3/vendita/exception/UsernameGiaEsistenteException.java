package it.prog3.vendita.exception;

/**
 * Segnala che lo username scelto in registrazione è già usato da un altro account.
 */
public class UsernameGiaEsistenteException extends Exception {
    // un'eccezione si può convertire in byte per salvarla su file o mandarla in
    // rete, e poi ricostruirla
    private static final long serialVersionUID = 1L;

    /**
     * Crea l'eccezione con un messaggio che indica che lo username è già in uso.
     *
     * @param messaggio descrizione dell'errore
     */
    public UsernameGiaEsistenteException(String messaggio) {
        super(messaggio);
    }
}
