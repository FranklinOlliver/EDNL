package AlgoritmoA;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class LabirintoAStar {

    private static final int CAMINHO_VAZIO = 0;
    private static final int PAREDE = 1;
    private static final int PONTO_PARTIDA = 2;
    private static final int SAIDA = 3;

    private int[][] labirinto;
    private int linhas;
    private int colunas;

    private Celula pontoPartida;
    private List<Celula> pontosSaida;
    private List<Celula> caminho;

    private Celula[][] celulas;

    public LabirintoAStar(int[][] labirinto) {

        if (labirinto == null || labirinto.length == 0 ||
                labirinto[0] == null || labirinto[0].length == 0) {
            throw new IllegalArgumentException("Labirinto inválido.");
        }

        this.labirinto = labirinto;
        this.linhas = labirinto.length;
        this.colunas = labirinto[0].length;

        for (int i = 0; i < linhas; i++) {
            if (labirinto[i] == null || labirinto[i].length != colunas) {
                throw new IllegalArgumentException("Matriz irregular.");
            }
        }

        this.caminho = new ArrayList<>();
        this.pontosSaida = new ArrayList<>();

        // Cria uma única célula para cada posição do labirinto.
        this.celulas = new Celula[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                celulas[i][j] = new Celula(i, j);
            }
        }

        this.pontoPartida = encontrarCelula(PONTO_PARTIDA);
        this.pontosSaida = encontrarCelulas(SAIDA);

        if (pontoPartida == null) {
            throw new IllegalArgumentException("Ponto de partida não encontrado.");
        }

        if (pontosSaida.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma saída encontrada.");
        }
    }

    public List<Celula> encontrarCaminho() {

        caminho.clear();

        PriorityQueue<Celula> fronteira = new PriorityQueue<>();

        boolean[][] visitado = new boolean[linhas][colunas];

        // Reinicializa os custos das células.
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                Celula celula = celulas[i][j];

                celula.g = Integer.MAX_VALUE;
                celula.h = 0;
                celula.f = Integer.MAX_VALUE;
                celula.pai = null;
            }
        }

        // Inicializa o ponto de partida.
        pontoPartida.g = 0;
        pontoPartida.h = calcularHeuristica(pontoPartida);
        pontoPartida.f = pontoPartida.g + pontoPartida.h;

        fronteira.add(pontoPartida);

        while (!fronteira.isEmpty()) {

            Celula atual = fronteira.poll();

            // Verifica se encontrou uma das saídas.
            for (Celula saida : pontosSaida) {

                if (atual.equals(saida)) {

                    Celula celula = atual;

                    while (celula != null) {
                        caminho.add(0, celula);
                        celula = celula.pai;
                    }

                    return caminho;
                }
            }

            // Obtém os vizinhos da célula atual.
            List<Celula> vizinhos = obterVizinhos(atual);

            for (Celula vizinho : vizinhos) {

                if (visitado[vizinho.linha][vizinho.coluna]) {
                    continue;
                }

                int gTemp = atual.g + 1;

                // Verifica se encontrou um caminho melhor.
                if (gTemp < vizinho.g) {

                    // Remove antes de alterar a prioridade na fila.
                    fronteira.remove(vizinho);

                    vizinho.pai = atual;
                    vizinho.g = gTemp;
                    vizinho.h = calcularHeuristica(vizinho);
                    vizinho.f = vizinho.g + vizinho.h;

                    fronteira.add(vizinho);
                }
            }

            visitado[atual.linha][atual.coluna] = true;
        }

        return caminho;
    }

    private Celula encontrarCelula(int valor) {

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {

                if (labirinto[i][j] == valor) {
                    return celulas[i][j];
                }
            }
        }

        return null;
    }

    private List<Celula> encontrarCelulas(int valor) {

        List<Celula> celulasEncontradas = new ArrayList<>();

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {

                if (labirinto[i][j] == valor) {
                    celulasEncontradas.add(celulas[i][j]);
                }
            }
        }

        return celulasEncontradas;
    }

    private List<Celula> obterVizinhos(Celula celula) {

        List<Celula> vizinhos = new ArrayList<>();

        int linha = celula.linha;
        int coluna = celula.coluna;

        // Acima.
        if (linha > 0 && labirinto[linha - 1][coluna] != PAREDE) {
            vizinhos.add(celulas[linha - 1][coluna]);
        }

        // Abaixo.
        if (linha < linhas - 1 && labirinto[linha + 1][coluna] != PAREDE) {
            vizinhos.add(celulas[linha + 1][coluna]);
        }

        // Esquerda.
        if (coluna > 0 && labirinto[linha][coluna - 1] != PAREDE) {
            vizinhos.add(celulas[linha][coluna - 1]);
        }

        // Direita.
        if (coluna < colunas - 1 && labirinto[linha][coluna + 1] != PAREDE) {
            vizinhos.add(celulas[linha][coluna + 1]);
        }

        return vizinhos;
    }

    private int calcularHeuristica(Celula celula) {

        // Distância de Manhattan até a saída mais próxima.
        int h = Integer.MAX_VALUE;

        for (Celula saida : pontosSaida) {

            int hTemp = Math.abs(celula.linha - saida.linha)
                      + Math.abs(celula.coluna - saida.coluna);

            if (hTemp < h) {
                h = hTemp;
            }
        }

        return h;
    }
}
