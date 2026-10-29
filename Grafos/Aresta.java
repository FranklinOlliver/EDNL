package Grafos;
public class Aresta {
    private Vertice origem;
    private Vertice destino;
    private Object valor;
    private boolean direcionada;

    public Aresta(Vertice destino) {
        this(null, destino, null, true);
    }

    public Aresta(Vertice origem, Vertice destino, Object valor, boolean direcionada) {
        if (destino == null) {
            throw new IllegalArgumentException("O destino da aresta não pode ser nulo.");
        }

        if (origem == destino) {
            // Laços são permitidos nesta implementação.
        }

        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.direcionada = direcionada;
    }

    public Vertice getOrigem() {
        return this.origem;
    }

    public Vertice getDestino() {
        return this.destino;
    }

    public Object getValor() {
        return this.valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public boolean isDirecionada() {
        return this.direcionada;
    }
}
