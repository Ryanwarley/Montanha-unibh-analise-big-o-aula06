package deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Ex16_FilaTarefas {

    public static void main(String[] args) {

        Deque<String> tarefas = new ArrayDeque<>();

        // tarefas normais
        tarefas.addLast("Estudar");
        tarefas.addLast("Treinar");

        // tarefa urgente
        tarefas.addFirst("Corrigir bug urgente");

        tarefas.addLast("Ler emails");

        // processar tarefas
        while (!tarefas.isEmpty()) {
            String tarefa = tarefas.removeFirst();
            System.out.println("Executando: " + tarefa);
        }
    }
}
// addFirst: O(1)
// addLast: O(1)
// removeFirst: O(1)