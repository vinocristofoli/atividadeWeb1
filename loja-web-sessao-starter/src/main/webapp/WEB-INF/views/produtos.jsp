<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Produtos</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div><h1>Loja Web</h1></div>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a class="ativo" href="produtos">Produtos</a>
            <a href="carrinho">Carrinho <span class="contador">2</span></a>
        </nav>
    </div>
</header>
<div class="grade-produtos">
    <jsp:useBean id="produtos" scope="request" type="java.util.List"/>
    <c:forEach var="produto" items="${produtos}">
        <div class="produto-card">
            <h3>${produto.nome}</h3>
            <p>${produto.descricao}</p>
            <span class="preco">R$ ${produto.preco}</span>
            <form action="carrinho/itens" method="post">
                <input type="hidden" name="id" value="${produto.id}" />
                <button type="submit" class="btn btn-primario">Adicionar ao Carrinho</button>
            </form>
        </div>
    </c:forEach>
</div>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>