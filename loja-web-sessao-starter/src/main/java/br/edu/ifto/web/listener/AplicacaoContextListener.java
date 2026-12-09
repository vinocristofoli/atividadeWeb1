package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;

public class AplicacaoContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();

        try (Connection connection = ConnectionFactory.getConnection()) {
            if (!connection.isValid(2)) {
                throw new SQLException("A conexão com PostgreSQL não está válida.");
            }
            aplicarSchema(connection);
            context.log("Conexão com PostgreSQL estabelecida.");
        } catch (SQLException | IOException e) {
            context.log("Falha ao conectar ou inicializar o PostgreSQL.", e);
            throw new IllegalStateException(
                "A aplicação não pode iniciar sem um PostgreSQL acessível e o schema aplicado.", e);
        }

        context.setAttribute("inicioAplicacao", Instant.now());
        context.setAttribute("sessoesAtivas", 0);
    }

    private void aplicarSchema(Connection connection) throws SQLException, IOException {
        try (InputStream input = getClass().getResourceAsStream("/db/schema.sql")) {
            if (input == null) {
                throw new IOException("O recurso /db/schema.sql não foi encontrado.");
            }

            String schema = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            try (Statement statement = connection.createStatement()) {
                for (String comando : schema.split(";")) {
                    if (!comando.isBlank()) {
                        statement.execute(comando);
                    }
                }
            }
        }
    }
}
