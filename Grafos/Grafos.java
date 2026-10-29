package Grafos;

import java.util.ArrayList;
import java.util.List;

public class Grafos {
    private List<Vertice> vertices;
    private boolean multigrafo;

    // Por padrão, cria um multigrafo.
    public Grafos() {
        this(true);
    }

    // true = permite arestas paralelas.
    // false = não permite arestas paralelas.
    public Grafos(boolean multigrafo) {
        this.vertices = new ArrayList<>();
        this.multigrafo = multigrafo;
    }

    public void adicionarVertice(Vertice vertice) {
        if (vertice == null) {
            throw new IllegalArgumentException("O vértice não pode ser nulo.");
        }
        if (encontrarVertice(vertice.getNome()) != null) {
            throw new IllegalArgumentException("Já existe um vértice com o nome " + vertice.getNome() + ".");
        }

        this.vertices.add(vertice);
    }

    // Mantém o método original.
    // Cria uma aresta direcionada sem valor associado.
    public void adicionarAresta(Vertice origem, Vertice destino) {
        adicionarAresta(origem, destino, null, true);
    }

    // Adiciona uma aresta com valor e tipo de conexão.
    public void adicionarAresta(Vertice origem, Vertice destino, Object valor, boolean direcionada) {
        validarVertices(origem, destino);

        // Em um grafo simples, não permitimos arestas
        // paralelas entre o mesmo par de vértices.
        if (!multigrafo && existeArestaEntre(origem, destino)) {
            throw new IllegalArgumentException(
                "O grafo simples não permite arestas paralelas "
                + "entre " + origem.getNome()
                + " e " + destino.getNome() 
                + "."
            );
        }

        Aresta aresta = new Aresta(origem, destino, valor, direcionada);

        origem.adicionarAresta(aresta);

        // A aresta não direcionada deve ser acessível
        // a partir dos dois vértices.
        if (!direcionada && origem != destino) {
            destino.adicionarAresta(aresta);
        }
    }

    private void validarVertices(Vertice origem, Vertice destino) {
        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Origem e destino não podem ser nulos.");
        }

        if (!vertices.contains(origem) || !vertices.contains(destino)) {
            throw new IllegalArgumentException("Os vértices precisam pertencer ao grafo.");
        }
    }

    private boolean existeArestaEntre(Vertice origem, Vertice destino) {
        for (Vertice vertice : vertices) {
            for (Aresta aresta : vertice.getArestas()) {
                Vertice a = aresta.getOrigem();
                Vertice b = aresta.getDestino();

                if (a == origem && b == destino) {
                    return true;
                }

                if (a == destino && b == origem) {
                    return true;
                }
            }
        }

        return false;
    }

    public Vertice encontrarVertice(String nome) {
        if (nome == null) {
            return null;
        }

        for (Vertice vertice : this.vertices) {
            if (vertice.getNome().equals(nome)) {
                return vertice;
            }
        }

        return null;
    }

    public void removerVertice(String nome) {
        Vertice vertice = encontrarVertice(nome);

        if (vertice == null) {
            return;
        }

        // Faz uma cópia porque a remoção modifica as listas.
        List<Aresta> arestasParaRemover = new ArrayList<>();

        for (Vertice v : vertices) {
            for (Aresta aresta : v.getArestas()) {
                if (aresta.getOrigem() == vertice || aresta.getDestino() == vertice) {
                    if (!arestasParaRemover.contains(aresta)) {
                        arestasParaRemover.add(aresta);
                    }
                }
            }
        }

        for (Aresta aresta : arestasParaRemover) {
            removerArestaDoGrafo(aresta);
        }

        vertices.remove(vertice);
    }

    // Mantém o comportamento original:
    // remove todas as arestas entre os vértices indicados.
    public void removerAresta(String nomeOrigem, String nomeDestino) {
        Vertice origem = encontrarVertice(nomeOrigem);
        Vertice destino = encontrarVertice(nomeDestino);

        if (origem == null || destino == null) {
            return;
        }

        List<Aresta> arestasParaRemover = new ArrayList<>();

        for (Vertice vertice : vertices) {
            for (Aresta aresta : vertice.getArestas()) {
                boolean mesmaDirecao = aresta.getOrigem() == origem && aresta.getDestino() == destino;
                boolean naoDirecionadaEntreOsDois = !aresta.isDirecionada() && (
                        (aresta.getOrigem() == origem && aresta.getDestino() == destino) || 
                        (aresta.getOrigem() == destino && aresta.getDestino() == origem)
                    );

                if (mesmaDirecao || naoDirecionadaEntreOsDois) {
                    if (!arestasParaRemover.contains(aresta)) {
                        arestasParaRemover.add(aresta);
                    }
                }
            }
        }

        for (Aresta aresta : arestasParaRemover) {
            removerArestaDoGrafo(aresta);
        }
    }

    private void removerArestaDoGrafo(Aresta aresta) {
        Vertice origem = aresta.getOrigem();
        Vertice destino = aresta.getDestino();

        if (origem != null) {
            origem.removerAresta(aresta);
        }

        if (destino != null && destino != origem) {
            destino.removerAresta(aresta);
        }
    }

    public void imprimirGrafo() {
        for (Vertice vertice : vertices) {
            StringBuilder sb = new StringBuilder();
            sb.append(vertice.getNome());

            if (vertice.getValor() != null) {
                sb.append(" [valor: ").append(vertice.getValor()).append("]");
            }

            sb.append(" está conectado com: ");

            if (vertice.getArestas().isEmpty()) {
                sb.append("nenhum vértice");
            } else {
                List<String> conexoes = new ArrayList<>();

                for (Aresta aresta : vertice.getArestas()) {
                    Vertice origem = aresta.getOrigem();
                    Vertice destino = aresta.getDestino();

                    String conexao;

                    if (aresta.isDirecionada()) {
                        if (origem == vertice) {
                            conexao = "-> " + destino.getNome();
                        } else {
                            // Uma aresta direcionada não é uma
                            // conexão de saída deste vértice.
                            continue;
                        }
                    } else {
                        Vertice outro = (origem == vertice) ? destino : origem;
                        conexao = "-- " + outro.getNome();
                    }

                    if (aresta.getValor() != null) {
                        conexao += " (valor: " + aresta.getValor() + ")";
                    }

                    conexoes.add(conexao);
                }

                if (conexoes.isEmpty()) {
                    sb.append("nenhum vértice");
                } else {
                    sb.append(String.join(", ", conexoes));
                }
            }

            System.out.println(sb);
        }
    }
}
