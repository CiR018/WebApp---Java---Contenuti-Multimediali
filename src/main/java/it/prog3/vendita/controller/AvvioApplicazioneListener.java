package it.prog3.vendita.controller;

import it.prog3.vendita.dao.ConnessioneDB;
import it.prog3.vendita.dao.UtenteDAOSQLite;
import it.prog3.vendita.dao.UtenteDAO;
import it.prog3.vendita.service.AuthService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Listener eseguito da Tomcat all'avvio dell'applicazione.
 * Crea una sola volta DAO e Service e li salva nel ServletContext,
 * così le Servlet possono recuperarli senza crearli di nuovo.
 */
@WebListener
public class AvvioApplicazioneListener implements ServletContextListener {
    /**
     * Crea la connessione al database, il DAO degli utenti e AuthService,
     * poi salva AuthService nel ServletContext con il nome "authService".
     *
     * @param evento evento di avvio che dà accesso al ServletContext
     */
    @Override
    public void contextInitialized(ServletContextEvent evento) {

        ConnessioneDB db = ConnessioneDB.getInstance();

        UtenteDAO utenteDAO = new UtenteDAOSQLite(db);
        AuthService authService = new AuthService(utenteDAO);

        evento.getServletContext().setAttribute("authService", authService);
    }
}
