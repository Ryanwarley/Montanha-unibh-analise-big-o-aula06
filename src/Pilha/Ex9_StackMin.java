package Pilha;

import java.util.Stack;

public class Ex9_StackMin {

    private Stack<Integer> pilha = new Stack<>();
    private Stack<Integer> minPilha = new Stack<>();

    public void push(int valor) {
        pilha.push(valor);

        if (minPilha.isEmpty() || valor <= minPilha.peek()) {
            minPilha.push(valor);
        }
    }

    public int pop() {
        int removido = pilha.pop();

        if (removido == minPilha.peek()) {
            minPilha.pop();
        }

        return removido;
    }

    public int min() {
        return minPilha.peek();
    }

    public static void main(String[] args) {

        Ex9_StackMin stack = new Ex9_StackMin();

        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);

        System.out.println("Min: " + stack.min()); // 2

        stack.pop();

        System.out.println("Min: " + stack.min()); // 3
    }
}
// push: O(1)
// pop: O(1)
// min: O(1)