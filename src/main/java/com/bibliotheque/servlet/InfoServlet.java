package com.bibliotheque.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/info")
public class InfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='fr'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Informations système</title>");
        out.println("    <style>");
        out.println("        body { font-family: Arial; margin: 60px; }");
        out.println("        table { border-collapse: collapse; width: 500px; }");
        out.println("        th, td { border: 1px solid #ddd; padding: 8px; }");
        out.println("        th { background-color: #1F4E79; color: white; }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <h1>Informations de l'application</h1>");
        out.println("    <table>");
        out.println("        <tr><th>Information</th><th>Valeur</th></tr>");
        out.println("        <tr><td>Nom application</td><td>Bibliothèque</td></tr>");
        out.println("        <tr><td>Version Java</td><td>" + System.getProperty("java.version") + "</td></tr>");
        out.println("        <tr><td>Serveur</td><td>" + getServletContext().getServerInfo() + "</td></tr>");
        out.println("        <tr><td>Chemin déploiement</td><td>" + getServletContext().getRealPath("/") + "</td></tr>");
        out.println("    </table>");
        out.println("    <br>");
        out.println("    <a href='accueil'>Retour à l'accueil</a>");
        out.println("</body>");
        out.println("</html>");
    }
}