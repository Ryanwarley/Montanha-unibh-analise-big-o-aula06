package Vec;

import java.util.ArrayList;
import java.util.List;

    public class Ex1_Inversao {
        public static void main(String[] args) {

            List<Integer> vec = new ArrayList<>();
            vec.add(1);
            vec.add(2);
            vec.add(3);
            vec.add(4);
            vec.add(5);

            List<Integer> invertido = new ArrayList<>();

            while (!vec.isEmpty()) {
                invertido.add(vec.remove(vec.size() - 1));
            }

            System.out.println(invertido);
        }
    }
// Complexidade: O(n)

