package dao;

import database.ConexaoBanco;
import exceptions.ConnectionErrorException;
import exceptions.InsertErrorException;
import model.Missao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MissaoDAO {
    public boolean cadastrarMissao(Missao missao) throws InsertErrorException, ConnectionErrorException{
        String sql = "INSERT INTO missao (titulo, descricao, rank_missao, vila_origem, status) VALUES (?, ?, ?, ?, ?)";

        Connection conn = ConexaoBanco.conectar();
        boolean isInsert = false;

        if ( conn != null ){
            try{
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, missao.getTituloMissao());
                stmt.setString(2, missao.getDescricao());
                stmt.setString(3, missao.getRankMissao());
                stmt.setString(4, missao.getVilaOrigem());
                stmt.setString(5, missao.getStatus());

                stmt.executeUpdate();
                isInsert = stmt.getUpdateCount() > 0;
            }catch (SQLException e){
                if (e.getMessage().contains("missao_rank_missao_check")){
                    throw new InsertErrorException("Erro: O rank da missão deve ser apenas D,C,B,A ou S");
                }
                throw new InsertErrorException("Erro ao salvar missão no DAO:" +e.getMessage());
            }
        }else {
            throw  new ConnectionErrorException("Problemas de conexão com o banco de dados");
        }
        return  isInsert;
    }

    public List<Missao> ListarMissoes(){
        List<Missao> lista = new ArrayList<>();
        String sql = "SELECT * FROM missao ORDER BY id_missao ASC";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    Missao missao = new Missao();
                    missao.setIdMissao(rs.getInt("id_missao"));
                    missao.setTituloMissao(rs.getString("titulo"));
                    missao.setDescricao(rs.getString("descricao"));
                    missao.setRankMissao(rs.getString("rank_missao"));
                    missao.setVilaOrigem(rs.getString("vila_origem"));
                    missao.setStatus(rs.getString("status"));

                    lista.add(missao);
                }
        } catch (SQLException e) {
            System.out.println("Erro ao listar missões" + e.getMessage());
        }
        return lista;
    }
}
