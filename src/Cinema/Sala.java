package Cinema;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int capacidade;
    private int numero;
    private List<Filmes> filmes;
    private List<Sessao> sessao;

    public Sala() {
        this.capacidade = 0;
        this.numero = 0;
        this.filmes = new ArrayList<>();
        this.sessao = new ArrayList<>();
    }

    public Sala(int capacidade, int numero, List<Filmes> filmes, List<Sessao> sessao) {
        this.capacidade = capacidade;
        this.numero = numero;
        this.filmes = filmes;
        this.sessao = sessao;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<Filmes> getFilmes() {
        return filmes;
    }

    public void setFilmes(List<Filmes> filmes) {
        this.filmes = filmes;
    }

    public List<Sessao> getSessao() {
        return sessao;
    }

    public void setSessao(List<Sessao> sessao) {
        this.sessao = sessao;
    }
}
