import java.util.Arrays;
import java.util.Random;

public class App {
    static final int[] tamanhosTesteGrande =  { 31_250_000, 62_500_000, 125_000_000, 250_000_000, 500_000_000 };
    static final int[] tamanhosTesteMedio =   {     12_500,     25_000,      50_000,     100_000,     200_000 };
    static final int[] tamanhosTestePequeno = {          3,          6,          12,          24,          48 };
    static Random aleatorio = new Random();
    static long operacoes;
    static double nanoToMilli = 1.0/1_000_000;
    

    /**
     * Gerador de vetores aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static int[] gerarVetor(int tamanho){
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, tamanho/2);
        }
        return vetor;        
    }

    /**
     * Gerador de vetores de objetos do tipo Integer aleatórios de tamanho pré-definido. 
     * @param tamanho Tamanho do vetor a ser criado.
     * @return Vetor de Objetos Integer com dados aleatórios, com valores entre 1 e (tamanho/2), desordenado.
     */
    static Integer[] gerarVetorObjetos(int tamanho) {
        Integer[] vetor = new Integer[tamanho];
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = aleatorio.nextInt(1, 10 * tamanho);
        }
        return vetor;
    }


    public static void main(String[] args) {
        int[] tamanhos = tamanhosTestePequeno;

        for (int tam : tamanhos) {
            Integer[] vetorOriginal = gerarVetorObjetos(tam);

            BubbleSort<Integer> bolha = new BubbleSort<>();
            InsertionSort<Integer> insercao = new InsertionSort<>();
            SelectionSort<Integer> selecao = new SelectionSort<>();

            Integer[] vetorOrdenadoBolha = bolha.ordenar(vetorOriginal);
            Integer[] vetorOrdenadoInsercao = insercao.ordenar(vetorOriginal);
            Integer[] vetorOrdenadoSelecao = selecao.ordenar(vetorOriginal);

            System.out.println("\n========================================");
            System.out.println("Tamanho do vetor: " + tam);
            System.out.println("Vetor original: " + Arrays.toString(vetorOriginal));

            System.out.println("\nBubbleSort:");
            System.out.println("Vetor ordenado: " + Arrays.toString(vetorOrdenadoBolha));
            System.out.println("Comparações: " + bolha.getComparacoes());
            System.out.println("Movimentações: " + bolha.getMovimentacoes());
            System.out.println("Tempo de ordenação (ms): " + bolha.getTempoOrdenacao());

            System.out.println("\nInsertionSort:");
            System.out.println("Vetor ordenado: " + Arrays.toString(vetorOrdenadoInsercao));
            System.out.println("Comparações: " + insercao.getComparacoes());
            System.out.println("Movimentações: " + insercao.getMovimentacoes());
            System.out.println("Tempo de ordenação (ms): " + insercao.getTempoOrdenacao());

            System.out.println("\nSelectionSort:");
            System.out.println("Vetor ordenado: " + Arrays.toString(vetorOrdenadoSelecao));
            System.out.println("Comparações: " + selecao.getComparacoes());
            System.out.println("Movimentações: " + selecao.getMovimentacoes());
            System.out.println("Tempo de ordenação (ms): " + selecao.getTempoOrdenacao());
        }
    }
}
