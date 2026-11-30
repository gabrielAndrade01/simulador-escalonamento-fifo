package escalonamentoFila;

import java.util.concurrent.BlockingQueue;

public class ProcessoCpu implements Runnable {
    private final BlockingQueue<Processo> fila;
    private final int totalProcessos;

    public ProcessoCpu(BlockingQueue<Processo> fila, int totalProcessos) {
        this.fila = fila;
        this.totalProcessos = totalProcessos;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalProcessos; i++) {
                Processo processo = fila.take();
                System.out.println("[CPU] Executando processo " + processo.getId() + " (tempo: " + processo.getTempoExecucao() + " ms)");
                
                Thread.sleep(processo.getTempoExecucao());
                
                System.out.println("[CPU] Processo " + processo.getId() + " concluído");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[CPU] A CPU foi interrompida.");
        }
    }
}