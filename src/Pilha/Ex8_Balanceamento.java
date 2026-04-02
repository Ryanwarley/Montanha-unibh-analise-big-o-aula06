package Pilha;

import java.util.Stack;

public class Ex8_Balanceamento {

    public static void main(String[] args) {

        String expressao = "{[()]}";

        if (estaBalanceado(expressao)) {
            System.out.println("Expressão válida");
        } else {
            System.out.println("Expressão inválida");
        }
    }

    public static boolean estaBalanceado(String exp) {

        Stack<Character> pilha = new Stack<>();

        for (char c : exp.toCharArray()) {

            if (c == '(' || c == '{' || c == '[') {
                pilha.push(c);
            }

            else if (c == ')' || c == '}' || c == ']') {

                if (pilha.isEmpty()) return false;

                char topo = pilha.pop();

                if (!combina(topo, c)) {
                    return false;
                }
            }
        }

        return pilha.isEmpty();
    }

    public static boolean combina(char aberto, char fechado) {
        return (aberto == '(' && fechado == ')') ||
                (aberto == '{' && fechado == '}') ||
                (aberto == '[' && fechado == ']');
    }
}
// Complexidade: O(n)
// percorre a string uma vez