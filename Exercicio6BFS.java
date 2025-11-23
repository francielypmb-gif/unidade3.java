// Exercicio6BFS.java
import java.util.*;

public class Exercicio6BFS {

    // Encontra o menor caminho (em número de arestas) entre origem e destino
    public static List<Integer> bfsMenorCaminho(GrafoNaoPonderado grafo, int origem, int destino) {
        int n = grafo.getNumVertices();
        boolean[] visitado = new boolean[n];
        int[] anterior = new int[n]; // para reconstruir caminho
        Arrays.fill(anterior, -1);

        Queue<Integer> fila = new LinkedList<>();
        fila.add(origem);
        visitado[origem] = true;

        while (!fila.isEmpty()) {
            int atual = fila.poll();

            if (atual == destino) break;

            for (int vizinho : grafo.getAdj().get(atual)) {
                if (!visitado[vizinho]) {
                    visitado[vizinho] = true;
                    anterior[vizinho] = atual;
                    fila.add(vizinho);
                }
            }
        }

        // Reconstruir caminho se destino foi alcançado
        List<Integer> caminho = new ArrayList<>();
        if (!visitado[destino]) {
            return caminho; // vazio, não há caminho
        }

        for (int v = destino; v != -1; v = anterior[v]) {
            caminho.add(v);
        }
        Collections.reverse(caminho);
        return caminho;
    }

    public static void main(String[] args) {
        GrafoNaoPonderado grafo = new GrafoNaoPonderado(6);

        grafo.adicionarAresta(0, 1, true);
        grafo.adicionarAresta(0, 2, true);
        grafo.adicionarAresta(1, 3, true);
        grafo.adicionarAresta(2, 3, true);
        grafo.adicionarAresta(3, 4, true);
        grafo.adicionarAresta(4, 5, true);

        List<Integer> caminho = bfsMenorCaminho(grafo, 0, 5);

        if (caminho.isEmpty()) {
            System.out.println("Não há caminho entre os vértices.");
        } else {
            System.out.println("Menor caminho (BFS): " + caminho);
        }
    }
}