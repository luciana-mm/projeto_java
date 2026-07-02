package model;

public class Totalizador {
    private String descricao;
    private int quantidade;

    public Totalizador(String descricao, int quantidade) {
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public String getDescricao() { return descricao; }
    public int getQuantidade() { return quantidade; }
}