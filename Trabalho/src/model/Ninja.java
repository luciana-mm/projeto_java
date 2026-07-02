package model;
public class Ninja {
    private int idNinja;
    private String nome;
    private String cla;
    private String vila;
    private String naturezaChakra;
    private String status;
    private String rankNinja;

    public Ninja() {}

    public Ninja(String nome, String cla, String rankNinja, String vila, String naturezaChakra, String status ) {
        this.nome = nome;
        this.rankNinja = rankNinja;
        this.vila = vila;
        this.naturezaChakra = naturezaChakra;
        this.status = status;
        this.cla = cla;
    }
    public int getIdNinja() { return idNinja; }
    public void setIdNinja(int idNinja) { this.idNinja = idNinja; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCla() { return cla; }
    public void setCla(String cla) { this.cla = cla; }

    public String getRankNinja() { return rankNinja; }
    public void setRankNinja(String rankNinja) { this.rankNinja = rankNinja; }

    public String getVila() {return vila;}
    public void setVila(String vila){this.vila = vila;}

    public String getNaturezaChakra(){return naturezaChakra;}
    public void setNaturezaChakra(String  naturezaChakra){this.naturezaChakra = naturezaChakra;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status = status;}

    @Override
    public String toString() {
        return this.nome + " (" + this.rankNinja + ")";
    }

}
