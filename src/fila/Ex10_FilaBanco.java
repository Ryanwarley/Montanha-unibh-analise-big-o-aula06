package fila;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Ex10_FilaBanco {

    public static void main(String[] args) {

        Queue<Integer> fila = new LinkedList<>();
        Random random = new Random();

        int totalClientes = 10;
        int tempoAtual = 0;
        int tempoTotalEspera = 0;

        // Gerar clientes com tempos aleatórios
        for (int i = 0; i < totalClientes; i++) {
            int tempoAtendimento = random.nextInt(5) + 1; // 1 a 5 min
            fila.add(tempoAtendimento);
        }

        System.out.println("Fila inicial: " + fila);

        // Processar fila
        while (!fila.isEmpty()) {
            int atendimento = fila.poll();

            tempoTotalEspera += tempoAtual;
            tempoAtual += atendimento;

            System.out.println("Atendendo cliente (tempo: " + atendimento + " min)");
        }

        double mediaEspera = (double) tempoTotalEspera / totalClientes;

        System.out.println("Tempo médio de espera: " + mediaEspera);
    }
}
// Inserção (add): O(1)
// Remoção (poll): O(1)
// Total: O(n)