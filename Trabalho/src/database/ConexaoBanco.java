package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    private static final String URL = "jdbc:postgresql://localhost:5432/ProjectJava";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "luciana";

    public static Connection conectar() {
        try {
            // Carrega o driver na memória
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver do PostgreSQL não encontrado!");
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
            return null;
        }
    }
}