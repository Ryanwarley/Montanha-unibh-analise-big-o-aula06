package analise;

import java.util.*;

public class Ex17_ComparacaoFilas {

    public static void main(String[] args) {

        int n = 10000;

        testarArrayList(n);
        testarArrayDeque(n);
        testarFilaCircular(n);
    }

    // 1. ArrayList (ruim para fila)
    public static void testarArrayList(int n) {

        List<Integer> lista = new ArrayList<>();

        long inicio = System.nanoTime();

        for (int i = 0; i < n; i++) {
            lista.add(i);
        }

        while (!lista.isEmpty()) {
            lista.remove(0); // custo alto!
        }

        long fim = System.nanoTime();

        System.out.println("ArrayList: " + (fim - inicio));
    }

    // 2. ArrayDeque (ideal)
    public static void testarArrayDeque(int n) {

        Deque<Integer> deque = new ArrayDeque<>();

        long inicio = System.nanoTime();

        for (int i = 0; i < n; i++) {
            deque.addLast(i);
        }

        while (!deque.isEmpty()) {
            deque.removeFirst();
        }

        long fim = System.nanoTime();

        System.out.println("ArrayDeque: " + (fim - inicio));
    }

    // 3. Fila circular simples
    public static void testarFilaCircular(int n) {

        int[] fila = new int[n];
        int inicioFila = 0;
        int fimFila = 0;
        int tamanho = 0;

        long inicio = System.nanoTime();

        // enqueue
        for (int i = 0; i < n; i++) {
            fila[fimFila] = i;
            fimFila = (fimFila + 1) % n;
            tamanho++;
        }

        // dequeue
        while (tamanho > 0) {
            inicioFila = (inicioFila + 1) % n;
            tamanho--;
        }

        long fim = System.nanoTime();

        System.out.println("Fila Circular: " + (fim - inicio));
    }
}
// ArrayList: O(n²) (remove(0))
// ArrayDeque: O(n)
// Fila Circular: O(n)