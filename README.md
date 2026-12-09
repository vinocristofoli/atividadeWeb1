# Loja Web — projeto inicial
Aluno: Vinícius Parente Cristófoli

Projeto-base da atividade prática de Programação para Web I.

## Objetivo

Implementar uma pequena loja Web usando Java EE 8, Servlets, HttpSession, JSP, EL/JSTL e endpoints orientados a recursos.

## PostgreSQL

O login e o cadastro de usuários usam PostgreSQL via JDBC. O driver já é incluído pelo Maven. Por padrão, a aplicação conecta a `localhost:5432`, banco `loja_web`, usuário `postgres`. Configure as credenciais no ambiente antes de iniciar o servidor:

```powershell
$env:DB_USER = "postgres"
$env:DB_PASSWORD = "<senha do PostgreSQL>"
# Opcional, se o host/porta/banco forem diferentes:
$env:DB_URL = "jdbc:postgresql://localhost:5432/loja_web"
```

Crie o banco (se ainda não existir) e aplique o schema:

```powershell
createdb -U postgres loja_web
psql -U postgres -d loja_web -f src/main/resources/db/schema.sql
```

O cadastro persiste em `usuario`; o índice único impede e-mails duplicados sem diferenciar maiúsculas de minúsculas.

## Importante

Os arquivos Java fornecidos são apenas esqueletos e não possuem a implementação da atividade.
As páginas JSP possuem conteúdo estático propositalmente. O aluno deverá substituir os dados fixos por dados enviados pelos Servlets e acessados com Expression Language/JSTL.

## Endpoints esperados

- GET `/produtos`
- GET `/carrinho`
- POST `/carrinho/itens`
- DELETE `/carrinho/itens?id={id}`
- DELETE `/carrinho`

## Restrições

- O carrinho deve ser mantido em `HttpSession`.
- O atributo da sessão deve se chamar `carrinho`.
- Não usar Scriptlets nas JSPs.
- Não usar variável `static` para armazenar carrinhos.
- Identificadores específicos devem ser enviados por query string quando aplicável.
