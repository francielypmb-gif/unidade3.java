// Exercicio10OrdenacaoTopologica.java
import java.util.*;

class GrafoDirecionado {
    private int numVertices;
    private List<List<Integer>> adj;

    public GrafoDirecionado(int numVertices) {
        this.numVertices = numVertices;
        adj = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino) {
        adj.get(origem).add(destino);
    }

    public List<Integer> ordenacaoTopologica() {
        int[] grauEntrada = new int[numVertices];

        // Calcula grau de entrada de cada vértice
        for (int v = 0; v < numVertices; v++) {
            for (int vizinho : adj.get(v)) {
                grauEntrada[vizinho]++;
            }
        }

        Queue<Integer> fila = new LinkedList<>();
        // Adiciona todos os vértices com grau de entrada 0
        for (int v = 0; v < numVertices; v++) {
            if (grauEntrada[v] == 0) {
                fila.add(v);
            }
        }

        List<Integer> ordem = new ArrayList<>();
        while (!fila.isEmpty()) {
            int v = fila.poll();
            ordem.add(v);

            for (int vizinho : adj.get(v)) {
                grauEntrada[vizinho]--;
                if (grauEntrada[vizinho] == 0) {
                    fila.add(vizinho);
                }
            }
        }

        // Se não visitou todos, havia ciclo (não é DAG)
        if (ordem.size() != numVertices) {
            System.out.println("O grafo possui ciclo, não é possível ordenação topológica completa.");
        }
        return ordem;
    }
}

public class Exercicio10OrdenacaoTopologica {
    public static void main(String[] args) {
        // Exemplo: tarefas com dependências
        // 0 -> 1 (fazer 0 antes de 1), etc.
        GrafoDirecionado grafo = new GrafoDirecionado(6);

        grafo.adicionarAresta(5, 2);
        grafo.adicionarAresta(5, 0);
        grafo.adicionarAresta(4, 0);
        grafo.adicionarAresta(4, 1);
        grafo.adicionarAresta(2, 3);
        grafo.adicionarAresta(3, 1);

        List<Integer> ordem = grafo.ordenacaoTopologica();
        System.out.println("Ordenação topológica dos vértices: " + ordem);
    }
}