// Exercicio9CaminhoMaisCurtoPonderado.java
import java.util.*;

class ArestaPonderada {
    int destino;
    int peso;

    public ArestaPonderada(int destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

class GrafoPonderado {
    private int numVertices;
    private List<List<ArestaPonderada>> adj;

    public GrafoPonderado(int numVertices) {
        this.numVertices = numVertices;
        adj = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino, int peso, boolean bidirecional) {
        adj.get(origem).add(new ArestaPonderada(destino, peso));
        if (bidirecional) {
            adj.get(destino).add(new ArestaPonderada(origem, peso));
        }
    }

    public int getNumVertices() {
        return numVertices;
    }

    public List<List<ArestaPonderada>> getAdj() {
        return adj;
    }
}

public class Exercicio9CaminhoMaisCurtoPonderado {

    // Dijkstra para encontrar menor distância e caminho
    public static List<Integer> dijkstra(GrafoPonderado grafo, int origem, int destino) {
        int n = grafo.getNumVertices();
        int[] dist = new int[n];
        int[] anterior = new int[n];
        boolean[] visitado = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(anterior, -1);

        dist[origem] = 0;

        PriorityQueue<Integer> fila = new PriorityQueue<>(Comparator.comparingInt(v -> dist[v]));
        fila.add(origem);

        while (!fila.isEmpty()) {
            int atual = fila.poll();
            if (visitado[atual]) continue;
            visitado[atual] = true;

            if (atual == destino) break;

            for (ArestaPonderada aresta : grafo.getAdj().get(atual)) {
                int vizinho = aresta.destino;
                int peso = aresta.peso;

                if (dist[atual] + peso < dist[vizinho]) {
                    dist[vizinho] = dist[atual] + peso;
                    anterior[vizinho] = atual;
                    fila.add(vizinho);
                }
            }
        }

        // Reconstruir caminho
        List<Integer> caminho = new ArrayList<>();
        if (dist[destino] == Integer.MAX_VALUE) return caminho; // sem caminho

        for (int v = destino; v != -1; v = anterior[v]) {
            caminho.add(v);
        }
        Collections.reverse(caminho);
        System.out.println("Distância total: " + dist[destino]);
        return caminho;
    }

    public static void main(String[] args) {
        GrafoPonderado grafo = new GrafoPonderado(5);

        // Exemplo: pesos = distâncias entre pontos
        grafo.adicionarAresta(0, 1, 2, true);
        grafo.adicionarAresta(0, 2, 5, true);
        grafo.adicionarAresta(1, 2, 1, true);
        grafo.adicionarAresta(1, 3, 4, true);
        grafo.adicionarAresta(2, 3, 2, true);
        grafo.adicionarAresta(3, 4, 1, true);

        List<Integer> caminho = dijkstra(grafo, 0, 4);

        if (caminho.isEmpty()) {
            System.out.println("Não existe caminho.");
        } else {
            System.out.println("Caminho mais curto: " + caminho);
        }
    }
}