public class Main {
    public static void main(String[] args) {

        System.out.println("------ PILHA SIMPLES ------");
        PilhaSimples pilha1 = new PilhaSimples(5);

        pilha1.empilhar("Ana");
        pilha1.empilhar("Carlos");
        pilha1.empilhar("Pedro");
        pilha1.exibirElementos();

        System.out.println("Topo da pilha: " + pilha1.topo());
        System.out.println("Quantidade de elementos: " + pilha1.contar());
        System.out.println("Buscar Ana: " + pilha1.buscar("Ana"));
        System.out.println("Ocorrências de Ana: " + pilha1.contarOcorrencias("Ana"));

        pilha1.empilhar("Ana");
        System.out.println("Ocorrências de Ana: " + pilha1.contarOcorrencias("Ana"));

        System.out.println("Substituições realizadas: " + pilha1.substituir("Ana", "Maria"));
        pilha1.exibirElementos();

        System.out.println("Elemento removido: " + pilha1.desempilhar());
        pilha1.exibirElementos();

        pilha1.limpar();
        pilha1.exibirElementos();

        System.out.println();
        System.out.println("------ PILHA DINÂMICA ------");
        PilhaDinamica pilha2 = new PilhaDinamica();

        pilha2.empilhar("Joao");
        pilha2.empilhar("Lucas");
        pilha2.empilhar("Bruno");
        pilha2.exibirElementos();

        System.out.println("Topo da pilha: " + pilha2.topo());
        System.out.println("Quantidade de elementos: " + pilha2.contar());
        System.out.println("Buscar Lucas: " + pilha2.buscar("Lucas"));
        System.out.println("Ocorrências de Joao: " + pilha2.contarOcorrencias("Joao"));

        pilha2.empilhar("Joao");
        System.out.println("Ocorrências de Joao: " + pilha2.contarOcorrencias("Joao"));

        System.out.println("Substituições realizadas: " + pilha2.substituir("Joao", "Rafael"));
        pilha2.exibirElementos();

        System.out.println("Elemento removido: " + pilha2.desempilhar());
        pilha2.exibirElementos();

        pilha2.limpar();
        pilha2.exibirElementos();
    }
}