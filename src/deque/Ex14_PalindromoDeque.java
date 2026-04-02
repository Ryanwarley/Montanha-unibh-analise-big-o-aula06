package deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Ex14_PalindromoDeque {

    public static void main(String[] args) {

        String texto = "A man a plan a canal Panama";

        if (ehPalindromo(texto)) {
            System.out.println("É palíndromo");
        } else {
            System.out.println("Não é palíndromo");
        }
    }

    public static boolean ehPalindromo(String texto) {

        Deque<Character> deque = new ArrayDeque<>();

        // limpar texto
        texto = texto.toLowerCase().replaceAll("\\s+", "");

        for (char c : texto.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {

            char inicio = deque.removeFirst();
            char fim = deque.removeLast();

            if (inicio != fim) {
                return false;
            }
        }

        return true;
    }
}
// Complexidade: O(n)
// percorre o texto uma vez