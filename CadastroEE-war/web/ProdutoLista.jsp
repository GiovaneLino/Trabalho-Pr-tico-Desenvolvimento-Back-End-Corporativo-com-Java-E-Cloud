<%@page import="java.util.List"%>
<%@page import="model.Produto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Listagem de Produtos</title>
        
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body class="container">
        <h1>Listagem de Produtos</h1>

        <a href="ServletProdutoFC?acao=formIncluir" class="btn btn-primary m-2">Novo Produto</a>

   

        <table class="table table-striped">
            <tr class="table-dark">
                <th>#</th>
                <th>Nome</th>
                <th>Quantidade</th>
                <th>Preço de Venda</th>
                <th>Opções</th>
            </tr>

            <%
                List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");

                if (produtos != null) {
                    for (Produto produto : produtos) {
            %>
                        <tr>
                            <td><%= produto.getId() %></td>
                            <td><%= produto.getNome() %></td>
                            <td><%= produto.getQuantidade() %></td>
                            <td><%= produto.getPrecoVenda() %></td>
                            <td>
                                <a href="ServletProdutoFC?acao=formAlterar&id=<%= produto.getId() %>" class="btn btn-primary btn-sm">Alterar</a>
                                |
                                <a href="ServletProdutoFC?acao=excluir&id=<%= produto.getId() %>" class="btn btn-danger btn-sm">Excluir</a>
                            </td>
                        </tr>
            <%
                    }
                }
            %>
        </table>
    </body>
</html>