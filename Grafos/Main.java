package Grafos;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== TESTE DO MULTIGRAFO ===");

        Grafos grafo = new Grafos(true);

        Vertice v1 = new Vertice("v1", "Natal");
        Vertice v2 = new Vertice("v2", "Mossoró");
        Vertice v3 = new Vertice("v3", "Caicó");
        Vertice v4 = new Vertice("v4", "Pau dos Ferros");
        Vertice v5 = new Vertice("v5", "Parnamirim");

        grafo.adicionarVertice(v1);
        grafo.adicionarVertice(v2);
        grafo.adicionarVertice(v3);
        grafo.adicionarVertice(v4);
        grafo.adicionarVertice(v5);

        // Arestas direcionadas.
        grafo.adicionarAresta(v1, v2, 10, true);
        grafo.adicionarAresta(v1, v2, 20, true);

        grafo.adicionarAresta(v2, v3, 15, true);
        grafo.adicionarAresta(v3, v4, 25, true);

        // Arestas não direcionadas.
        grafo.adicionarAresta(v4, v5, 30, false);
        grafo.adicionarAresta(v5, v1, 40, false);

        System.out.println("\nGrafo inicial:");
        grafo.imprimirGrafo();

        System.out.println("\nRemovendo as arestas de v1 para v2...");
        grafo.removerAresta("v1", "v2");
        grafo.imprimirGrafo();

        System.out.println("\nRemovendo o vértice v3...");
        grafo.removerVertice("v3");
        grafo.imprimirGrafo();

        System.out.println("\n=== TESTE DO GRAFO SIMPLES ===");

        Grafos simples = new Grafos(false);

        Vertice a = new Vertice("A", 100);
        Vertice b = new Vertice("B", 200);
        Vertice c = new Vertice("C", 300);

        simples.adicionarVertice(a);
        simples.adicionarVertice(b);
        simples.adicionarVertice(c);

        simples.adicionarAresta(a, b, 5, true);
        simples.adicionarAresta(b, c, 8, false);

        System.out.println("\nGrafo simples:");
        simples.imprimirGrafo();

        System.out.println("\nTentando adicionar uma aresta paralela...");

        try {
            simples.adicionarAresta(a, b, 12, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        System.out.println("\nGrafo simples após o teste:");
        simples.imprimirGrafo();
    }
}
