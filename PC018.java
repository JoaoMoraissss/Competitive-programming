import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter; // Usar PrintWriter para saída rápida
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

public class PC018{

    // --- Estrutura da Fenwick Tree (BIT) ---
    // Esta implementação usa 1-based indexing internamente.
    static class FenwickTree {
        int[] tree;
        int n;

        public FenwickTree(int n) {
            this.n = n;
            this.tree = new int[n + 1];
        }

        // Adiciona 'val' ao índice 'i'
        public void update(int i, int val) {
            while (i <= n) {
                tree[i] += val;
                i += (i & -i); // Avança para o próximo nó relevante
            }
        }

        // Retorna a soma do índice 1 até 'i'
        public int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += tree[i];
                i -= (i & -i); // Recua para o nó "pai"
            }
            return sum;
        }

        // Retorna a soma do intervalo [l, r]
        public int queryRange(int l, int r) {
            return query(r) - query(l - 1);
        }
    }

    // --- Classe para Elementos do Array ---
    // Guarda o valor e o índice original (1-based)
    static class Element implements Comparable<Element> {
        int value;
        int index;

        public Element(int value, int index) {
            this.value = value;
            this.index = index;
        }

        // Ordena por valor, em ORDEM DECRESCENTE
        @Override
        public int compareTo(Element other) {
            return Integer.compare(other.value, this.value);
        }
    }

    // --- Classe para Consultas ---
    static class Query implements Comparable<Query> {
        int k, i, j, originalIndex;

        public Query(int k, int i, int j, int originalIndex) {
            this.k = k;
            this.i = i;
            this.j = j;
            this.originalIndex = originalIndex;
        }

        // Ordena por 'k', em ORDEM DECRESCENTE
        @Override
        public int compareTo(Query other) {
            return Integer.compare(other.k, this.k);
        }
    }

    public static void main(String[] args) throws IOException {
        // I/O Rápido
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out); // Usar PrintWriter
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        // 1. Armazenar Elementos
        Element[] elements = new Element[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            // Usamos 1-based index para a BIT
            elements[i] = new Element(Integer.parseInt(st.nextToken()), i + 1); 
        }

        // 2. Armazenar Consultas
        Query[] queries = new Query[q];
        for (int k = 0; k < q; k++) {
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            int kVal = Integer.parseInt(st.nextToken());
            // Guardamos 'k' como o índice original da consulta
            queries[k] = new Query(kVal, i, j, k); 
        }

        // 3. Ordenar ambos os arrays
        Arrays.sort(elements);
        Arrays.sort(queries);

        int[] answers = new int[q];
        FenwickTree bit = new FenwickTree(n);

        // 4. Processar consultas com "Sweep-Line"
        int elementPointer = 0;

        for (int k = 0; k < q; k++) {
            Query currentQuery = queries[k];

            // "Ativa" todos os elementos do array com valor > k
            while (elementPointer < n && elements[elementPointer].value > currentQuery.k) {
                // Adiciona 1 na posição (índice) original do elemento
                bit.update(elements[elementPointer].index, 1);
                elementPointer++;
            }

            // A BIT agora tem 1s em todos os índices x onde A[x] > k.
            // A resposta é a soma no intervalo [i, j] da consulta.
            answers[currentQuery.originalIndex] = bit.queryRange(currentQuery.i, currentQuery.j);
        }

        // 5. Imprimir respostas na ordem original
        for (int i = 0; i < q; i++) {
            out.println(answers[i]);
        }
        out.flush(); // Importante!
    }
}
