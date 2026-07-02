package dao;

import database.ConexaoBanco;
import model.Totalizador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TotalizadorDAO {

    public void gerarSalvarTotalizadores() throws SQLException {
        String sqlDelete = "DELETE FROM tb_totalizador_ninja"; // Limpa os antigos
        String sqlInsert = "INSERT INTO tb_totalizador_ninja (descricao, quantidade) VALUES (?, ?)";

        try (Connection conn = ConexaoBanco.conectar()) {
            if (conn == null) throw new SQLException("Sem conexão com o banco");

            conn.createStatement().executeUpdate(sqlDelete);
            PreparedStatement stmtIns = conn.prepareStatement(sqlInsert);

            String[] queriesAgrupadas = {
                    "SELECT 'Ninjas - Vila: ' || vila, COUNT(*) FROM ninja GROUP BY vila",
                    "SELECT 'Ninjas - Rank: ' || rank_ninja, COUNT(*) FROM ninja GROUP BY rank_ninja",
                    "SELECT 'Ninjas - Chakra: ' || natureza_chakra, COUNT(*) FROM ninja GROUP BY natureza_chakra",
                    "SELECT 'Missões - Rank: ' || rank_missao, COUNT(*) FROM missao GROUP BY rank_missao",
                    "SELECT 'Missões - Status: ' || status, COUNT(*) FROM missao GROUP BY status"
            };

            for (String query : queriesAgrupadas) {
                ResultSet rs = conn.createStatement().executeQuery(query);
                while (rs.next()) {
                    stmtIns.setString(1, rs.getString(1));
                    stmtIns.setInt(2, rs.getInt(2));
                    stmtIns.executeUpdate();
                }
            }

            ResultSet rsVinc = conn.createStatement().executeQuery("SELECT COUNT(DISTINCT id_ninja) FROM ninja_missao");
            if (rsVinc.next()) {
                stmtIns.setString(1, "Total de Ninjas VINCULADOS a missões");
                stmtIns.setInt(2, rsVinc.getInt(1));
                stmtIns.executeUpdate();
            }

            ResultSet rsSemNinja = conn.createStatement().executeQuery("SELECT COUNT(*) FROM missao WHERE id_missao NOT IN (SELECT id_missao FROM ninja_missao)");
            if (rsSemNinja.next()) {
                stmtIns.setString(1, "Total de Missões SEM NINJAS vinculados");
                stmtIns.setInt(2, rsSemNinja.getInt(1));
                stmtIns.executeUpdate();
            }
        }
    }

    public List<Totalizador> listarTotalizadores() {
        List<Totalizador> lista = new ArrayList<>();
        String sql = "SELECT descricao, quantidade FROM tb_totalizador_ninja ORDER BY descricao";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Totalizador(rs.getString("descricao"), rs.getInt("quantidade")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar totalizadores: " + e.getMessage());
        }
        return lista;
    }
}