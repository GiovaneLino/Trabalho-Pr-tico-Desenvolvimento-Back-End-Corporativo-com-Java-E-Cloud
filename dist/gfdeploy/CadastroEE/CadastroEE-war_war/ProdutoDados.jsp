<%@page import="model.Produto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Produto produto = (Produto) request.getAttribute("produto");

    String acao = "incluir";

    if (produto == null) {
        produto = new Produto();
    } else {
        acao = "alterar";
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dados do Produto</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>

<body class="container">

    <h1 class="mt-4 mb-4">Dados do Produto</h1>

    <form action="ServletProdutoFC" method="post" class="form">

        <input type="hidden" name="acao" value="<%= acao %>">

        <% if (acao.equals("alterar")) { %>
            <input type="hidden" name="id" value="<%= produto.getId() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nome:</label>
            <input type="text"
                   name="nome"
                   class="form-control"
                   value="<%= produto.getNome() == null ? "" : produto.getNome() %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Quantidade:</label>
            <input type="text"
                   name="quantidade"
                   class="form-control"
                   value="<%= produto.getQuantidade() == null ? "" : produto.getQuantidade() %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Preço de Venda:</label>
            <input type="text"
                   name="precoVenda"
                   class="form-control"
                   value="<%= produto.getPrecoVenda() == null ? "" : produto.getPrecoVenda() %>">
        </div>

        <input type="submit"
               class="btn btn-primary"
               value="<%= acao.equals("incluir") ? "Adicionar Produto" : "Alterar Produto" %>">

    </form>

</body>
</html>