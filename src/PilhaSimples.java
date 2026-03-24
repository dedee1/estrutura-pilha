public class PilhaSimples implements PilhaOperacoes {

    String[] pilha;
    int topo;

    public PilhaSimples(int capacidade) {
        if (capacidade <= 0) {
            capacidade = 10;
        }

        this.pilha = new String[capacidade];
        this.topo = -1;

        System.out.println("Pilha simples criada com sucesso!");
    }

    public boolean estaCheia() {
        if (topo == pilha.length - 1) {
            return true;
        }
        return false;
    }

    @Override
    public boolean estaVazia() {
        if (topo == -1) {
            return true;
        }
        return false;
    }

    @Override
    public boolean empilhar(String elemento) {
        if (elemento == null) {
            System.out.println("Não é permitido empilhar elemento nulo.");
            return false;
        }

        if (estaCheia()) {
            System.out.println("A pilha está cheia.");
            return false;
        }

        topo++;
        pilha[topo] = elemento;
        System.out.println("Elemento " + elemento + " empilhado com sucesso!");
        return true;
    }

    @Override
    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        String removido = pilha[topo];
        pilha[topo] = null;
        topo--;

        System.out.println("Elemento " + removido + " desempilhado com sucesso!");
        return removido;
    }

    @Override
    public String topo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        return pilha[topo];
    }

    public void exibirElementos() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return;
        }

        for (int i = topo; i >= 0; i--) {
            System.out.println("Pilha[" + i + "] = " + pilha[i]);
        }
    }

    @Override
    public int contar() {
        return topo + 1;
    }

    @Override
    public void limpar() {
        if (estaVazia()) {
            System.out.println("A pilha já está vazia.");
            return;
        }

        for (int i = 0; i <= topo; i++) {
            pilha[i] = null;
        }

        topo = -1;
        System.out.println("Pilha limpa com sucesso!");
    }

    @Override
    public boolean buscar(String elemento) {
        if (elemento == null) {
            return false;
        }

        if (estaVazia()) {
            return false;
        }

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(elemento)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        if (elemento == null) {
            return 0;
        }

        if (estaVazia()) {
            return 0;
        }

        int contador = 0;

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(elemento)) {
                contador++;
            }
        }

        return contador;
    }

    @Override
    public int substituir(String antigo, String novo) {
        if (antigo == null || novo == null) {
            return 0;
        }

        if (estaVazia()) {
            return 0;
        }

        int substituicoes = 0;

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(antigo)) {
                pilha[i] = novo;
                substituicoes++;
            }
        }

        return substituicoes;
    }
}