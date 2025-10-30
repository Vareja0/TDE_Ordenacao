public class BucketSort {
    private static final int numBuckets = 10;
    int trocas;
    int iteracoes;

    public void bucketsort(int tamanho, int[] vetor){
        int min = vetor[0];
        int max = vetor[0];
        iteracoes = 0;
        trocas = 0;
        System.out.println("==== Bucket Sort ====");
        long inicio = System.nanoTime();

        for (int i = 0; i < tamanho; i++){
            iteracoes++;
            if (vetor[i] < min) min = vetor[i];
            if (vetor[i] > max) max = vetor[i];
        }

        Lista[] buckets = new Lista[numBuckets];

        if (min == max) {
            long tempoIns = System.nanoTime() - inicio;
            System.out.println("Tempo(ns): " + tempoIns);
            System.out.println("Iteracoes: " + iteracoes);
            System.out.println("Trocas: " + trocas);
            System.out.print("Vetor: ");PrintArray.printarArray(vetor, tamanho);
            System.out.println("===============================");
            return;
        }


        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new Lista();
            iteracoes++;
        }

        for (int i = 0; i < tamanho; i++) {
            iteracoes++;
            int idx = (int) (((long)(vetor[i] - min) * numBuckets) / (max - min + 1));
            if (idx >= numBuckets) idx = numBuckets - 1;
            buckets[idx].inserir(vetor[i]);
            iteracoes++;
        }

        for (int b = 0; b < numBuckets; b++) {
            if (buckets[b].primeiro != null) {
                bubbleSort(buckets[b]);
            }
            iteracoes++;
        }

        int k = 0;
        for (int b = 0; b < numBuckets; b++) {
            Node atual = buckets[b].primeiro;
            iteracoes++;

            while (atual != null) {
                vetor[k++] = atual.data;
                atual = atual.proximo;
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

    public void bubbleSort(Lista lista) {
        if (lista.primeiro == null) return;

        boolean trocou;
        do {
            trocou = false;
            Node atual = lista.primeiro;

            while (atual.proximo != null) {
                if (atual.data > atual.proximo.data) {
                    int temp = atual.data;
                    atual.data = atual.proximo.data;
                    atual.proximo.data = temp;
                    trocou = true;
                    trocas++;
                }
                atual = atual.proximo;
                iteracoes++;
            }
        } while (trocou);
    }
}
