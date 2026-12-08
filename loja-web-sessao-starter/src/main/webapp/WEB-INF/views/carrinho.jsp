<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<fmt:setLocale value="pt_BR" />
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a class="ativo" href="${pageContext.request.contextPath}/carrinho/itens">Carrinho <span class="contador">${totalQuantidade}</span></a>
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
            <c:if test="${not empty erroPedido}">
                <p class="aviso" role="alert">${erroPedido}</p>
            </c:if>
            <c:forEach var="item" items="${items}">
                <div class="item-carrinho">
                    <div class="item-info">
                        <h3>${item.produto.nome}</h3>
                        <div class="quantidade"><span>Quantidade:</span> <strong>${item.quantidade}</strong></div>
                        <div class="subtotal"><span>Subtotal:</span> <strong>R$ ${item.subtotal}</strong></div>
                    </div>

                    <form action="${pageContext.request.contextPath}/carrinho/itens" method="POST">
                        <input type="hidden" name="id" value="${item.produto.id}" />
                        <input type="hidden" name="acao" value="remover" />
                        <button type="submit" class="btn-remover">Remover</button>
                    </form>
                </div>
            </c:forEach>
        </section>

        <aside class="resumo">
            <h3>Resumo do pedido</h3>
            <div class="resumo-linha"><span>Itens</span><strong>${totalQuantidade}</strong></div>
            <div class="resumo-linha total"><span>Total</span><strong><fmt:formatNumber value="${valorTotal}" type="currency" currencySymbol="R$" /></strong></div>
            <a class="btn btn-secundario btn-bloco" href="${pageContext.request.contextPath}/produtos">Continuar comprando</a>
            <c:if test="${not empty items}">
                <form action="${pageContext.request.contextPath}/checkout" method="get">
                    <button class="btn btn-primario btn-bloco" type="submit">Finalizar compra</button>
                </form>
            </c:if>
            <button class="btn btn-perigo btn-bloco" id="limpar-carrinho" type="button">Limpar carrinho</button>
            <p id="erro-limpar-carrinho" class="aviso" role="alert" hidden></p>
        </aside>
    </div>
</main>

<script>
    document.getElementById("limpar-carrinho").addEventListener("click", async () => {
        const mensagemErro = document.getElementById("erro-limpar-carrinho");
        mensagemErro.hidden = true;

        try {
            const resposta = await fetch("${pageContext.request.contextPath}/carrinho", { method: "DELETE" });
            if (!resposta.ok) {
                throw new Error("O servidor não conseguiu limpar o carrinho.");
            }

            window.location.assign("${pageContext.request.contextPath}/carrinho/itens");
        } catch (erro) {
            mensagemErro.textContent = "Não foi possível limpar o carrinho. Tente novamente.";
            mensagemErro.hidden = false;
            console.error("Falha ao limpar o carrinho.", erro);
        }
    });
</script>
<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>
