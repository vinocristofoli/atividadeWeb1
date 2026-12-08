<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a class="ativo" href="carrinho">Carrinho <span class="contador">3</span></a>
        </nav>
    </div>
</header>

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Meu carrinho</h2>
        </div>
    </div>

    <div class="carrinho-layout">
        <section class="carrinho-produtos">
            <c:forEach var="item" items="${items}">
                <div class="item-carrinho">
                    <div class="item-info">
                        <h3>${item.produto.nome}</h3>
                        <div class="quantidade"><span>Quantidade:</span> <strong>${item.quantidade}</strong></div>
                        <div class="subtotal"><span>Subtotal:</span> <strong>R$ ${item.subtotal}</strong></div>
                    </div>

                    <form action="${pageContext.request.contextPath}/carrinho/itens" method="POST">
                        <input type="hidden" name="id" value="${item.produto.id}" />
                        <button type="submit" class="btn-remover">Remover</button>
                    </form>
                </div>
            </c:forEach>
        </section>

        <aside class="resumo">
            <h3>Resumo do pedido</h3>
            <div class="resumo-linha"><span>Itens</span><strong>0</strong></div>
            <div class="resumo-linha total"><span>Total</span><strong>R$ 00,00</strong></div>
            <a class="btn btn-secundario btn-bloco" href="produtos">Continuar comprando</a>
            <button class="btn btn-perigo btn-bloco" type="button">Limpar carrinho</button>
        </aside>
    </div>
</main>

<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
