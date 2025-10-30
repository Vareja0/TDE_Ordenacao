void main() {
    int tamanho = 20;
    BubbleSort bubbleSort = new BubbleSort();
    SelectionSort selectionSort = new SelectionSort();
    CocktailSort cocktailSort = new CocktailSort();
    CombSort combSort = new CombSort();
    GnomeSort gnomeSort = new GnomeSort();
    BucketSort bucketSort = new BucketSort();

    int[] vetor1= {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};

    int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};

    int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

    int[][] vetores = {vetor1, vetor2, vetor3};

    for (int i = 0; i < 3; i++){
        int[] vetorAtual = vetores[i];

        System.out.println("-------- Vetor " + (i + 1) + " ----------");

        bubbleSort.bubblesort(tamanho, copiarArray(tamanho, vetorAtual));
        selectionSort.selectionsort(tamanho, copiarArray(tamanho, vetorAtual));
        cocktailSort.cocktailsort(tamanho, copiarArray(tamanho, vetorAtual));
        combSort.combsort(tamanho, copiarArray(tamanho, vetorAtual));
        gnomeSort.gnomesort(tamanho, copiarArray(tamanho, vetorAtual));
        bucketSort.bucketsort(tamanho, copiarArray(tamanho, vetorAtual));
    }
}

int[] copiarArray(int tamanho, int[]vetor){
    int[] vetorCopia = new int[tamanho];
    for (int i = 0; i < tamanho; i++){
        vetorCopia[i] = vetor[i];
    }
    return vetorCopia;
}
