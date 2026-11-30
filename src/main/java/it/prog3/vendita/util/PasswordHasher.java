package it.prog3.vendita.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Classe di utilità per calcolare e verificare l'hash delle password con
 * SHA-256.
 */
public final class PasswordHasher {

    private PasswordHasher() {
    } // non istanziabile: solo metodi statici

    /**
     * Calcola l'hash SHA-256 di una password.
     *
     * @param password password in chiaro
     * @return hash in formato esadecimale (64 caratteri)
     * @throws NoSuchAlgorithmException
     * @throws IllegalArgumentException se la password è null o vuota
     */
    public static String hash(String password) throws NoSuchAlgorithmException {
        if (password == null || password.isBlank())
            throw new IllegalArgumentException("La password deve essere inserita \n");

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
            // conversione in esadecimale
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 non disponibile + " + e + "\n");
        }

    }

    /**
     * Verifica se una password corrisponde all'hash salvato.
     *
     * @param password    password inserita dall'utente
     * @param hashSalvato hash letto dal database
     * @return true se corrispondono
     * @throws NoSuchAlgorithmException
     */
    public static boolean verifica(String password, String hashSalvato) throws NoSuchAlgorithmException {

        // confronta l'hash della password con l'hash salvato nel database
        if (hash(password).equals(hashSalvato))
            return true;

        return false;
    }
}