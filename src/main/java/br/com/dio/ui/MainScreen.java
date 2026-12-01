package br.com.dio.ui;

import br.com.dio.dao.BoardColumnDAO;
import br.com.dio.model.Board;
import br.com.dio.model.BoardColumn;
import br.com.dio.model.Card;
import br.com.dio.service.BoardService;
import br.com.dio.service.CardService;

import java.util.List;
import java.util.Scanner;

public class MainScreen {
    private final BoardService boardService = new BoardService();
    private final CardService cardService = new CardService();
    private final BoardColumnDAO columnDAO = new BoardColumnDAO();
    private final Scanner scanner = new Scanner(System.in);
    private Board currentBoard;

    public void start() {
        System.out.println("=== BOARD DE TAREFAS - KANBAN ===");
        initializeBoard();
        showMenu();
    }

    private void initializeBoard() {
        System.out.print("Nome do board (Enter para 'Meu Board'): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "Meu Board";

        currentBoard = boardService.findByName(name).orElseGet(() -> boardService.createBoard(name));
        System.out.println("Board carregado: " + currentBoard.getName());
    }

    private void showMenu() {
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Ver board");
            System.out.println("2 - Criar card");
            System.out.println("3 - Mover card");
            System.out.println("4 - Editar card");
            System.out.println("5 - Excluir card");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> showBoard();
                case "2" -> createCard();
                case "3" -> moveCard();
                case "4" -> editCard();
                case "5" -> deleteCard();
                case "0" -> { System.out.println("Até logo!"); return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void showBoard() {
        List<BoardColumn> columns = boardService.getColumns(currentBoard.getId());
        System.out.println("\n=== " + currentBoard.getName().toUpperCase() + " ===");

        int maxCards = columns.stream()
            .mapToInt(c -> cardService.findByColumnId(c.getId()).size())
            .max().orElse(0);

        // Header
        for (BoardColumn col : columns) {
            System.out.printf("| %-20s ", truncate(col.getName(), 20));
        }
        System.out.println("|");

        // Separator
        for (BoardColumn col : columns) {
            System.out.print("|----------------------");
        }
        System.out.println("|");

        // Cards rows
        for (int i = 0; i < maxCards; i++) {
            for (BoardColumn col : columns) {
                List<Card> cards = cardService.findByColumnId(col.getId());
                if (i < cards.size()) {
                    Card card = cards.get(i);
                    System.out.printf("| %-20s ", truncate(card.getTitle(), 20));
                } else {
                    System.out.printf("| %-20s ", "");
                }
            }
            System.out.println("|");
        }
        System.out.println();
    }

    private void createCard() {
        List<BoardColumn> columns = boardService.getColumns(currentBoard.getId());
        System.out.println("\n--- CRIAR CARD ---");
        for (int i = 0; i < columns.size(); i++) {
            System.out.println((i + 1) + " - " + columns.get(i).getName());
        }
        System.out.print("Coluna (número): ");
        int colIdx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        if (colIdx < 0 || colIdx >= columns.size()) {
            System.out.println("Coluna inválida!");
            return;
        }
        System.out.print("Título: ");
        String title = scanner.nextLine().trim();
        System.out.print("Descrição: ");
        String desc = scanner.nextLine().trim();

        Card card = cardService.createCard(title, desc, columns.get(colIdx).getId());
        System.out.println("Card criado: " + card.getTitle());
    }

    private void moveCard() {
        List<BoardColumn> columns = boardService.getColumns(currentBoard.getId());
        System.out.println("\n--- MOVER CARD ---");
        showBoard();
        System.out.print("ID do card: ");
        Long cardId = Long.parseLong(scanner.nextLine().trim());
        System.out.print("Nova coluna (número): ");
        int colIdx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        if (colIdx < 0 || colIdx >= columns.size()) {
            System.out.println("Coluna inválida!");
            return;
        }
        System.out.print("Posição na coluna: ");
        int pos = Integer.parseInt(scanner.nextLine().trim());

        cardService.moveCard(cardId, columns.get(colIdx).getId(), pos);
        System.out.println("Card movido!");
    }

    private void editCard() {
        System.out.println("\n--- EDITAR CARD ---");
        System.out.print("ID do card: ");
        Long cardId = Long.parseLong(scanner.nextLine().trim());
        cardService.findById(cardId).ifPresentOrElse(card -> {
            System.out.print("Novo título (Enter mantém): ");
            String title = scanner.nextLine().trim();
            System.out.print("Nova descrição (Enter mantém): ");
            String desc = scanner.nextLine().trim();
            if (!title.isEmpty() || !desc.isEmpty()) {
                cardService.updateCard(cardId,
                    title.isEmpty() ? card.getTitle() : title,
                    desc.isEmpty() ? card.getDescription() : desc);
                System.out.println("Card atualizado!");
            }
        }, () -> System.out.println("Card não encontrado!"));
    }

    private void deleteCard() {
        System.out.println("\n--- EXCLUIR CARD ---");
        System.out.print("ID do card: ");
        Long cardId = Long.parseLong(scanner.nextLine().trim());
        cardService.deleteCard(cardId);
        System.out.println("Card excluído!");
    }

    private String truncate(String str, int len) {
        if (str == null) return "";
        return str.length() > len ? str.substring(0, len - 3) + "..." : str;
    }
}