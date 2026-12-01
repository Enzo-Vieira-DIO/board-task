package br.com.dio.service;

import br.com.dio.dao.BoardDAO;
import br.com.dio.dao.BoardColumnDAO;
import br.com.dio.model.Board;
import br.com.dio.model.BoardColumn;
import java.util.List;
import java.util.Optional;

public class BoardService {
    private final BoardDAO boardDAO = new BoardDAO();
    private final BoardColumnDAO columnDAO = new BoardColumnDAO();

    public Board createBoard(String name) {
        Board board = new Board();
        board.setName(name);
        board = boardDAO.save(board);
        createDefaultColumns(board.getId());
        return boardDAO.findById(board.getId()).orElseThrow();
    }

    private void createDefaultColumns(Long boardId) {
        String[] names = {"Iniciado", "Em Execução", "Concluído", "Cancelado"};
        BoardColumn.ColumnKind[] kinds = {
            BoardColumn.ColumnKind.INITIAL,
            BoardColumn.ColumnKind.IN_PROGRESS,
            BoardColumn.ColumnKind.FINAL,
            BoardColumn.ColumnKind.CANCELLED
        };
        for (int i = 0; i < names.length; i++) {
            BoardColumn column = new BoardColumn();
            column.setName(names[i]);
            column.setKind(kinds[i]);
            column.setOrderPosition(i);
            column.setBoardId(boardId);
            columnDAO.save(column);
        }
    }

    public Optional<Board> findById(Long id) {
        return boardDAO.findById(id);
    }

    public Optional<Board> findByName(String name) {
        return boardDAO.findByName(name);
    }

    public List<Board> findAll() {
        return boardDAO.findAll();
    }

    public List<BoardColumn> getColumns(Long boardId) {
        return columnDAO.findByBoardId(boardId);
    }

    public void deleteBoard(Long id) {
        boardDAO.delete(id);
    }
}