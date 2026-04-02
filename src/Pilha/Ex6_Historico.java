package Pilha;

import java.util.Stack;

public class Ex6_Historico {

    public static void main(String[] args) {

        Stack<String> back = new Stack<>();
        Stack<String> forward = new Stack<>();

        String paginaAtual = "google.com";

        // Acessando novas páginas
        paginaAtual = acessarPagina(back, forward, paginaAtual, "youtube.com");
        paginaAtual = acessarPagina(back, forward, paginaAtual, "github.com");

        // Voltar
        paginaAtual = voltar(back, forward, paginaAtual);

        // Avançar
        paginaAtual = avancar(back, forward, paginaAtual);
    }

    public static String acessarPagina(Stack<String> back, Stack<String> forward, String atual, String nova) {
        back.push(atual);
        forward.clear();
        System.out.println("Acessou: " + nova);
        return nova;
    }

    public static String voltar(Stack<String> back, Stack<String> forward, String atual) {
        if (!back.isEmpty()) {
            forward.push(atual);
            atual = back.pop();
            System.out.println("Voltou para: " + atual);
        }
        return atual;
    }

    public static String avancar(Stack<String> back, Stack<String> forward, String atual) {
        if (!forward.isEmpty()) {
            back.push(atual);
            atual = forward.pop();
            System.out.println("Avançou para: " + atual);
        }
        return atual;
    }
}
// Todas operações: O(1)
// push/pop são constantes