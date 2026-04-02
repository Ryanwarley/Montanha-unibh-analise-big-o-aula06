package analise;

import java.util.LinkedList;
import java.util.Queue;

public class Ex20_RoundRobin {

    public static void main(String[] args) {

        Queue<Processo> fila = new LinkedList<>();

        fila.add(new Processo("P1", 10));
        fila.add(new Processo("P2", 5));
        fila.add(new Processo("P3", 8));

        int quantum = 3;
        int tempoTotal = 0;

        while (!fila.isEmpty()) {

            Processo p = fila.poll();

            System.out.println("Executando: " + p.nome);

            if (p.tempoRestante > quantum) {
                tempoTotal += quantum;
                p.tempoRestante -= quantum;

                fila.add(p); // volta pra fila
            } else {
                tempoTotal += p.tempoRestante;
                System.out.println(p.nome + " finalizado em " + tempoTotal + " ms");
            }
        }
    }
}
// Complexidade: O(n)
// depende da quantidade de ciclos, mas cada operação é O(1)