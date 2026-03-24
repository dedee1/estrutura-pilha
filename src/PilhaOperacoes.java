public interface PilhaOperacoes {

    boolean empilhar(String elemento);

    String desempilhar();

    String topo();

    boolean estaVazia();

    int contar();

    void limpar();

    boolean buscar(String elemento);

    int contarOcorrencias(String elemento);

    int substituir(String antigo, String novo);
}