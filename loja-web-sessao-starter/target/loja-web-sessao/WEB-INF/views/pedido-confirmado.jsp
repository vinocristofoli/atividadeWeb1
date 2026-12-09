<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pedido confirmado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="container secao">
    <h1>Compra confirmada</h1>
    <p>Seu pedido número ${pedidoId} foi registrado com sucesso.</p>
    <a class="btn btn-primario" href="${pageContext.request.contextPath}/produtos">Continuar comprando</a>
</main>
</body>
</html>
