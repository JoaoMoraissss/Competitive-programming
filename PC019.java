import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.StringTokenizer;

public class PC019 {

    static final int INF = Integer.MAX_VALUE;
    static final int NEG_INF = Integer.MIN_VALUE;

    // Nó que armazena o mínimo e o máximo
    static class Node {
        int min, max;

        Node(int min, int max) {
            this.min = min;
            this.max = max;
        }

        // Nó "vazio" para consultas fora da rampa
        Node() {
            this.min = INF;
            this.max = NEG_INF;
        }

        // Combina dois nós (min dos mins, max dos maxs)
        static Node merge(Node a, Node b) {
            return new Node(
                Math.min(a.min, b.min),
                Math.max(a.max, b.max)
            );
        }
    }

    static int N;
    static int[][] grid;
    // A nossa Árvore de Segmentos 2D
    // tree[pos_y][pos_x]
    static Node[][] tree;

    // --- Funções da Árvore X (Interna) ---

    // Constrói uma X-tree para uma Y-tree no nó 'pos_y',
    // baseando-se apenas na linha 'row_y'
    static void build_x(int pos_y, int pos_x, int x_start, int x_end, int row_y) {
        if (x_start == x_end) {
            tree[pos_y][pos_x] = new Node(grid[row_y][x_start], grid[row_y][x_start]);
        } else {
            int mid_x = (x_start + x_end) / 2;
            build_x(pos_y, 2 * pos_x, x_start, mid_x, row_y);
            build_x(pos_y, 2 * pos_x + 1, mid_x + 1, x_end, row_y);
            tree[pos_y][pos_x] = Node.merge(tree[pos_y][2 * pos_x], tree[pos_y][2 * pos_x + 1]);
        }
    }

    // Dá "merge" das X-trees dos filhos 'pos_y_child1' e 'pos_y_child2'
    // para a X-tree do pai 'pos_y_target'
    static void merge_x_trees(int pos_y_target, int pos_y_child1, int pos_y_child2, int pos_x, int x_start, int x_end) {
        if (x_start == x_end) {
            tree[pos_y_target][pos_x] = Node.merge(tree[pos_y_child1][pos_x], tree[pos_y_child2][pos_x]);
        } else {
            int mid_x = (x_start + x_end) / 2;
            merge_x_trees(pos_y_target, pos_y_child1, pos_y_child2, 2 * pos_x, x_start, mid_x);
            merge_x_trees(pos_y_target, pos_y_child1, pos_y_child2, 2 * pos_x + 1, mid_x + 1, x_end);
            tree[pos_y_target][pos_x] = Node.merge(tree[pos_y_target][2 * pos_x], tree[pos_y_target][2 * pos_x + 1]);
        }
    }
    
    // Atualiza a X-tree no nó 'pos_y'
    static void update_x(int pos_y, int pos_x, int x_start, int x_end, int target_x, int value, boolean is_y_leaf) {
        if (x_start == x_end) { // x_start == target_x
            if (is_y_leaf) {
                // Nó folha (Y) e folha (X): atualiza o valor
                tree[pos_y][pos_x] = new Node(value, value);
            } else {
                // Nó interno (Y) e folha (X): dá merge dos seus filhos Y
                tree[pos_y][pos_x] = Node.merge(tree[2 * pos_y][pos_x], tree[2 * pos_y + 1][pos_x]);
            }
        } else {
            int mid_x = (x_start + x_end) / 2;
            if (target_x <= mid_x) {
                update_x(pos_y, 2 * pos_x, x_start, mid_x, target_x, value, is_y_leaf);
            } else {
                update_x(pos_y, 2 * pos_x + 1, mid_x + 1, x_end, target_x, value, is_y_leaf);
            }
            tree[pos_y][pos_x] = Node.merge(tree[pos_y][2 * pos_x], tree[pos_y][2 * pos_x + 1]);
        }
    }

