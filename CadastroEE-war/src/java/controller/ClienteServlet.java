package controller;

import model.Cliente;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import controller.ClienteFacadeLocal;

@WebServlet(name = "ClienteServlet", urlPatterns = {"/clientes"})
public class ClienteServlet extends HttpServlet {

    @EJB
    private ClienteFacadeLocal clienteFacade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> lista = clienteFacade.findAll();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<h1>Lista de Clientes</h1>");

        for (Cliente c : lista) {
            out.println("ID: " + c.getId() + "<br>");
            out.println("Nome: " + c.getNome() + "<br>");
            out.println("Email: " + c.getEmail() + "<br><hr>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");

        Cliente c = new Cliente();
        c.setNome(nome);
        c.setEmail(email);

        clienteFacade.create(c);

        response.sendRedirect("clientes");
    }
}