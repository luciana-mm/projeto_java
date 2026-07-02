package model;

public class Vincular {
    private int idVincular;
    private int idNinja;
    private int idMissao;
    private String funcao;
    private String dataVinculacao;

    public Vincular() {}

    public Vincular( int idNinja, int idMissao, String funcao) {
        this.idNinja = idNinja;
        this.idMissao = idMissao;
        this.funcao = funcao;
    }

    public int getIdVincular() {
        return idVincular;
    }

    public void setIdVincular(int idVincular) {
        this.idVincular = idVincular;
    }

    public int getIdNinja() {
        return idNinja;
    }

    public void setIdNinja(int idNinja) {
        this.idNinja = idNinja;
    }

    public int getIdMissao() {
        return idMissao;
    }

    public void setIdMissao(int idMissao) {
        this.idMissao = idMissao;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public String getDataVinculacao() {
        return dataVinculacao;
    }

    public void setDataVinculacao(String dataVinculacao) {
        this.dataVinculacao = dataVinculacao;
    }
}
