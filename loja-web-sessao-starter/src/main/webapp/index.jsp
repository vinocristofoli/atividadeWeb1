<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Início - Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>

        <nav class="menu">
            <a class="ativo" href="${pageContext.request.contextPath}/">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a href="${pageContext.request.contextPath}/carrinho/itens">Carrinho</a>
        </nav>

        <div class="usuario-area">
            <c:choose>
                <c:when test="${not empty sessionScope.usuarioLogado}">
                    <span>Olá, <strong>${sessionScope.usuarioLogado.nome}</strong></span>
                    <a href="${pageContext.request.contextPath}/logout" class="btn btn-secundario">Sair</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/login" class="btn btn-primario">Entrar</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>

<main class="container secao">
    <h2>Sua loja de equipamentos de informática</h2>
    <p>Aproveite nossas ofertas!</p>

    <div style="margin-top: 20px;">
        <a class="btn btn-primario" href="${pageContext.request.contextPath}/produtos">Ver produtos</a>
        <a class="btn btn-secundario" href="${pageContext.request.contextPath}/carrinho/itens">Meu carrinho</a>
    </div>
</main>

<footer>
    <div class="container">
        Programação para Web I
        <p>Aplicação iniciada em: ${applicationScope.inicioAplicacao}</p>
        <p>Sessões ativas: ${applicationScope.sessoesAtivas}</p>
    </div>
</footer>

</body>
</html>