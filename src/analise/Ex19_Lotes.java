package analise;

import java.util.ArrayDeque;
import java.util.Deque;

public class Ex19_Lotes {

    public static void main(String[] args) {

        Deque<Integer> fila = new ArrayDeque<>();

        for (int i = 1; i <= 10; i++) {
            fila.addLast(i);
        }

        processarEmLotes(fila, 3);
    }

    public static void processarEmLotes(Deque<Integer> fila, int tamanhoLote) {

        while (!fila.isEmpty()) {

            System.out.print("Lote: ");

            for (int i = 0; i < tamanhoLote && !fila.isEmpty(); i++) {
                System.out.print(fila.removeFirst() + " ");
            }

            System.out.println();
        }
    }
}
// Complexidade: O(n)
// cada elemento é processado uma vez