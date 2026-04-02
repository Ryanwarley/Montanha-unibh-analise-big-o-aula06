package fila;

import java.util.LinkedList;
import java.util.Queue;

public class Ex12_BufferCircular {

    public static void main(String[] args) {

        int capacidade = 3;

        Queue<String> fila = new LinkedList<>();

        adicionarMensagem(fila, capacidade, "Msg1");
        adicionarMensagem(fila, capacidade, "Msg2");
        adicionarMensagem(fila, capacidade, "Msg3");

        System.out.println("Fila cheia: " + fila);

        // Aqui começa a sobrescrever
        adicionarMensagem(fila, capacidade, "Msg4");
        adicionarMensagem(fila, capacidade, "Msg5");

        System.out.println("Após overwrite: " + fila);
    }

    public static void adicionarMensagem(Queue<String> fila, int capacidade, String msg) {

        if (fila.size() == capacidade) {
            fila.poll(); // remove o mais antigo
        }

        fila.add(msg);
    }
}
// add: O(1)
// poll: O(1)
// Total: O(n)