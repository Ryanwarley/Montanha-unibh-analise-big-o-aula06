package fila;

import java.util.ArrayList;
import java.util.List;

public class Ex13_FilaPrioridade {

    public static void main(String[] args) {

        List<Tarefa> fila = new ArrayList<>();

        fila.add(new Tarefa("Normal 1", 1));
        fila.add(new Tarefa("Urgente", 3));
        fila.add(new Tarefa("Normal 2", 1));
        fila.add(new Tarefa("Importante", 2));

        while (!fila.isEmpty()) {
            Tarefa t = removerMaiorPrioridade(fila);

            System.out.println("Processando: " + t.nome +
                    " (prioridade " + t.prioridade + ")");
        }
    }

    public static Tarefa removerMaiorPrioridade(List<Tarefa> fila) {

        int indexMaior = 0;

        for (int i = 1; i < fila.size(); i++) {
            if (fila.get(i).prioridade > fila.get(indexMaior).prioridade) {
                indexMaior = i;
            }
        }

        return fila.remove(indexMaior);
    }
}
// Inserção: O(1)
// Remoção: O(n) (busca linear)
// Total: O(n²) no pior caso