package escalonamentoFila;

public class Processo {
    private final int id;
    private final int tempoExecucao;

    public Processo(int id, int tempoExecucao) {
        this.id = id;
        this.tempoExecucao = tempoExecucao;
    }

    public int getId() {
        return id;
    }

    public int getTempoExecucao() {
        return tempoExecucao;
    }
}