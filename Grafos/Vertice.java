package Grafos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vertice {
    private String nome;
    private Object valor;
    private List<Aresta> arestas;

    public Vertice(String nome) {
        this(nome, null);
    }

    public Vertice(String nome, Object valor) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do vértice não pode ser vazio.");
        }

        this.nome = nome;
        this.valor = valor;
        this.arestas = new ArrayList<>();
    }

    public String getNome() {
        return this.nome;
    }

    public Object getValor() {
        return this.valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public List<Aresta> getArestas() {
        return Collections.unmodifiableList(this.arestas);
    }

    void adicionarAresta(Aresta aresta) {
        this.arestas.add(aresta);
    }

    void removerAresta(Aresta aresta) {
        this.arestas.remove(aresta);
    }
}
