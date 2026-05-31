package controller;

import jakarta.ejb.EJB;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Produto;

public class ServletProdutoFC extends HttpServlet {

    @EJB
    ProdutoFacadeLocal facade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");
        String destino = "ProdutoLista.jsp";

        if (acao == null) {
            acao = "listar";
        }

        if (acao.equals("listar")) {
            request.setAttribute("produtos", facade.findAll());
        }

        if (acao.equals("formIncluir")) {
            destino = "ProdutoDados.jsp";
        }

        if (acao.equals("formAlterar")) {
            Integer id = Integer.valueOf(request.getParameter("id"));
            Produto produto = facade.find(id);

            request.setAttribute("produto", produto);
            destino = "ProdutoDados.jsp";
        }

        if (acao.equals("excluir")) {
            Integer id = Integer.valueOf(request.getParameter("id"));
            Produto produto = facade.find(id);

            facade.remove(produto);

            request.setAttribute("produtos", facade.findAll());
        }

        if (acao.equals("alterar")) {
            Integer id = Integer.valueOf(request.getParameter("id"));
            Produto produto = facade.find(id);

            produto.setNome(request.getParameter("nome"));
            produto.setQuantidade(Integer.valueOf(request.getParameter("quantidade")));
            produto.setPrecoVenda(Double.valueOf(request.getParameter("precoVenda")));

            facade.edit(produto);

            request.setAttribute("produtos", facade.findAll());
        }

        if (acao.equals("incluir")) {
            Produto produto = new Produto();

            produto.setNome(request.getParameter("nome"));
            produto.setQuantidade(Integer.valueOf(request.getParameter("quantidade")));
            produto.setPrecoVenda(Double.valueOf(request.getParameter("precoVenda")));

            facade.create(produto);

            request.setAttribute("produtos", facade.findAll());
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(destino);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}