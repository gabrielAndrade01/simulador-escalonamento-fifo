# ⚙️ Simulador de Escalonamento de Processos

Um sistema desenvolvido em **Java** para simular o escalonamento e a execução de processos utilizando o padrão **Produtor-Consumidor** através de concorrência com Threads.

---

### 🚀 Sobre o Projeto

Este projeto demonstra conceitos avançados de programação concorrente em Java. A aplicação utiliza uma fila segura para threads (`BlockingQueue`) onde uma thread produtora gera dinamicamente novos processos com tempos de execução aleatórios, enquanto uma thread consumidora simula o comportamento de uma CPU processando cada item em tempo real.

---

### ✨ Funcionalidades Principais

* **Concorrência e Multithreading:** Execução simultânea e coordenada de múltiplas threads (`Thread` e `Runnable`).
* **Padrão Produtor-Consumidor:** Utilização de `LinkedBlockingQueue` para gerir de forma segura a partilha de dados entre o gerador e a CPU sem condições de corrida.
* **Geração Dinâmica:** Criação automatizada de processos com identificadores únicos e durações de execução aleatórias (`Random`).
* **Simulação de Carga:** Simulação do tempo de processamento através de `Thread.sleep()`.

---

### 🛠️ Estrutura do Código (`escalonamentoFila`)

O projeto está organizado no pacote `escalonamentoFila` com as seguintes classes:
* **`EscalonamentoFila.java`**: Classe principal (`main`) que inicializa a fila partilhada, instancia e inicia as threads, e aguarda a conclusão do ciclo.
* **`Processo.java`**: Classe de domínio que representa a unidade de trabalho, contendo o ID e o tempo de execução.
* **`ProcessoGerador.java`**: Atua como produtor, gerando os processos e inserindo-os na fila de forma temporizada.
* **`ProcessoCpu.java`**: Atua como consumidor, retirando os processos da fila e simulando a sua execução na CPU.

---

### ⚙️ Como Executar o Projeto Localmente

1. **Clonar o repositório:**
   ```bash
   git clone https://github.com/gabrielAndrade01/simulador-escalonamento-fifo.git
   
2. **Abrir na IDE:**
   Importe o projeto na sua IDE favorita compatível com Java (como *IntelliJ IDEA*, *Eclipse* ou *VS Code*).

3. **Executar a aplicação:**
   Localize a classe `EscalonamentoFila.java` e execute o método `main` para iniciar o programa no console.

---

### 👨‍💻 Autor

Desenvolvido por **Gabriel Andrade** — [LinkedIn](https://www.linkedin.com/in/gabrielandradeli/)   
