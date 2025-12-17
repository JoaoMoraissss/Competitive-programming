
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.InputMismatchException;

public class PC017 {

    static final int MAX = 200_005;
    static final int MAX_ST = MAX * 4;

    // A Árvore de Segmentos. Cada nó guarda o MÁXIMO de quartos
    // no seu intervalo [start, end].
    static int[] segmentTree = new int[MAX_ST];
    
    // Array original com a capacidade dos hotéis
    static int[] H = new int[MAX];
    static int n;

    /**
     * Constrói a Árvore de Segmentos inicial.
     * @param pos Posição atual na segmentTree (1-indexed)
     * @param start Início do intervalo (1-indexed)
     * @param end Fim do intervalo (1-indexed)
     */
    static void build(int pos, int start, int end) {
        if (start == end) {
            // Nó folha: guarda a capacidade do hotel 'start'
            segmentTree[pos] = H[start];
        } else {
            int middle = (start + end) / 2;
            build(pos * 2, start, middle);
            build(pos * 2 + 1, middle + 1, end);
            
            // Nó interno: guarda o MÁXIMO da capacidade dos seus filhos
            segmentTree[pos] = Math.max(segmentTree[pos * 2], segmentTree[pos * 2 + 1]);
        }
    }

    /**
     * Atualiza a capacidade do hotel 'hotel_idx' para o novo valor 'v'.
     * @param pos Posição atual na segmentTree
     * @param start Início do intervalo
     * @param end Fim do intervalo
     * @param hotel_idx O índice (1-based) do hotel a atualizar
     * @param v O novo valor da capacidade
     */
    static void update(int pos, int start, int end, int hotel_idx, int v) {
        // Se o hotel está fora deste intervalo, ignora
        if (start > hotel_idx || end < hotel_idx) return;
        
        if (start == end) {
            // Encontrámos o nó folha (o hotel)
            H[hotel_idx] = v; // Atualiza o array base
            segmentTree[pos] = v; // Atualiza a árvore
        } else {
            // Continua a procurar nos filhos
            int middle = (start + end) / 2;
            update(pos * 2, start, middle, hotel_idx, v);
            update(pos * 2 + 1, middle + 1, end, hotel_idx, v);
            
            // Atualiza o máximo deste nó com base nos filhos
            segmentTree[pos] = Math.max(segmentTree[pos * 2], segmentTree[pos * 2 + 1]);
        }
    }

    /**
     * Procura o *primeiro* hotel (índice mais baixo) com capacidade >= r.
     * @param pos Posição atual na segmentTree
     * @param start Início do intervalo
     * @param end Fim do intervalo
     * @param r O número de quartos necessários
     * @return O índice (1-based) do hotel, ou 0 se nenhum for encontrado.
     */
    static int query(int pos, int start, int end, int r) {
        // Se o MÁXIMO de quartos neste intervalo é menor que o necessário,
        // então nenhum hotel aqui serve.
        if (segmentTree[pos] < r) {
            return 0; // 0 significa "não encontrado"
        }

        // Se chegámos a um nó folha (um único hotel),
        // e sabemos que ele tem capacidade (teste acima), este é o hotel.
        if (start == end) {
            return start;
        }

        // Procura recursiva. Damos SEMPRE prioridade ao filho da esquerda,
        // porque o problema pede o *primeiro* hotel.
        int middle = (start + end) / 2;
        
        // Verifica se o filho da esquerda tem algum hotel que sirva
        if (segmentTree[pos * 2] >= r) {
            // Sim, o hotel está no intervalo da esquerda
            return query(pos * 2, start, middle, r);
        } else {
            // Não. O primeiro hotel que serve *tem* de estar no intervalo da direita.
            return query(pos * 2 + 1, middle + 1, end, r);
        }
    }

    // A partir daqui é o código principal e o FastScanner
    
    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        n = scanner.nextInt();
        int m = scanner.nextInt(); // Número de grupos (queries)
        
        for (int i = 1; i <= n; i++) {
            H[i] = scanner.nextInt(); // Lê as capacidades dos hotéis
        }

        // Constrói a árvore com as capacidades máximas
        build(1, 1, n);

        // Usamos StringBuilder para I/O rápido
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < m; i++) {
            int r = scanner.nextInt(); // Lê o tamanho do grupo

            // Procura o primeiro hotel com 'r' quartos
            int hotel_idx = query(1, 1, n, r);
            
            // Anexa o resultado à string de saída
            sb.append(hotel_idx).append(" ");

            // Se encontrámos um hotel (idx != 0), atualiza a sua capacidade
            if (hotel_idx != 0) {
                int new_capacity = H[hotel_idx] - r;
                update(1, 1, n, hotel_idx, new_capacity);
            }
        }
        
        // Imprime todos os resultados de uma só vez
        System.out.println(sb.toString().trim());
    }
}
