package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;
import java.sql.*;
import java.util.Optional;

public class UsuarioJdbcRepository implements UsuarioRepository {

    @Override
    public Optional<Usuario> buscarPorEmailESenha(String email, String senha) {
        if (email == null || senha == null) {
            return Optional.empty();
        }

        String sql = "SELECT nome, email, senha FROM usuario WHERE LOWER(email) = LOWER(?) AND senha = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email.trim());
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario(
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                    );
                    return Optional.of(u);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao autenticar usuário", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean cadastrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome().trim());
            stmt.setString(2, usuario.getEmail().trim());
            stmt.setString(3, usuario.getSenha());
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                return false;
            }
            throw new RuntimeException("Erro ao cadastrar usuário", e);
        }
    }
}