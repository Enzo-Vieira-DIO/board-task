package br.com.dio.dao;

import br.com.dio.model.Board;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoardDAO {
    public Board save(Board board) {
        String sql = "INSERT INTO board (name) VALUES (?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, board.getName());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    board.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar board", e);
        }
        return board;
    }

    public Optional<Board> findById(Long id) {
        String sql = "SELECT id, name, created_at FROM board WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Board board = new Board(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                    );
                    return Optional.of(board);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar board por ID", e);
        }
        return Optional.empty();
    }

    public Optional<Board> findByName(String name) {
        String sql = "SELECT id, name, created_at FROM board WHERE name = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Board board = new Board(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                    );
                    return Optional.of(board);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar board por nome", e);
        }
        return Optional.empty();
    }

    public List<Board> findAll() {
        String sql = "SELECT id, name, created_at FROM board";
        List<Board> boards = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                boards.add(new Board(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar boards", e);
        }
        return boards;
    }

    public void delete(Long id) {
        String sql = "DELETE FROM board WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar board", e);
        }
    }
}