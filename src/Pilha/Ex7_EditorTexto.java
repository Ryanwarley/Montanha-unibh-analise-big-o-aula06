package Pilha;

import java.util.Stack;

public class Ex7_EditorTexto {

    public static void main(String[] args) {

        Stack<String> undo = new Stack<>();
        Stack<String> redo = new Stack<>();

        String textoAtual = "";

        // Digitando
        textoAtual = digitar(undo, redo, textoAtual, "Olá");
        textoAtual = digitar(undo, redo, textoAtual, " Mundo");
        textoAtual = digitar(undo, redo, textoAtual, "!");

        System.out.println("Texto atual: " + textoAtual);

        // Desfazer
        textoAtual = desfazer(undo, redo, textoAtual);
        System.out.println("Após desfazer: " + textoAtual);

        // Refazer
        textoAtual = refazer(undo, redo, textoAtual);
        System.out.println("Após refazer: " + textoAtual);
    }

    public static String digitar(Stack<String> undo, Stack<String> redo, String atual, String novoTexto) {
        undo.push(atual);
        redo.clear();
        return atual + novoTexto;
    }

    public static String desfazer(Stack<String> undo, Stack<String> redo, String atual) {
        if (!undo.isEmpty()) {
            redo.push(atual);
            atual = undo.pop();
        }
        return atual;
    }

    public static String refazer(Stack<String> undo, Stack<String> redo, String atual) {
        if (!redo.isEmpty()) {
            undo.push(atual);
            atual = redo.pop();
        }
        return atual;
    }
}
// Todas operações: O(1)
// push/pop são constantes