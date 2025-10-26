package presentation;

import entities.Client;
import metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {
	
    private IMetier metier;
    
	@Override
    public void init() {
        try {
            ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
            metier = (IMetier) ctx.getBean("metier");
            System.out.println("Spring chargé !");
        } catch (Exception e) {
            System.out.println("Erreur Spring");
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if(action == null || action.equals("list")) {
            // Lister tous les clients
            listerClients(request, response);
        }
        else if(action.equals("add")) {
            // Afficher formulaire d'ajout
            request.getRequestDispatcher("ajouterClient.jsp").forward(request, response);
        }
        else if(action.equals("edit")) {
            // Afficher formulaire de modification
            afficherFormulaireModification(request, response);
        }
        else if(action.equals("delete")) {
            // Supprimer un client
            supprimerClient(request, response);
        }
        else if(action.equals("search")) {
            // Rechercher des clients
            chercherClients(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if(action.equals("save")) {
            // Ajouter un client
            ajouterClient(request, response);
        }
        else if(action.equals("update")) {
            // Modifier un client
            modifierClient(request, response);
        }
    }
    
    
    private void listerClients(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Client> clients = metier.getAll();
        request.setAttribute("clients", clients);
        request.getRequestDispatcher("clients.jsp").forward(request, response);
    }
    
    private void ajouterClient(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Client c = new Client();
            c.setNom(request.getParameter("nom"));
            c.setPrenom(request.getParameter("prenom"));
            c.setAge(Integer.parseInt(request.getParameter("age")));
            
            metier.ajouter(c);
            response.sendRedirect("clients?action=list");
        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("ajouterClient.jsp").forward(request, response);
        }
    }
    
    private void afficherFormulaireModification(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Client client = metier.getById(id);
        request.setAttribute("client", client);
        request.getRequestDispatcher("modifierClient.jsp").forward(request, response);
    }
    
    private void modifierClient(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Client c = new Client();
            c.setId(Integer.parseInt(request.getParameter("id")));
            c.setNom(request.getParameter("nom"));
            c.setPrenom(request.getParameter("prenom"));
            c.setAge(Integer.parseInt(request.getParameter("age")));
            
            metier.modifier(c);
            response.sendRedirect("clients?action=list");
        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("modifierClient.jsp").forward(request, response);
        }
    }
    
    private void supprimerClient(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        metier.supprimer(id);
        response.sendRedirect("clients?action=list");
    }
    
    private void chercherClients(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String motCle = request.getParameter("motCle");
        List<Client> clients = metier.chercher(motCle);
        request.setAttribute("clients", clients);
        request.setAttribute("motCle", motCle);
        request.getRequestDispatcher("clients.jsp").forward(request, response);
    }
}