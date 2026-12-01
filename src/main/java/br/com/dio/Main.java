package br.com.dio;

import br.com.dio.ui.MainScreen;
import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import java.sql.Connection;

import br.com.dio.dao.ConnectionFactory;

public class Main {
    public static void main(String[] args) {
        runMigrations();
        new MainScreen().start();
        ConnectionFactory.closeConnection();
    }

    private static void runMigrations() {
        try (Connection conn = ConnectionFactory.getConnection()) {
            Database database = DatabaseFactory.getInstance()
                .findCorrectDatabaseImplementation(new JdbcConnection(conn));
            Liquibase liquibase = new Liquibase(
                "db/changelog/db.changelog-master.xml",
                new ClassLoaderResourceAccessor(),
                database
            );
            liquibase.update();
            System.out.println("Migrações executadas com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro ao executar migrações: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}