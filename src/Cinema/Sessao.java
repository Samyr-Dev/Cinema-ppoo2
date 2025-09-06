package Cinema;

import java.util.ArrayList;
import java.util.List;

public class Sessao {
    private double horario;
    private Enum status;
    private List<Sala> Sala;

    public Sessao() {
        this.horario = 0.0;
        this.status = status;
        this.Sala = new ArrayList<>();
    }

    public Sessao(double horario, Enum status, List<Sala> Sala) {
        this.horario = horario;
        this.status = status;
        this.Sala = Sala;
    }

    public double getHorario() {
        return horario;
    }

    public void setHorario(double horario) {
        this.horario = horario;
    }

    public Enum getStatus() {
        return status;
    }

    public void setStatus(Enum status) {
        this.status = status;
    }

    public List<Sala> getList() {
        return Sala;
    }

    public void setList(List<Sala> Sala) {
        this.Sala = Sala;
    }
}
