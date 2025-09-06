package Cinema;

import java.util.ArrayList;
import java.util.List;

public class Filmes {
    private String titulo;
    private double duracao;
    private List<Sessao> Sessao;

    public Filmes() {
        this.titulo = "";
        this.duracao = 0.0;
        Sessao = new ArrayList<>();
    }

    public Filmes(String titulo, double duracao, List<Sessao> Sessao) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.Sessao = Sessao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public List<Sessao> getList() {
        return Sessao;
    }

    public void setList(List<Sessao> sessao) {
        this.Sessao = sessao;
    }
}
