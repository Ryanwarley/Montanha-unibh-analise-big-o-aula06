package deque;

import java.util.*;

public class Ex15_JanelaDeslizante {

    public static void main(String[] args) {

        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        List<Integer> resultado = maxSlidingWindow(nums, k);

        System.out.println(resultado);
    }

    public static List<Integer> maxSlidingWindow(int[] nums, int k) {

        Deque<Integer> deque = new ArrayDeque<>();
        List<Integer> resultado = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {

            // Remove índices fora da janela
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove menores que o atual
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Começa a adicionar resultados
            if (i >= k - 1) {
                resultado.add(nums[deque.peekFirst()]);
            }
        }

        return resultado;
    }
}
// Complexidade: O(n)
// cada elemento entra e sai do deque no máximo uma vez