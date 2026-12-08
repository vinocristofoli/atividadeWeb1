package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDAO {
    public long registrarPedido(long usuarioId, List<ItemCarrinho> itens) {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter pelo menos um item.");
        }

        String pedidoSql = "INSERT INTO pedido (usuario_id, total) VALUES (?, 0) RETURNING id";
        String produtoSql = "SELECT preco FROM produto WHERE id = ? AND ativo = TRUE FOR SHARE";
        String itemSql = "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) "
            + "VALUES (?, ?, ?, ?)";
        String totalSql = "UPDATE pedido SET total = ? WHERE id = ?";

        try (Connection connection = ConnectionFactory.getConnection()) {
            connection.setAutoCommit(false);

            try {
                long pedidoId;
                try (PreparedStatement statement = connection.prepareStatement(pedidoSql)) {
                    statement.setLong(1, usuarioId);
                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Não foi possível gerar o identificador do pedido.");
                        }
                        pedidoId = resultSet.getLong("id");
                    }
                }

                BigDecimal total = BigDecimal.ZERO;
                try (PreparedStatement produtoStatement = connection.prepareStatement(produtoSql);
                     PreparedStatement itemStatement = connection.prepareStatement(itemSql)) {
                    for (ItemCarrinho item : itens) {
                        if (item == null || item.getProduto() == null || item.getQuantidade() <= 0) {
                            throw new IllegalArgumentException("O carrinho contém um item inválido.");
                        }

                        produtoStatement.setLong(1, item.getProduto().getId());
                        BigDecimal precoUnitario;
                        try (ResultSet resultSet = produtoStatement.executeQuery()) {
                            if (!resultSet.next()) {
                                throw new SQLException("Um produto do pedido não está mais disponível.");
                            }
                            precoUnitario = resultSet.getBigDecimal("preco");
                        }

                        itemStatement.setLong(1, pedidoId);
                        itemStatement.setLong(2, item.getProduto().getId());
                        itemStatement.setInt(3, item.getQuantidade());
                        itemStatement.setBigDecimal(4, precoUnitario);
                        itemStatement.executeUpdate();

                        total = total.add(precoUnitario.multiply(BigDecimal.valueOf(item.getQuantidade())));
                    }
                }

                try (PreparedStatement statement = connection.prepareStatement(totalSql)) {
                    statement.setBigDecimal(1, total);
                    statement.setLong(2, pedidoId);
                    statement.executeUpdate();
                }

                connection.commit();
                return pedidoId;
            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao registrar pedido.", e);
        }
    }
}
