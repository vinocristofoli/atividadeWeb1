package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.Instant;

public class AplicacaoContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        context.setAttribute("inicioAplicacao", Instant.now());
        context.setAttribute("sessoesAtivas", 0);

        try (Connection connection = ConnectionFactory.getConnection()) {
            if (!connection.isValid(2)) {
                throw new SQLException("A conexão com PostgreSQL não está válida.");
            }
            context.log("Conexão com PostgreSQL estabelecida.");
        } catch (SQLException e) {
            context.log("Falha ao testar a conexão com PostgreSQL.", e);
        }
    }
}
