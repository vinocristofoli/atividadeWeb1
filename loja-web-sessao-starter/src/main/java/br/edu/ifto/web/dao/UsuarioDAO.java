package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UsuarioDAO {
    public Optional<Usuario> buscarPorEmailESenha(String email, String senha) {
        if (email == null || senha == null) {
            return Optional.empty();
        }

        String sql = "SELECT id, nome, email FROM usuario "
            + "WHERE LOWER(email) = LOWER(?) AND senha = ? AND ativo = TRUE";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email.trim());
            statement.setString(2, senha);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Usuario(
                        resultSet.getLong("id"),
                        resultSet.getString("nome"),
                        resultSet.getString("email")
                    ));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao autenticar usuário.", e);
        }
    }

    public Optional<Usuario> cadastrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?) RETURNING id, nome, email";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, usuario.getNome().trim());
            statement.setString(2, usuario.getEmail().trim());
            statement.setString(3, usuario.getSenha());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(new Usuario(
                        resultSet.getLong("id"),
                        resultSet.getString("nome"),
                        resultSet.getString("email")
                    ));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                return Optional.empty();
            }
            throw new IllegalStateException("Erro ao cadastrar usuário.", e);
        }
    }
}
