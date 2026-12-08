<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Autenticação e Cadastro - Loja Web</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        .abas { display: flex; border-bottom: 2px solid #e2e8f0; margin-bottom: 20px; }
        .aba-btn { flex: 1; padding: 10px; background: none; border: none; font-size: 1rem; cursor: pointer; font-weight: bold; color: #64748b; }
        .aba-btn.ativo { color: #2563eb; border-bottom: 3px solid #2563eb; }
        .form-bloco { display: none; }
        .form-bloco.ativo { display: block; }
    </style>
</head>
<body>

<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>

        <nav class="menu">
            <a href="${pageContext.request.contextPath}/">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>
            <a href="${pageContext.request.contextPath}/carrinho/itens">Carrinho</a>
        </nav>
    </div>
</header>

<main class="login-container">
    <section class="login-card">

        <!-- Alternador entre Login e Cadastro -->
        <div class="abas">
            <button type="button" class="aba-btn ${empty abaAtiva || abaAtiva == 'login' ? 'ativo' : ''}" onclick="alternarAba('login')">Entrar</button>
            <button type="button" class="aba-btn ${abaAtiva == 'cadastrar' ? 'ativo' : ''}" onclick="alternarAba('cadastrar')">Cadastrar-se</button>
        </div>

        <!-- FORMULÁRIO DE LOGIN -->
        <div id="bloco-login" class="form-bloco ${empty abaAtiva || abaAtiva == 'login' ? 'ativo' : ''}">
            <div class="login-cabecalho">
                <h2>Entre na sua conta</h2>
                <p>Informe seu e-mail e senha para continuar.</p>
            </div>

            <c:if test="${not empty erro}">
                <div class="mensagem erro">
                        ${erro}
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/login" method="post">
                <input type="hidden" name="acao" value="login" />

                <div class="campo">
                    <label for="email">E-mail</label>
                    <input type="email" id="email" name="email" value="${emailAnterior}" placeholder="Digite seu e-mail" required>
                </div>

                <div class="campo">
                    <label for="senha">Senha</label>
                    <input type="password" id="senha" name="senha" placeholder="Digite sua senha" required>
                </div>

                <button class="btn btn-primario btn-bloco" type="submit">Entrar</button>
            </form>
        </div>

        <!-- FORMULÁRIO DE CADASTRO -->
        <div id="bloco-cadastrar" class="form-bloco ${abaAtiva == 'cadastrar' ? 'ativo' : ''}">
            <div class="login-cabecalho">
                <h2>Crie sua conta</h2>
                <p>Preencha os dados abaixo para se cadastrar.</p>
            </div>

            <c:if test="${not empty erroCadastro}">
                <div class="mensagem erro">
                        ${erroCadastro}
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/login" method="post">
                <input type="hidden" name="acao" value="cadastrar" />

                <div class="campo">
                    <label for="nome">Nome completo</label>
                    <input type="text" id="nome" name="nome" value="${nomeAnterior}" placeholder="Digite seu nome completo" required>
                </div>

                <div class="campo">
                    <label for="emailCadastro">E-mail</label>
                    <input type="email" id="emailCadastro" name="email" value="${emailAnteriorCadastro}" placeholder="Digite seu e-mail" required>
                </div>

                <div class="campo">
                    <label for="senhaCadastro">Senha</label>
                    <input type="password" id="senhaCadastro" name="senha" placeholder="Crie uma senha" required>
                </div>

                <button class="btn btn-primario btn-bloco" type="submit">Criar conta</button>
            </form>
        </div>

    </section>
</main>

<footer>
    <div class="container">
        Programação para Web I
    </div>
</footer>

<script>
    function alternarAba(aba) {
        document.querySelectorAll('.aba-btn').forEach(btn => btn.classList.remove('ativo'));
        document.querySelectorAll('.form-bloco').forEach(form => form.classList.remove('ativo'));

        if (aba === 'cadastrar') {
            document.querySelectorAll('.aba-btn')[1].classList.add('ativo');
            document.getElementById('bloco-cadastrar').classList.add('ativo');
        } else {
            document.querySelectorAll('.aba-btn')[0].classList.add('ativo');
            document.getElementById('bloco-login').classList.add('ativo');
        }
    }
</script>

</body>
</html>