package escalonamentoFila;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class EscalonamentoFila {
    public static void main(String[] args) throws InterruptedException {
        int totalProcessos = 10;
        BlockingQueue<Processo> fila = new LinkedBlockingQueue<>();

        Thread geradorThread = new Thread(new ProcessoGerador(fila, totalProcessos));
        Thread cpuThread = new Thread(new ProcessoCpu(fila, totalProcessos));

        geradorThread.start();
        cpuThread.start();

        geradorThread.join();
        cpuThread.join();

        System.out.println("Todos os processos foram concluídos!");
    }
}