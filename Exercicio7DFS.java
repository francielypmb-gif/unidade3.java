
import java.util.*;

public class Exercicio7DFS {

    public static void dfs(GrafoNaoPonderado grafo, int origem) {
        boolean[] visitado = new boolean[grafo.getNumVertices()];
        System.out.println("DFS a partir do vértice " + origem + ":");
        dfsRec(grafo, origem, visitado);
    }

    private static void dfsRec(GrafoNaoPonderado grafo, int v, boolean[] visitado) {
        visitado[v] = true;
        System.out.print(v + " ");

        for (int vizinho : grafo.getAdj().get(v)) {
            if (!visitado[vizinho]) {
                dfsRec(grafo, vizinho, visitado);
            }
        }
    }

    public static void main(String[] args) {
        GrafoNaoPonderado grafo = new GrafoNaoPonderado(6);

        grafo.adicionarAresta(0, 1, true);
        grafo.adicionarAresta(0, 2, true);
        grafo.adicionarAresta(1, 3, true);
        grafo.adicionarAresta(2, 4, true);
        grafo.adicionarAresta(4, 5, true);

        dfs(grafo, 0);
    }
}