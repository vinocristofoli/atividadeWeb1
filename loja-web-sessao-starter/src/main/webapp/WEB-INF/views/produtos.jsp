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
            <a href="${pageContext.request.contextPath}/">Início</a>
            <a class="ativo" href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a href="${pageContext.request.contextPath}/carrinho/itens">Carrinho <span class="contador">${sessionScope.carrinho.totalQuantidade}</span></a>
        </nav>
    </div>
</header>
<div class="grade-produtos">
    <c:forEach var="produto" items="${produtos}">
        <div class="produto-card">
            <h3>${produto.nome}</h3>
            <p>${produto.descricao}</p>
            <span class="preco">R$ ${produto.preco}</span>
            <form action="${pageContext.request.contextPath}/carrinho/itens" method="post">
                <input type="hidden" name="id" value="${produto.id}" />
                <button type="submit" class="btn btn-primario">Adicionar ao Carrinho</button>
            </form>
        </div>
    </c:forEach>
</div>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>