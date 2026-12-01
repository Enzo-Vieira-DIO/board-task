package br.com.dio.model;

import java.time.LocalDateTime;
import java.util.List;

public class BoardColumn {
    private Long id;
    private String name;
    private ColumnKind kind;
    private int orderPosition;
    private Long boardId;
    private LocalDateTime createdAt;
    private List<Card> cards;

    public BoardColumn() {}

    public BoardColumn(Long id, String name, ColumnKind kind, int orderPosition, Long boardId, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.kind = kind;
        this.orderPosition = orderPosition;
        this.boardId = boardId;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ColumnKind getKind() { return kind; }
    public void setKind(ColumnKind kind) { this.kind = kind; }

    public int getOrderPosition() { return orderPosition; }
    public void setOrderPosition(int orderPosition) { this.orderPosition = orderPosition; }

    public Long getBoardId() { return boardId; }
    public void setBoardId(Long boardId) { this.boardId = boardId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Card> getCards() { return cards; }
    public void setCards(List<Card> cards) { this.cards = cards; }

    public enum ColumnKind {
        INITIAL, IN_PROGRESS, FINAL, CANCELLED
    }
}