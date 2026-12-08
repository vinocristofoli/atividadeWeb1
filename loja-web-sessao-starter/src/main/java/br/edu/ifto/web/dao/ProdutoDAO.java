package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProdutoDAO {
    public List<Produto> listarTodos() {
        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE ativo = TRUE ORDER BY id";
        List<Produto> produtos = new ArrayList<>();

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                produtos.add(mapearProduto(resultSet));
            }
            return produtos;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar produtos.", e);
        }
    }

    public Optional<Produto> buscarPorId(long id) {
        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE id = ? AND ativo = TRUE";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapearProduto(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar produto.", e);
        }
    }

    private Produto mapearProduto(ResultSet resultSet) throws SQLException {
        return new Produto(
            resultSet.getLong("id"),
            resultSet.getString("nome"),
            resultSet.getString("descricao"),
            resultSet.getBigDecimal("preco").doubleValue()
        );
    }
}
