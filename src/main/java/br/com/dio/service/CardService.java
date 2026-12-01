package br.com.dio.service;

import br.com.dio.dao.CardDAO;
import br.com.dio.model.Card;
import java.util.List;
import java.util.Optional;

public class CardService {
    private final CardDAO cardDAO = new CardDAO();

    public Card createCard(String title, String description, Long columnId) {
        int maxOrder = getMaxOrder(columnId);
        Card card = new Card();
        card.setTitle(title);
        card.setDescription(description);
        card.setColumnId(columnId);
        card.setOrderPosition(maxOrder + 1);
        return cardDAO.save(card);
    }

    private int getMaxOrder(Long columnId) {
        List<Card> cards = cardDAO.findByColumnId(columnId);
        return cards.stream().mapToInt(Card::getOrderPosition).max().orElse(-1);
    }

    public Optional<Card> findById(Long id) {
        return cardDAO.findById(id);
    }

    public List<Card> findByColumnId(Long columnId) {
        return cardDAO.findByColumnId(columnId);
    }

    public void updateCard(Long id, String title, String description) {
        cardDAO.findById(id).ifPresent(card -> {
            card.setTitle(title);
            card.setDescription(description);
            cardDAO.update(card);
        });
    }

    public void moveCard(Long cardId, Long newColumnId, int newOrderPosition) {
        cardDAO.moveCard(cardId, newColumnId, newOrderPosition);
    }

    public void deleteCard(Long id) {
        cardDAO.delete(id);
    }
}