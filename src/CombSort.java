public class CombSort {

    public static int getNextGap(int gap)
    {
        gap = (gap*10)/13;
        if (gap < 1)
            return 1;
        return gap;
    }

    public static void combsort(int tamanho, int vetor[]) {
        int n = tamanho;
        int gap = n;
        int trocas = 0;
        int iteracoes = 0;

        boolean trocou = true;
        System.out.println("==== Comb Sort ====");
        long inicio = System.nanoTime();
        while (gap != 1 || trocou == true) {
            gap = getNextGap(gap);

            trocou = false;

            for (int i = 0; i < n - gap; i++) {
                if (vetor[i] > vetor[i + gap]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + gap];
                    vetor[i + gap] = temp;
                    trocas++;

                    trocou = true;
                }
                iteracoes++;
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
