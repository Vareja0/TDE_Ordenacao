public class CocktailSort {

    static void cocktailsort(int tamanho, int[] vetor) {
        boolean trocou = true;
        int inicio = 0;
        int fim = tamanho - 1;
        int temp;
        int trocas = 0;
        int iteracoes = 0;
        System.out.println("==== Cocktail Sort ====");
        long inicioT = System.nanoTime();

        while (trocou) {
            trocou = false;

            for (int i = inicio; i < fim; i++) {
                if (vetor[i] > vetor[i + 1]) {
                    temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    trocou = true;
                    trocas++;
                }
                iteracoes++;
            }

            if (!trocou) {
                break;
            }

            trocou = false;
            fim--;

            for (int i = fim; i > inicio; i--) {
                if (vetor[i] < vetor[i - 1]) {
                    temp = vetor[i];
                    vetor[i] = vetor[i - 1];
                    vetor[i - 1] = temp;
                    trocou = true;
                    trocas++;
                }
                iteracoes++;
            }

            inicio++;
        }

        long tempoIns = System.nanoTime() - inicioT;
        System.out.println("Tempo(ns): " + tempoIns);
        System.out.println("Iteracoes: " + iteracoes);
        System.out.println("Trocas: " + trocas);
        System.out.print("Vetor: ");PrintArray.printarArray(vetor, tamanho);
        System.out.println("===============================");
    }
}
