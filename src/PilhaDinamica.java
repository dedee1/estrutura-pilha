public class PilhaDinamica implements PilhaOperacoes {

    No topo;
    int tamanho;

    public PilhaDinamica() {
        this.topo = null;
        this.tamanho = 0;

        System.out.println("Pilha dinâmica criada com sucesso!");
    }

    @Override
    public boolean empilhar(String elemento) {
        if (elemento == null) {
            System.out.println("Não é permitido empilhar elemento nulo.");
            return false;
        }

        No novoNo = new No(elemento);
        novoNo.setProx(topo);
        topo = novoNo;
        tamanho++;

        System.out.println("Elemento " + elemento + " empilhado com sucesso!");
        return true;
    }

    @Override
    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        String removido = topo.getConteudo();
        topo = topo.getProx();
        tamanho--;

        System.out.println("Elemento " + removido + " desempilhado com sucesso!");
        return removido;
    }

    @Override
    public String topo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        return topo.getConteudo();
    }

    @Override
    public boolean estaVazia() {
        if (topo == null) {
            return true;
        }
        return false;
    }

    public void exibirElementos() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return;
        }

        No aux = topo;
        int indice = tamanho - 1;

        while (aux != null) {
            System.out.println("Pilha[" + indice + "] = " + aux.getConteudo());
            aux = aux.getProx();
            indice--;
        }
    }

    @Override
    public int contar() {
        return tamanho;
    }

    @Override
    public void limpar() {
        if (estaVazia()) {
            System.out.println("A pilha já está vazia.");
            return;
        }

        topo = null;
        tamanho = 0;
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

        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                return true;
            }

            aux = aux.getProx();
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
        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                contador++;
            }

            aux = aux.getProx();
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
        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(antigo)) {
                aux.setConteudo(novo);
                substituicoes++;
            }

            aux = aux.getProx();
        }

        return substituicoes;
    }
}