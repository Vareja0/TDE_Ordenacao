# Algoritmos de Ordenação – Análise Comparativa

## Descrição do Trabalho

Este projeto implementa e compara **6 algoritmos de ordenação** em Java:

- **Bubble Sort**
- **Selection Sort**
- **Cocktail Sort**
- **Comb Sort**
- **Gnome Sort**
- **Bucket Sort**

Cada algoritmo foi testado com **3 vetores de 20 elementos**:
1. **Vetor 1** – {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28}
2. **Vetor 2** – {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32}
3. **Vetor 3** – {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6}

Os resultados foram coletados com contagem manual de **iterações**, **trocas** e **tempo de execução em nanosegundos**, permitindo uma análise detalhada de desempenho em diferentes cenários.

---

## Descrição das Métricas

| Métrica         | Descrição |
|----------------|-----------|
| **Tempo (ns)** | Tempo total de execução do algoritmo em **nanosegundos** (`System.nanoTime()`). Reflete a **performance real**. |
| **Iterações**  | Número total de **passagens por laços ou comparações internas** (contadas via `iteracoes++`). Mede a **complexidade de controle**. |
| **Trocas**     | Número de **trocas de elementos** realizadas (`trocas++`). Indica o **custo de escrita na memória** e estabilidade. |

---

## Vetor 1 (Aleatório)

| Algoritmo       | Tempo (ns) | Iterações | Trocas |
|----------------|------------|-----------|--------|
| Bubble Sort     | 6 923      | 180       | 78     |
| Selection Sort  | 5 009      | 190       | 18     |
| Cocktail Sort   | 7 274      | 154       | 78     |
| Comb Sort       | 5 159      | 129       | 22     |
| Gnome Sort      | 5 811      | 176       | 78     |
| **Bucket Sort** | **185 277**| **128**   | **7**  |

---

## Vetor 2 (Ordenado)

| Algoritmo       | Tempo (ns) | Iterações | Trocas |
|----------------|------------|-----------|--------|
| Bubble Sort     | 711        | 19        | 0      |
| Selection Sort  | 4 118      | 190       | 0      |
| Cocktail Sort   | 622        | 19        | 0      |
| Comb Sort       | 3 256      | 110       | 0      |
| Gnome Sort      | 661        | 20        | 0      |
| **Bucket Sort** | **7 625**  | **120**   | **0**  |

---

## Vetor 3 (Decrescente)

| Algoritmo       | Tempo (ns) | Iterações | Trocas |
|----------------|------------|-----------|--------|
| Bubble Sort     | 10 099     | 190       | 190    |
| Selection Sort  | 5 060      | 190       | 10     |
| Cocktail Sort   | 10 589     | 190       | 190    |
| Comb Sort       | 4 739      | 129       | 18     |
| Gnome Sort      | 15 349     | 400       | 190    |
| **Bucket Sort** | **14 177** | **204**   | **47** |

---

## Comparação por Métrica 

| Métrica           | Vetor 1                     | Vetor 2                     | Vetor 3                     |
|-------------------|-----------------------------|-----------------------------|-----------------------------|
| **Menor Tempo**   | **Selection Sort** (5 009 ns) | **Cocktail Sort** (622 ns) | **Comb Sort** (4 739 ns)   |
| **Menos Iterações** | **Bucket Sort** (128)      | **Bubble Sort** (19)        | **Comb Sort** (129)        |
| **Menos Trocas**  | **Bucket Sort** (7)        | **Todos** (0)               | **Selection Sort** (10)    |

---

## Média Geral (3 Vetores)

| Algoritmo       | Tempo Médio (ns) | Iterações Média | Trocas Média |
|----------------|------------------|------------------|--------------|
| Selection Sort  | **4 729**        | 190              | 9.3          |
| Comb Sort       | 4 385            | 122.7            | 13.3         |
| Cocktail Sort   | 6 162            | 121              | 89.3         |
| Gnome Sort      | 7 274            | 198.7            | 89.3         |
| Bubble Sort     | 5 911            | 129.7            | 89.3         |
| Bucket Sort     | 69 026           | 150.7            | 18.0         |

---

## Conclusão – Melhor Algoritmo por Critério

| Critério                    | Vencedor                | Justificativa |
|-----------------------------|-------------------------|---------------|
| **Mais rápido (média)**     | **Comb Sort**           | 4 385 ns |
| **Menos trocas (total)**    | **Bucket Sort**         | 54 trocas no total |
| **Menos iterações (média)** | **Comb Sort**           | 122.7 iterações |
| **Vetor ordenado**          | **Cocktail Sort**       | 622 ns |
| **Vetor decrescente**       | **Comb Sort**           | 4 739 ns, 18 trocas |
| **Vetor aleatório**         | **Selection Sort**      | 5 009 ns, 18 trocas |

