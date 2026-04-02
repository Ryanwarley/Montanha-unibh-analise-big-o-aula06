package Vec;

import java.util.HashMap;
import java.util.Map;

public class Ex2_Contador {
    public static void main(String[] args) {

        String frase = "banana";

        Map<Character, Integer> contador = new HashMap<>();

        for (char c : frase.toCharArray()) {

            if (contador.containsKey(c)) {
                contador.put(c, contador.get(c) + 1);
            } else {
                contador.put(c, 1);

            }
        }

        System.out.println(contador);
    }
}
// Complexidade: O(n)
// Percorre a string apenas uma vez