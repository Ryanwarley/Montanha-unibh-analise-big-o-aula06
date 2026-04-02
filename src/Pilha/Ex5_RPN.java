package Pilha;

import java.util.Stack;

public class Ex5_RPN {
    public static void main(String[] args) {

        String expressao = "3 4 + 2 *";

        Stack<Double> pilha = new Stack<>();

        String[] tokens = expressao.split(" ");

        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {

                double b = pilha.pop();
                double a = pilha.pop();

                double resultado = 0;

                switch (token) {
                    case "+":
                        resultado = a + b;
                        break;
                    case "-":
                        resultado = a - b;
                        break;
                    case "*":
                        resultado = a * b;
                        break;
                    case "/":
                        resultado = a / b;
                        break;
                }

                pilha.push(resultado);

            } else {
                pilha.push(Double.parseDouble(token));
            }
        }

        System.out.println("Resultado: " + pilha.pop());
    }
}
// Complexidade: O(n)
// Percorre todos os elementos da expressão uma única vez