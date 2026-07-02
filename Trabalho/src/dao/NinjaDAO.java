package dao;

import database.ConexaoBanco;
import exceptions.ConnectionErrorException;
import exceptions.InsertErrorException;
import model.Ninja;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NinjaDAO {

    public boolean cadastrarNinja(Ninja ninja) throws InsertErrorException, ConnectionErrorException {
        String sql = "INSERT INTO ninja (nome, cla, rank_ninja, vila, natureza_chakra, status) VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = ConexaoBanco.conectar();
        boolean isInsert = false;

        if (conn != null) {
            try {
                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, ninja.getNome());
                stmt.setString(2, ninja.getCla());
                stmt.setString(3, ninja.getRankNinja());
                stmt.setString(4, ninja.getVila());
                stmt.setString(5, ninja.getNaturezaChakra());
                stmt.setString(6, ninja.getStatus());

                stmt.executeUpdate();
                isInsert = stmt.getUpdateCount() > 0;

            } catch (SQLException e) {
                // VERIFICAÇÃO DE NOME DUPLICADO AQUI!
                if (e.getSQLState() != null && e.getSQLState().equals("23505") || e.getMessage().toLowerCase().contains("unique")) {
                    throw new InsertErrorException("Ops! Já existe um ninja cadastrado com o nome: " + ninja.getNome());
                }
                throw new InsertErrorException("Erro ao salvar ninja no DAO: " + e.getMessage());
            }
        } else {
            throw new ConnectionErrorException("Problemas de Conexão com o banco de dados!");
        }
        return isInsert;
    }

    public List<Ninja> listarNinjas() throws SQLException {
        List<Ninja> lista = new ArrayList<>();
        String sql = "SELECT * FROM ninja ORDER BY id_ninja ASC";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ninja ninja = new Ninja();
                ninja.setIdNinja(rs.getInt("id_ninja"));
                ninja.setNome(rs.getString("nome"));
                ninja.setCla(rs.getString("cla"));
                ninja.setVila(rs.getString("vila"));
                ninja.setRankNinja(rs.getString("rank_ninja"));
                ninja.setNaturezaChakra(rs.getString("natureza_chakra"));

                lista.add(ninja);
            }

        }catch (SQLException e){
            System.out.println("Erro ao listar ninjas!"+e.getMessage());
        }
        return lista;
    }
}