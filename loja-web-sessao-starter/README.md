# Loja Web — projeto inicial

Projeto-base da atividade prática de Programação para Web I.

## Objetivo

Implementar uma pequena loja Web usando Java EE 8, Servlets, HttpSession, JSP, EL/JSTL e endpoints orientados a recursos.

## PostgreSQL

O login, o cadastro, o catálogo e os pedidos usam DAOs JDBC com PostgreSQL. O driver já é incluído pelo Maven. Por padrão, a aplicação conecta a `localhost:5432`, banco `loja_web`, usuário `postgres`. Configure as credenciais no ambiente antes de iniciar o servidor:

```powershell
$env:DB_USER = "postgres"
$env:DB_PASSWORD = "<admin123>"
$env:DB_URL = "jdbc:postgresql://localhost:5432/loja_web"
```

Crie o banco (se ainda não existir):

```powershell
createdb -U postgres loja_web
```

Na inicialização, a aplicação aplica automaticamente `src/main/resources/db/schema.sql` ao banco configurado. O schema cria `usuario`, `produto`, `pedido` e `pedido_item`, incluindo as chaves estrangeiras dos pedidos e dos itens, e insere produtos de exemplo caso ainda não existam. A aplicação pode reaplicá-lo sem apagar os dados: a atualização adiciona `usuario.ativo` a bancos criados com a versão anterior do schema e o índice único impede e-mails duplicados sem diferenciar maiúsculas de minúsculas.

Se a conexão ou a aplicação do schema falhar, a aplicação não inicia e registra o erro no log, em vez de aceitar requisições que falhariam depois. Mantenha o PostgreSQL e o banco `loja_web` disponíveis: cadastros e pedidos são persistidos nele e permanecem após reiniciar a aplicação. O listener também registra `inicioAplicacao` como um `Instant`; o listener de sessão mantém `sessoesAtivas` no contexto com atualização sincronizada.

## Importante

O fechamento da compra exige usuário autenticado. O usuário (`usuarioLogado`) e o carrinho (`carrinho`) ficam na `HttpSession`; o pedido e seus itens são persistidos em uma transação e o carrinho só é limpo após a confirmação.

## Endpoints esperados

- GET `/produtos`
- GET `/carrinho`
- GET `/checkout`
- POST `/pedidos`
- POST `/carrinho/itens`
- DELETE `/carrinho/itens?id={id}`
- DELETE `/carrinho`

## Restrições

- O carrinho deve ser mantido em `HttpSession`.
- O atributo da sessão deve se chamar `carrinho`.
- Não usar Scriptlets nas JSPs.
- Não usar variável `static` para armazenar carrinhos.
- Identificadores específicos devem ser enviados por query string quando aplicável.
