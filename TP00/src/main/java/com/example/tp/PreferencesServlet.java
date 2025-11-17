package com.example.tp;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/preferences")
public class PreferencesServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
    
        String couleurFond = "#ffffff";
        String couleurPolice = "#000000";
        String typeLivre = "Roman";
        String nombreLivres = "5";
        
        
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("couleurFond")) {
                    couleurFond = cookie.getValue();
                }
                if (cookie.getName().equals("couleurPolice")) {
                    couleurPolice = cookie.getValue();
                }
                if (cookie.getName().equals("typeLivre")) {
                    typeLivre = cookie.getValue();
                }
                if (cookie.getName().equals("nombreLivres")) {
                    nombreLivres = cookie.getValue();
                }
            }
        }
        
      
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Mes Préférences</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; padding: 50px; }");
        out.println(".container { max-width: 600px; margin: auto; background: #f0f0f0; padding: 30px; border-radius: 10px; }");
        out.println("h1 { color: #333; }");
        out.println("label { display: block; margin-top: 15px; font-weight: bold; }");
        out.println("input, select { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 5px; font-size: 16px; }");
        out.println("button { margin-top: 20px; padding: 15px 30px; background: #4CAF50; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }");
        out.println("button:hover { background: #45a049; }");
        out.println(".info { margin-top: 30px; background: white; padding: 20px; border-radius: 5px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body style='background-color: " + couleurFond + "; color: " + couleurPolice + ";'>");
        out.println("<div class='container'>");
        out.println("<h1>Personnalisez vos préférences</h1>");
        out.println("<form method='post'>");
        
        out.println("<label>Couleur de fond:</label>");
        out.println("<input type='color' name='couleurFond' value='" + couleurFond + "'>");
        
        out.println("<label>Couleur de police:</label>");
        out.println("<input type='color' name='couleurPolice' value='" + couleurPolice + "'>");
        
        out.println("<label>Type de livres préféré:</label>");
        out.println("<select name='typeLivre'>");
        out.println("<option value='Roman' " + (typeLivre.equals("Roman") ? "selected" : "") + ">Roman</option>");
        out.println("<option value='Science-Fiction' " + (typeLivre.equals("Science-Fiction") ? "selected" : "") + ">Science-Fiction</option>");
        out.println("<option value='Policier' " + (typeLivre.equals("Policier") ? "selected" : "") + ">Policier</option>");
        out.println("<option value='Histoire' " + (typeLivre.equals("Histoire") ? "selected" : "") + ">Histoire</option>");
        out.println("</select>");
        
        out.println("<label>Nombre de livres à afficher:</label>");
        out.println("<input type='number' name='nombreLivres' value='" + nombreLivres + "' min='1' max='20'>");
        
        out.println("<button type='submit'>Enregistrer</button>");
        out.println("</form>");
        
        out.println("<div class='info'>");
        out.println("<h2>Vos préférences actuelles:</h2>");
        out.println("<p><strong>Type de livre:</strong> " + typeLivre + "</p>");
        out.println("<p><strong>Nombre de livres:</strong> " + nombreLivres + "</p>");
        out.println("</div>");
        
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
       
        String couleurFond = request.getParameter("couleurFond");
        String couleurPolice = request.getParameter("couleurPolice");
        String typeLivre = request.getParameter("typeLivre");
        String nombreLivres = request.getParameter("nombreLivres");
        
     
        Cookie c1 = new Cookie("couleurFond", couleurFond);
        c1.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(c1);
        
        Cookie c2 = new Cookie("couleurPolice", couleurPolice);
        c2.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(c2);
        
        Cookie c3 = new Cookie("typeLivre", typeLivre);
        c3.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(c3);
        
        Cookie c4 = new Cookie("nombreLivres", nombreLivres);
        c4.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(c4);
        
      
        response.sendRedirect("preferences");
    }
}