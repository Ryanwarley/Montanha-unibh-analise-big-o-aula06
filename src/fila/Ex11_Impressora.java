package fila;

import java.util.LinkedList;
import java.util.Queue;

public class Ex11_Impressora {

    public static void main(String[] args) {

        Queue<Trabalho> fila = new LinkedList<>();

        fila.add(new Trabalho("Relatorio.pdf", 10));
        fila.add(new Trabalho("TCC.docx", 50));
        fila.add(new Trabalho("Foto.png", 2));

        while (!fila.isEmpty()) {
            Trabalho t = fila.poll();

            System.out.println("Imprimindo: " + t.nome +
                    " (" + t.paginas + " páginas)");
        }
    }
}
// add: O(1)
// poll: O(1)
// Total: O(n)