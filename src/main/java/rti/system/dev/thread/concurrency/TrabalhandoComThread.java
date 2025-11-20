package rti.system.dev.thread.concurrency;

/**
 * No Java, existem duas formas principais de criar e executar threads: **estendendo a classe `Thread`** ou **implementando a interface `Runnable`**. Ambas permitem a execução de código concorrente, mas possuem diferenças importantes em termos de design, flexibilidade e boas práticas.
 * ## 🧠 Diferença entre `extends Thread` e `implements Runnable`
 * ### 1. **Extends Thread**
 * Quando você estende a classe `Thread`, sua classe **é um tipo de Thread**. Isso significa que ela herda todos os comportamentos de uma thread e pode ser iniciada diretamente com o método `start()`.
 * #### Exemplo:
 */
public class TrabalhandoComThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread executada primeiro" + this.getName());
    }

    public static void main(String[] args) {
        System.out.println("main executado");
        TrabalhandoComThread t = new TrabalhandoComThread();
        t.start();
    }

    /**
     * ✅ **Vantagens:**
     * - Simples e direto.
     * - Útil para casos simples onde a classe só precisa executar uma tarefa em segundo plano.
     * <p>
     * ❌ **Desvantagens:**
     * - Java **não suporta herança múltipla**, então ao estender 'Thread', você perde a possibilidade de estender outra classe.
     * - Menos flexível. A lógica da thread está acoplada à classe.
     * <p>
     * ### 2. **Implements Runnable**
     * Ao implementar a ‘interface’, sua classe **não é uma thread**, mas **pode ser executada por uma thread**. (NÃO SEQUENCIAL) Isso permite que você separe a lógica da tarefa da mecânica de execução da thread. `Runnable`
     * #### Exemplo:
     */
    public static class MinhaTarefa implements Runnable {

        public void run() {
            System.out.println("Executando tarefa em uma thread!" +  Thread.currentThread().getName());
        }

        public static void main(String[] args) {
            System.out.println("main executado");
            Thread t = new Thread(new MinhaTarefa());
            t.start(); // Inicia a thread
        }
    }
}
