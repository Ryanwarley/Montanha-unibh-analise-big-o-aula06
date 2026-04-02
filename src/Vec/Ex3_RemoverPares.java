package Vec;

import java.util.ArrayList;
import java.util.List;

public class Ex3_RemoverPares {
    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);

        // Percorre de trás pra frente
        for (int i = numeros.size() - 1; i >= 0; i--) {
            if (numeros.get(i) % 2 == 0) {
                numeros.remove(i);
            }
        }

        System.out.println(numeros);
    }
}
// Complexidade: O(n²)
// Pois remove() em ArrayList desloca elementos