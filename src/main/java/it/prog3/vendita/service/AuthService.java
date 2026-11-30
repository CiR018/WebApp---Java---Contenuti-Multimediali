package it.prog3.vendita.service;

import java.sql.SQLException;

import it.prog3.vendita.dao.UtenteDAO;
import it.prog3.vendita.model.Ruolo;
import it.prog3.vendita.model.Utente;
import it.prog3.vendita.util.PasswordHasher;
import it.prog3.vendita.exception.*;

/**
 * Service che gestisce il login e la registrazione degli account.
 * Usa UtenteDAO per leggere e salvare gli utenti e PasswordHasher
 * per calcolare e verificare l'hash delle password.
 */
public class AuthService {

    private final UtenteDAO utenteDAO;

    /**
     * Crea il service usando il DAO degli utenti passato come parametro.
     *
     * @param utenteDAO DAO usato per leggere e salvare gli account
     * @throws IllegalArgumentException se il DAO è null
     */
    public AuthService(UtenteDAO utenteDAO) {

        if (utenteDAO != null)
            this.utenteDAO = utenteDAO;
        else
            throw new IllegalArgumentException("Utente DAO non può essere null");
    }

    /**
     * Esegue il login controllando username e password.
     * Il messaggio di errore è lo stesso sia se lo username non esiste
     * sia se la password è sbagliata.
     *
     * @param username username inserito dall'utente
     * @param password password in chiaro inserita dall'utente
     * @return l'utente autenticato
     * @throws CredenzialiNonValideException se username o password sono errati
     * @throws SQLException                  se si verifica un errore durante
     *                                       l'accesso al database
     */
    public Utente login(String username, String password) throws SQLException, CredenzialiNonValideException {
        if (username == null || username.isBlank() || password == null || password.isBlank())
            throw new CredenzialiNonValideException("Username o Password errati oppure campi vuoti!");

        Utente utente = utenteDAO.trovaPerUsername(username);

        if (utente == null || !PasswordHasher.verifica(password, utente.getPasswordHash()))
            throw new CredenzialiNonValideException("Le credenziali non sono valide per il login");

        return utente;
    }

    /**
     * Registra un nuovo account con ruolo CLIENTE.
     * La password viene salvata solo come hash, mai in chiaro.
     *
     * @param nome     nome dell'utente
     * @param cognome  cognome dell'utente
     * @param username username scelto, deve essere unico
     * @param password password in chiaro scelta dall'utente
     * @return l'utente registrato, con l'ID assegnato dal database
     * @throws UsernameGiaEsistenteException se lo username è già usato
     * @throws SQLException                  se si verifica un errore durante
     *                                       l'accesso al database
     */
    public Utente registra(String nome, String cognome, String username, String password)
            throws SQLException, UsernameGiaEsistenteException {

        Utente utente = utenteDAO.trovaPerUsername(username);
        if (utente != null)
            throw new UsernameGiaEsistenteException("L'utente che cerchi di registrare ha l'username già esistente");

        // creo utente
        utente = new Utente(nome, cognome, username, PasswordHasher.hash(password), Ruolo.CLIENTE);

        // salva l'utente con il DAO
        utenteDAO.salva(utente);
        return utente;
    }
}