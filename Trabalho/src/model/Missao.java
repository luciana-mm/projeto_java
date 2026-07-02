package model;

public class Missao {
    private int idMissao;
    private String tituloMissao;
    private String descricao;
    private String rankMissao;
    private String vilaOrigem;
    private String status;

    public Missao() {}

    public Missao(String tituloMissao, String descricao, String rankMissao, String vilaOrigem, String status) {
        this.tituloMissao = tituloMissao;
        this.descricao = descricao;
        this.rankMissao = rankMissao;
        this.vilaOrigem = vilaOrigem;
        this.status = status;
    }

    public int getIdMissao() {
        return idMissao;
    }

    public void setIdMissao(int idMissao) {
        this.idMissao = idMissao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVilaOrigem() {
        return vilaOrigem;
    }

    public void setVilaOrigem(String vilaOrigem) {
        this.vilaOrigem = vilaOrigem;
    }

    public String getRankMissao() {
        return rankMissao;
    }

    public void setRankMissao(String rankMissao) {
        this.rankMissao = rankMissao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTituloMissao() {
        return tituloMissao;
    }

    public void setTituloMissao(String tituloMissao) {
        this.tituloMissao = tituloMissao;
    }

    @Override
    public String toString() {
        return this.tituloMissao + " (" + this.rankMissao + ")";
    }
}
