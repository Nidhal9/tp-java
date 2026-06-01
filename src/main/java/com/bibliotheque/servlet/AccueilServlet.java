package com.bibliotheque.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/accueil")
public class AccueilServlet extends HttpServlet {

    // EXERCICE 1 : Compteur de visites (attribut de classe)
    private int compteurVisites = 0;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // EXERCICE 1 : Incrémenter le compteur
        compteurVisites++;

        // EXERCICE 1 : Date et heure actuelles
        LocalDateTime maintenant = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dateFormatee = maintenant.format(formatter);

        // EXERCICE 3 : Lire le paramètre 'nom' dans l'URL
        String nom = request.getParameter("nom");
        if (nom == null || nom.isEmpty()) {
            nom = "visiteur";
        }

        out.println("<!DOCTYPE html>");
        out.println("<html lang='fr'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Bibliothèque en ligne</title>");
        out.println("    <style>");
        out.println("        body { font-family: Arial, sans-serif;");
        out.println("               margin: 60px; background: #f0f4f8; }");
        out.println("        .card { background: white; padding: 40px;");
        out.println("                border-radius: 10px; max-width: 600px;");
        out.println("                box-shadow: 0 2px 10px rgba(0,0,0,0.1); }");
        out.println("        h1 { color: #1F4E79; }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='card'>");

        // EXERCICE 3 : Affichage personnalisé avec le nom
        out.println("        <h1>Bienvenue " + nom + " !</h1>");

        out.println("        <p>Votre première Servlet Java EE fonctionne.</p>");
        out.println("        <p>Serveur : " + getServletContext().getServerInfo() + "</p>");

        // EXERCICE 1 : Affichage du compteur et de la date
        out.println("        <p>Visites : " + compteurVisites + "</p>");
        out.println("        <p>Date et heure : " + dateFormatee + "</p>");
        out.println("        <p>Auteur : VOTRE NOM</p>");

        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
}