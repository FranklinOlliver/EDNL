package AlgoritmoA;

public class Celula implements Comparable<Celula> {

    int linha;
    int coluna;
    int f;  // Custo total (f = g + h)
    int g;  // Custo do caminho percorrido até a célula atual
    int h;  // Heurística (distância estimada até a célula de saída)
    Celula pai;

    public Celula(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    @Override
    public int compareTo(Celula outra) {
        int comparacao = Integer.compare(this.f, outra.f);

        if (comparacao == 0) {
            return Integer.compare(this.h, outra.h);
        }

        return comparacao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Celula outra = (Celula) obj;

        return linha == outra.linha && coluna == outra.coluna;
    }

    @Override
    public int hashCode() {
        return 31 * linha + coluna;
    }
}
