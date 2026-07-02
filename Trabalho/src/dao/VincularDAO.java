package dao;

import database.ConexaoBanco;
import exceptions.ConnectionErrorException;
import exceptions.InsertErrorException;
import model.Vincular;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VincularDAO {

    public boolean cadastrarVinculo(Vincular nm) throws InsertErrorException, ConnectionErrorException {
        String sql = "INSERT INTO ninja_missao (id_ninja, id_missao, funcao) VALUES (?, ?, ?)";
        Connection conn = ConexaoBanco.conectar();

        if (conn != null) {
            try {
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, nm.getIdNinja());
                stmt.setInt(2, nm.getIdMissao());
                stmt.setString(3, nm.getFuncao());

                stmt.executeUpdate();
                return stmt.getUpdateCount() > 0;
            } catch (SQLException e) {
                // Trata o erro da restrição UNIQUE que você criou no banco!
                if (e.getSQLState() != null && e.getSQLState().equals("23505") || e.getMessage().contains("unique")) {
                    throw new InsertErrorException("Este ninja já está participando desta missão!");
                }
                throw new InsertErrorException("Erro ao vincular: " + e.getMessage());
            }
        } else {
            throw new ConnectionErrorException("Sem conexão com o banco!");
        }
    }

    // Retorna um vetor de Objetos perfeito para a sua JTable!
    public List<Object[]> listarVinculosParaTabela() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT nm.id, n.nome AS ninja, m.titulo AS missao, nm.funcao " +
                "FROM ninja_missao nm " +
                "JOIN ninja n ON nm.id_ninja = n.id_ninja " +
                "JOIN missao m ON nm.id_missao = m.id_missao " +
                "ORDER BY nm.id ASC";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("ninja"),
                        rs.getString("missao"),
                        rs.getString("funcao")
                });
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar vínculos: " + e.getMessage());
        }
        return lista;
    }
}