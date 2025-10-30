public class SelectionSort {

    static void selectionsort(int tamanho, int[] vetor) {
        int iteracoes = 0;
        int trocas = 0;
        System.out.println("==== Selection Sort ====");
        long inicio = System.nanoTime();

        for (int i = 0; i < tamanho - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < tamanho; j++) {
                if (vetor[j] < vetor[minIndex]) {
                    minIndex = j;
                }
                iteracoes++;
            }
            if (minIndex != i) {
                int temp = vetor[i];
                vetor[i] = vetor[minIndex];
                vetor[minIndex] = temp;
                trocas++;
            }
        }

        long tempoIns = System.nanoTime() - inicio;
        System.out.println("Tempo(ns): " + tempoIns);
        System.out.println("Iteracoes: " + iteracoes);
        System.out.println("Trocas: " + trocas);
        System.out.print("Vetor: ");PrintArray.printarArray(vetor, tamanho);
        System.out.println("===============================");
    }
}
