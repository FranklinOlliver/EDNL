public class TesteArvoreB {

    public static void main(String[] args) {

        // Cria uma Árvore B de ordem 3
        ArvoreB arvore = new ArvoreB(3);

        System.out.println("Inserindo elementos...");

        arvore.Insert(10);
        arvore.Insert(20);
        arvore.Insert(30);
        arvore.Insert(40);
        arvore.Insert(50);
        arvore.Insert(60);
        arvore.Insert(70);
        arvore.Insert(80);
        arvore.Insert(90);
        arvore.Insert(100);

        System.out.println("Elementos inseridos!");

        // Mostra a árvore
        arvore.imprimir();

        // Testando a busca
        try {

            System.out.println();
            System.out.println("========== TESTE DE BUSCA ==========");

            ArvoreB.Node resultado = arvore.Busca(50);

            System.out.println("Valor 50 encontrado no nó:");
            System.out.println(resultado.chaves);

        } catch (EBVazio e) {

            System.out.println(e.getMessage());
        }
    }
}
