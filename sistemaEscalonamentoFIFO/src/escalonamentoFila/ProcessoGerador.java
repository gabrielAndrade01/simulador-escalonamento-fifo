package escalonamentoFila;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class ProcessoGerador implements Runnable {
    private final BlockingQueue<Processo> fila;
    private final int totalProcessos;
    private final Random aleatorio = new Random();

    public ProcessoGerador(BlockingQueue<Processo> fila, int totalProcessos) {
        this.fila = fila;
        this.totalProcessos = totalProcessos;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalProcessos; i++) {
                int tempoExecucao = 100 + aleatorio.nextInt(2000);
                Processo processo = new Processo(i, tempoExecucao);
                
                fila.put(processo);
                System.out.println("[GERADOR] Processo " + processo.getId() + " adicionado (tempo: " + tempoExecucao + " ms)");
                
                Thread.sleep(100 + aleatorio.nextInt(200));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[GERADOR] O gerador foi interrompido.");
        }
    }
}