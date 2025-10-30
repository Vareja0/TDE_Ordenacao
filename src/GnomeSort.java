public class GnomeSort {

    public static void gnomesort(int tamanho, int vetor[]){
        int i = 0;
        int trocas = 0;
        int iteracoes = 0;
        System.out.println("==== Gnome Sort ====");
        long inicio = System.nanoTime();
        while (i < tamanho){
            if (i == 0 || vetor[i - 1] <= vetor[i]) i++;
            else {
                int tmp = vetor[i];
                vetor[i] = vetor[i - 1];
                vetor[--i] = tmp;
                trocas++;
            }
            iteracoes++;
        }
        long tempoIns = System.nanoTime() - inicio;
        System.out.println("Tempo(ns): " + tempoIns);
        System.out.println("Iteracoes: " + iteracoes);
        System.out.println("Trocas: " + trocas);
        System.out.print("Vetor: ");PrintArray.printarArray(vetor, tamanho);
        System.out.println("===============================");

    }
}
