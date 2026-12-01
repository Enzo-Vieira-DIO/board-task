# Board de Tarefas - Kanban

Projeto prático da formação **Java Fundamentals** da DIO (Digital Innovation One).
Módulo: *Gerenciando Exceções, IO e Dependências em Java* → Submódulo: *Criando seu Board de Tarefas com Java*.

## 🎯 Objetivo

Implementar um board de tarefas estilo Kanban com:
- **Java 17**
- **JDBC** + **SQLite** (banco embarcado, sem instalação)
- **Liquibase** para migrações de schema
- **Maven** para build e dependências
- Arquitetura em camadas: Model → DAO → Service → UI (Console)

## 📦 Estrutura do Projeto

```
board-task/
├── pom.xml
├── README.md
├── run.sh
├── run.bat
└── src/
    └── main/
        ├── java/br/com/dio/
        │   ├── Main.java
        │   ├── model/
        │   │   ├── Board.java
        │   │   ├── BoardColumn.java
        │   │   └── Card.java
        │   ├── dao/
        │   │   ├── ConnectionFactory.java
        │   │   ├── BoardDAO.java
        │   │   ├── BoardColumnDAO.java
        │   │   └── CardDAO.java
        │   ├── service/
        │   │   ├── BoardService.java
        │   │   └── CardService.java
        │   └── ui/
        │       └── MainScreen.java
        └── resources/
            └── db/changelog/
                ├── db.changelog-master.xml
                └── changes/
                    ├── 001-create-board-table.xml
                    ├── 002-create-column-table.xml
                    ├── 003-create-card-table.xml
                    └── 004-insert-default-columns.xml
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Linux/macOS
```bash
chmod +x run.sh
./run.sh
```

### Windows
```cmd
run.bat
```

### Ou via Maven direto
```bash
mvn clean compile exec:java -Dexec.mainClass=br.com.dio.Main
```

## 🗄️ Banco de Dados

- SQLite arquivo local: `board.db` (criado automaticamente)
- Migrações Liquibase executadas na inicialização
- Tabelas:
  - `board` — boards do usuário
  - `board_column` — colunas do Kanban (Iniciado, Em Execução, Concluído, Cancelado)
  - `card` — cards/tarefas

## 🎮 Funcionalidades

1. **Ver board** — visualização tabular das colunas e cards
2. **Criar card** — adicionar tarefa em qualquer coluna
3. **Mover card** — arrastar entre colunas (kanban)
4. **Editar card** — alterar título/descrição
5. **Excluir card** — remover tarefa

## 📚 Conceitos Aplicados

- **Exceções**: try-with-resources, custom exceptions, error handling
- **IO**: Resources (migrações XML), file-based SQLite
- **Dependências**: Maven, Liquibase, SQLite JDBC, SLF4J
- **JDBC**: PreparedStatement, ResultSet, Connection management
- **Liquibase**: XML changelogs, versionamento de schema
- **Clean Architecture**: Separação Model/DAO/Service/UI

## 📝 Licença

Projeto educacional DIO. Livre para estudo e portfólio.