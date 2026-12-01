package br.com.dio.dao;

import br.com.dio.model.Card;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CardDAO {
    public Card save(Card card) {
        String sql = "INSERT INTO card (title, description, column_id, order_position) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, card.getTitle());
            stmt.setString(2, card.getDescription());
            stmt.setLong(3, card.getColumnId());
            stmt.setInt(4, card.getOrderPosition());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    card.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar card", e);
        }
        return card;
    }

    public Optional<Card> findById(Long id) {
        String sql = "SELECT id, title, description, column_id, order_position, created_at, updated_at FROM card WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Card card = new Card(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getLong("column_id"),
                        rs.getInt("order_position"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getTimestamp("updated_at").toLocalDateTime()
                    );
                    return Optional.of(card);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar card por ID", e);
        }
        return Optional.empty();
    }

    public List<Card> findByColumnId(Long columnId) {
        String sql = "SELECT id, title, description, column_id, order_position, created_at, updated_at FROM card WHERE column_id = ? ORDER BY order_position";
        List<Card> cards = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, columnId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    cards.add(new Card(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getLong("column_id"),
                        rs.getInt("order_position"),
                        rs.getTimestamp("created_at").toLocalDateTime(),
                        rs.getTimestamp("updated_at").toLocalDateTime()
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar cards da coluna", e);
        }
        return cards;
    }

    public void update(Card card) {
        String sql = "UPDATE card SET title = ?, description = ?, column_id = ?, order_position = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, card.getTitle());
            stmt.setString(2, card.getDescription());
            stmt.setLong(3, card.getColumnId());
            stmt.setInt(4, card.getOrderPosition());
            stmt.setLong(5, card.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar card", e);
        }
    }

    public void delete(Long id) {
        String sql = "DELETE FROM card WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar card", e);
        }
    }

    public void moveCard(Long cardId, Long newColumnId, int newOrderPosition) {
        String sql = "UPDATE card SET column_id = ?, order_position = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, newColumnId);
            stmt.setInt(2, newOrderPosition);
            stmt.setLong(3, cardId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao mover card", e);
        }
    }
}