    // Faz uma consulta 1D na X-tree do nó 'pos_y'
    static Node query_x(int pos_y, int pos_x, int x_start, int x_end, int x1, int x2) {
        if (x_start > x2 || x_end < x1) {
            return new Node(); // Nó vazio
        }
        if (x1 <= x_start && x_end <= x2) {
            return tree[pos_y][pos_x];
        }
        int mid_x = (x_start + x_end) / 2;
        Node left = query_x(pos_y, 2 * pos_x, x_start, mid_x, x1, x2);
        Node right = query_x(pos_y, 2 * pos_x + 1, mid_x + 1, x_end, x1, x2);
        return Node.merge(left, right);
    }

    // --- Funções da Árvore Y (Externa) ---

    static void build_y(int pos_y, int y_start, int y_end) {
        if (y_start == y_end) {
            // Nó folha Y: constrói a X-tree para esta linha
            build_x(pos_y, 1, 1, N, y_start);
        } else {
            int mid_y = (y_start + y_end) / 2;
            build_y(2 * pos_y, y_start, mid_y);
            build_y(2 * pos_y + 1, mid_y + 1, y_end);
            
            // Nó interno Y: dá merge das X-trees dos filhos
            merge_x_trees(pos_y, 2 * pos_y, 2 * pos_y + 1, 1, 1, N);
        }
    }
    
    // Inicia a atualização 2D
    static void update_y(int pos_y, int y_start, int y_end, int target_y, int target_x, int value) {
        if (y_start > target_y || y_end < target_y) {
            return; // Fora da rampa Y
        }
        
        // Este nó Y (pos_y) está no caminho; atualiza a sua X-tree
        update_x(pos_y, 1, 1, N, target_x, value, y_start == y_end);

        if (y_start != y_end) {
            int mid_y = (y_start + y_end) / 2;
            update_y(2 * pos_y, y_start, mid_y, target_y, target_x, value);
            update_y(2 * pos_y + 1, mid_y + 1, y_end, target_y, target_x, value);
        }
    }

    // Inicia a consulta 2D
    static Node query_y(int pos_y, int y_start, int y_end, int y1, int y2, int x1, int x2) {
        if (y_start > y2 || y_end < y1) {
            return new Node(); // Nó vazio
        }
        if (y1 <= y_start && y_end <= y2) {
            // Rampa Y totalmente contida; consulta a X-tree
            return query_x(pos_y, 1, 1, N, x1, x2);
        }
        
        int mid_y = (y_start + y_end) / 2;
        Node left = query_y(2 * pos_y, y_start, mid_y, y1, y2, x1, x2);
        Node right = query_y(2 * pos_y + 1, mid_y + 1, y_end, y1, y2, x1, x2);
        return Node.merge(left, right);
    }

    // --- Main ---
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        grid = new int[N + 1][N + 1];
        tree = new Node[4 * N][4 * N];

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= N; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // Constrói a árvore 2D
        build_y(1, 1, N);

        int Q = Integer.parseInt(br.readLine());
        for (int q = 0; q < Q; q++) {
            st = new StringTokenizer(br.readLine());
            char type = st.nextToken().charAt(0);
            
            if (type == 'c') {
                int y = Integer.parseInt(st.nextToken());
                int x = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());
                // Nota: O problema parece usar (linha, coluna), mas
                // o exemplo (c 2 3 10) muda (y=2, x=3).
                update_y(1, 1, N, y, x, v);
                
            } else if (type == 'q') {
                int y1 = Integer.parseInt(st.nextToken());
                int x1 = Integer.parseInt(st.nextToken());
                int y2 = Integer.parseInt(st.nextToken());
                int x2 = Integer.parseInt(st.nextToken());
                
                Node result = query_y(1, 1, N, y1, y2, x1, x2);
                out.println(result.max + " " + result.min);
            }
        }
        out.flush();
    }
}

