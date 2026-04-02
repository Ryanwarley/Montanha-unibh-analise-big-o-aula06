package Vec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ex4_MesclaOrdenada {
    public static void main(String[] args) {

        List<Integer> v1 = new ArrayList<>();
        v1.add(1);
        v1.add(3);
        v1.add(5);

        List<Integer> v2 = new ArrayList<>();
        v2.add(2);
        v2.add(4);
        v2.add(6);

        List<Integer> resultado = new ArrayList<>();

        resultado.addAll(v1);
        resultado.addAll(v2);

        Collections.sort(resultado);

        System.out.println(resultado);
    }
}
// Complexidade: O(n log n)
// por causa do sort()