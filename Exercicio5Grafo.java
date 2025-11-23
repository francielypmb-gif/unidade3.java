// Exercicio5Grafo.java
import java.util.*;

class GrafoNaoPonderado {
    private int numVertices;
    private List<List<Integer>> adj;

    public GrafoNaoPonderado(int numVertices) {
        this.numVertices = numVertices;
        adj = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Se for bidirecional (não direcionado), adiciona nos dois sentidos
    public void adicionarAresta(int origem, int destino, boolean bidirecional) {
        adj.get(origem).add(destino);
        if (bidirecional) {
            adj.get(destino).add(origem);
        }
    }

    public void imprimirGrafo() {
        for (int i = 0; i < numVertices; i++) {
            System.out.print("Vértice " + i + " -> ");
            System.out.println(adj.get(i));
        }
    }

    public List<List<Integer>> getAdj() {
        return adj;
    }

    public int getNumVertices() {
        return numVertices;
    }
}

public class Exercicio5Grafo {
    public static void main(String[] args) {
        GrafoNaoPonderado grafo = new GrafoNaoPonderado(5);

        // Ex: 0 = casa, 1 = mercado, 2 = posto, etc.
        grafo.adicionarAresta(0, 1, true);
        grafo.adicionarAresta(0, 2, true);
        grafo.adicionarAresta(1, 3, true);
        grafo.adicionarAresta(2, 4, true);

        grafo.imprimirGrafo();
    }
}