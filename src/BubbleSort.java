public class BubbleSort {

    public static void bubblesort(int tamanho, int []vetor){
        int temp = 0;
        int flag = 0;
        int trocas = 0;
        int iteracoes = 0;
        System.out.println("==== Bubble Sort ====");
        long inicio = System.nanoTime();
        for (int i = 0; i < tamanho; i++){
            flag = 1;
            for (int j = 1; j < tamanho - i; j++){
                if (vetor[j -1] > vetor[j]){
                    temp = vetor[j - 1];
                    vetor[j - 1] = vetor[j];
                    vetor[j] = temp;
                    flag = 0;
                    trocas++;
                }
                iteracoes++;
            }
            if (flag == 1) break;
        }
        long tempoIns = System.nanoTime() - inicio;
        System.out.println("Tempo(ns): " + tempoIns);
        System.out.println("Iteracoes: " + iteracoes);
        System.out.println("Trocas: " + trocas);
        System.out.print("Vetor: ");PrintArray.printarArray(vetor, tamanho);
        System.out.println("===============================");


    }
}
