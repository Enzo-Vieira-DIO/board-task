package br.com.dio.dao;

import br.com.dio.model.BoardColumn;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoardColumnDAO {
    public BoardColumn save(BoardColumn column) {
        String sql = "INSERT INTO board_column (name, kind, order_position, board_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, column.getName());
            stmt.setString(2, column.getKind().name());
            stmt.setInt(3, column.getOrderPosition());
            stmt.setLong(4, column.getBoardId());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    column.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar coluna", e);
        }
        return column;
    }

    public Optional<BoardColumn> findById(Long id) {
        String sql = "SELECT id, name, kind, order_position, board_id, created_at FROM board_column WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    BoardColumn column = new BoardColumn(
                        rs.getLong("id"),
                        rs.getString("name"),
                        BoardColumn.ColumnKind.valueOf(rs.getString("kind")),
                        rs.getInt("order_position"),
                        rs.getLong("board_id"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                    );
                    return Optional.of(column);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar coluna por ID", e);
        }
        return Optional.empty();
    }

    public List<BoardColumn> findByBoardId(Long boardId) {
        String sql = "SELECT id, name, kind, order_position, board_id, created_at FROM board_column WHERE board_id = ? ORDER BY order_position";
        List<BoardColumn> columns = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, boardId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    columns.add(new BoardColumn(
                        rs.getLong("id"),
                        rs.getString("name"),
                        BoardColumn.ColumnKind.valueOf(rs.getString("kind")),
                        rs.getInt("order_position"),
                        rs.getLong("board_id"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar colunas do board", e);
        }
        return columns;
    }

    public void delete(Long id) {
        String sql = "DELETE FROM board_column WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar coluna", e);
        }
    }
}