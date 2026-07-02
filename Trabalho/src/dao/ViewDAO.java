package dao;

import database.ConexaoBanco;

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.Vector;

public class ViewDAO {

    public DefaultTableModel consultarViewDinamicamente(String nomeDaView) throws SQLException {
        String sql = "SELECT * FROM " + nomeDaView;

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData metaData = rs.getMetaData();
            int numColunas = metaData.getColumnCount();

            Vector<String> colunas = new Vector<>();
            for (int i = 1; i <= numColunas; i++) {
                colunas.add(metaData.getColumnName(i).toUpperCase());
            }

            Vector<Vector<Object>> dados = new Vector<>();
            while (rs.next()) {
                Vector<Object> linha = new Vector<>();
                for (int i = 1; i <= numColunas; i++) {
                    linha.add(rs.getObject(i));
                }
                dados.add(linha);
            }

            return new DefaultTableModel(dados, colunas);
        }
    }
}