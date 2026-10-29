import java.util.ArrayList;

public class ArvoreB {

    public class Node {
        ArrayList<Integer> chaves;
        ArrayList<Node> filhos;
        Node pai;

        public Node() {
            this.chaves = new ArrayList<>();
            this.filhos = new ArrayList<>();
            this.pai = null;
        }
    }

    Node root;
    int ordem;

    public ArvoreB(int ordem) {
        this.ordem = ordem;
        this.root = null;
    }

    public void Insert(int valor) {

        // Árvore vazia
        if (this.root == null) {

            Node novo = new Node();
            novo.pai = null;
            novo.chaves.add(valor);

            this.root = novo;
            return;
        }

        // Procura o nó onde a chave deve ser inserida
        Node last = Busca(valor);

        // Não permite chave duplicada
        if (last.chaves.contains(valor)) {
            return;
        }

        // Se o nó estiver cheio, faz a cisão
        if (last.chaves.size() == (2 * this.ordem - 1)) {

            cisao(last);

            // Depois da cisão, procura novamente o nó correto
            last = Busca(valor);

            // Evita duplicidade
            if (last.chaves.contains(valor)) {
                return;
            }
        }

        // Insere a chave no nó
        last.chaves.add(valor);
        last.chaves.sort(null);
    }

    public Node cisao(Node no) {

        int meioIndex = no.chaves.size() / 2;
        int meio = no.chaves.get(meioIndex);

        // Cria os dois novos nós
        Node esquerda = new Node();
        Node direita = new Node();

        /*
         * Copia as chaves menores que o elemento do meio
         * para o nó da esquerda.
         */
        for (int i = 0; i < meioIndex; i++) {
            esquerda.chaves.add(no.chaves.get(i));
        }

        /*
         * Copia as chaves maiores que o elemento do meio
         * para o nó da direita.
         */
        for (int i = meioIndex + 1; i < no.chaves.size(); i++) {
            direita.chaves.add(no.chaves.get(i));
        }

        /*
         * Se o nó possui filhos, também precisamos
         * distribuí-los entre esquerda e direita.
         */
        if (no.filhos.size() > 0) {

            // A esquerda recebe meioIndex + 1 filhos
            for (int i = 0; i <= meioIndex; i++) {

                if (i < no.filhos.size()) {
                    Node filho = no.filhos.get(i);
                    esquerda.filhos.add(filho);
                    filho.pai = esquerda;
                }
            }

            // A direita recebe os filhos restantes
            for (int i = meioIndex + 1; i < no.filhos.size(); i++) {

                Node filho = no.filhos.get(i);
                direita.filhos.add(filho);
                filho.pai = direita;
            }
        }

        /*
         * CASO 1:
         * O nó possui um pai.
         */
        if (no.pai != null) {

            Node pai = no.pai;

            /*
             * Se o pai estiver cheio, primeiro precisamos
             * dividi-lo.
             */
            if (pai.chaves.size() == (2 * this.ordem - 1)) {

                Node paiOriginal = pai;

                cisao(paiOriginal);

                /*
                 * Depois da cisão do pai, precisamos
                 * encontrar novamente o pai correto
                 * do nó que estamos dividindo.
                 */
                pai = esquerda.pai;

                if (pai == null) {
                    pai = BuscaPai(meio);
                }
            }

            /*
             * Localiza a posição do nó antigo dentro
             * dos filhos do pai.
             */
            int index = pai.filhos.indexOf(no);

            /*
             * Caso o nó ainda esteja no pai.
             */
            if (index >= 0) {

                // Remove o nó antigo
                pai.filhos.remove(index);

                // Insere os dois novos nós
                pai.filhos.add(index, esquerda);
                pai.filhos.add(index + 1, direita);

                // Define o pai dos novos nós
                esquerda.pai = pai;
                direita.pai = pai;

                /*
                 * Insere a chave do meio no pai.
                 */
                pai.chaves.add(meio);
                pai.chaves.sort(null);

                return esquerda;
            }

            /*
             * Caso o nó não seja encontrado diretamente,
             * procuramos novamente.
             */
            return Busca(meio);
        }

        /*
         * CASO 2:
         * O nó é a raiz.
         *
         * Criamos uma nova raiz.
         */
        Node pai = new Node();

        pai.chaves.add(meio);

        esquerda.pai = pai;
        direita.pai = pai;

        pai.filhos.add(esquerda);
        pai.filhos.add(direita);

        this.root = pai;

        return esquerda;
    }

    public Node Busca(int valor) throws EBVazio {

        if (this.root == null) {
            throw new EBVazio("Árvore vazia");
        }

        Node r = this.root;

        while (r != null) {

            int i = 0;

            /*
             * Procura a posição da chave.
             */
            while (i < r.chaves.size() && valor > r.chaves.get(i)) {
                i++;
            }

            /*
             * Encontrou a chave.
             */
            if (i < r.chaves.size() && r.chaves.get(i) == valor) {
                return r;
            }

            /*
             * Se não possui filhos, o nó atual é
             * onde a nova chave deverá ser inserida.
             */
            if (r.filhos.size() == 0) {
                return r;
            }

            /*
             * Desce para o filho correspondente.
             */
            if (i < r.filhos.size()) {
                r = r.filhos.get(i);
            } else {
                return r;
            }
        }

        throw new EBVazio("Não existe esse valor");
    }

    /*
     * Método auxiliar utilizado para localizar
     * o pai de uma chave.
     */
    private Node BuscaPai(int valor) {

        if (root == null) {
            return null;
        }

        Node atual = root;

        while (atual != null) {

            for (int i = 0; i < atual.chaves.size(); i++) {

                if (atual.chaves.get(i) == valor) {
                    return atual.pai;
                }

                if (valor < atual.chaves.get(i)) {

                    if (i < atual.filhos.size()) {
                        atual = atual.filhos.get(i);
                        break;
                    }

                    return atual.pai;
                }

                if (i == atual.chaves.size() - 1) {

                    if (i + 1 < atual.filhos.size()) {
                        atual = atual.filhos.get(i + 1);
                        break;
                    }

                    return atual.pai;
                }
            }
        }

        return null;
    }


    // ============================================================
    // MÉTODO PARA IMPRIMIR A ÁRVORE B
    // ============================================================

    public void imprimir() {

        if (this.root == null) {
            System.out.println("Árvore vazia.");
            return;
        }

        System.out.println();
        System.out.println("========== ÁRVORE B ==========");

        imprimirRecursivo(this.root, 0);

        System.out.println("==============================");
    }


    // Método auxiliar para imprimir cada nível da árvore
    private void imprimirRecursivo(Node no, int nivel) {

        if (no == null) {
            return;
        }

        // Espaçamento para representar o nível da árvore
        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }

        // Imprime as chaves do nó
        System.out.println("Nível " + nivel + ": " + no.chaves);

        // Imprime os filhos
        for (Node filho : no.filhos) {
            imprimirRecursivo(filho, nivel + 1);
        }
    }

}
