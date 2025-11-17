package javabean;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Random;

@WebServlet("/TraitementServlet")
public class Tratementservlet extends HttpServlet {
   
	
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Etudiant e = (Etudiant) request.getAttribute("etudiantBean");

        if (e != null) {
            double note = 5 + new Random().nextDouble() * 15;
            e.setNote(Math.round(note * 100.0) / 100.0);
            request.setAttribute("etudiantBean", e);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("reponse.jsp");
        dispatcher.forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}

