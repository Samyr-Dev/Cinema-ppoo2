package Cinema;

import java.util.List;

public class Ingresso {

    private Enum TipoIngresso;
    private float valorIngresso;
    private int quantidade;
    private List<Filmes> filmes;

    public Ingresso() {
        this.TipoIngresso = TipoIngresso;
        this.valorIngresso = valorIngresso;
        this.quantidade = quantidade;
        this.filmes = filmes;
    }

    public Ingresso(Enum tipoIngresso, float valorIngresso, int quantidade, List<Filmes> filmes) {
        TipoIngresso = tipoIngresso;
        this.valorIngresso = valorIngresso;
        this.quantidade = quantidade;
        this.filmes = filmes;
    }

    public Enum getTipoIngresso() {
        return TipoIngresso;
    }

    public void setTipoIngresso(Enum tipoIngresso) {
        TipoIngresso = tipoIngresso;
    }

    public float getValorIngresso() {
        return valorIngresso;
    }

    public void setValorIngresso(float valorIngresso) {
        this.valorIngresso = valorIngresso;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public List<Filmes> getFilmes() {
        return filmes;
    }

    public void setFilmes(List<Filmes> filmes) {
        this.filmes = filmes;
    }
}
