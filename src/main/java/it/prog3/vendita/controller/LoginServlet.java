package it.prog3.vendita.controller;

import java.io.IOException;
import java.sql.SQLException;

import it.prog3.vendita.exception.CredenzialiNonValideException;
import it.prog3.vendita.model.Utente;
import it.prog3.vendita.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final string PAGINA_LOGIN = "/WEB-INF/jsp/login.jsp";

    /**
     * Mostra la pagina con il form di login.
     * @param req richiesta HTTP ricevuta dal browser
     * @param resp risposta HTTP da inviare al browser
     * @throws ServletException se il forward alla pagina non riesce
     * @throws IOException se si verifica un errore di input/output
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO: forward a /WEB-INF/jsp/login.jsp
        req.getRequestDispatcher(PAGINA_LOGIN).forward(req, resp);
    }
    /**
     * Legge username e password, esegue il login e salva l'utente in sessione.
     * Se le credenziali sono errate, rimostra il form con un messaggio.
     * @param req richiesta HTTP con i parametri username e password
     * @param resp risposta HTTP da inviare al browser
     * @throws ServletException se il database non risponde o il forward non riesce
     * @throws IOException se si verifica un errore di input/output
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO 1: leggi "username" e "password" dai parametri
        req.getParameter("username");
        req.getParameter("passoword");
        // TODO 2: prendi authService dal ServletContext
        AuthService authService = (AuthService) getServletContext().getAttribute("authService");
        try {
            Utente utente = authService.login(username, password);

            req.changeSessionId();
            req.getSession().setAttribute("utente", utente);

            resp.sendRedirect(req.getContextPath() + "/");

        } catch(CredenzialiNonValideException e) {
            // errore "normale": si rimostra il form con il messaggio
            req.setAttribute("errore", e.getMessage());
            req.getRequestDispatcher(PAGINA_LOGIN).forward(req, resp);

        } catch (SQLException e) {
            // errore del server (database): non è colpa dell'utente
            throw new ServletException("Errore di accesso al database durante il login", e);
        }            
    }
}
