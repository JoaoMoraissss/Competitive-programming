import java.util.*;
import java.io.*;

/**

 * * Complexidade Temporal: O(E * log(V))
 * * Complexidade Espacial: O(N * M)
*/

public class PC044 {

    // Classe auxiliar para representar um estado na PriorityQueue
    static class Node implements Comparable<Node> {
        int r, c;  
        int cost;  

        public Node(int r, int c, int cost) {
            this.r = r;
            this.c = c;
            this.cost = cost;
        }

        // Comparador para a PriorityQueue ordenar pelo menor custo
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }


    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        if (sc.hasNextInt()) {
            int numMazes = sc.nextInt();

            while (numMazes-- > 0) {
                int N = sc.nextInt(); 
                int M = sc.nextInt(); 

                int[][] grid = new int[N][M];

   
                for (int i = 0; i < N; i++) {
                    for (int j = 0; j < M; j++) {
                        grid[i][j] = sc.nextInt();
                    }
                }


                System.out.println(dijkstra(grid, N, M));
            }
        }
        sc.close();
    }

    /**
     * Algoritmo de Dijkstra para encontrar o caminho de custo mínimo.
     * Retorna o custo mínimo de (0,0) a (N-1, M-1).
     */
    private static int dijkstra(int[][] grid, int N, int M) {
       
        int[][] dist = new int[N][M];

      
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();

     
        dist[0][0] = grid[0][0];
        pq.add(new Node(0, 0, dist[0][0]));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int r = current.r;
            int c = current.c;
            int cost = current.cost;


            if (cost > dist[r][c]) continue;

            // Se chegámos ao destino (canto inferior direito), retornamos o custo
            if (r == N - 1 && c == M - 1) {
                return cost;
            }

    
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                // Verificar se o vizinho está dentro dos limites da grelha
                if (nr >= 0 && nr < N && nc >= 0 && nc < M) {
          
                    int newCost = cost + grid[nr][nc];

                    if (newCost < dist[nr][nc]) {
                        dist[nr][nc] = newCost;
                        pq.add(new Node(nr, nc, newCost));
                    }
                }
            }
        }
        
        // Caso teórico onde não há caminho (não deve acontecer neste problema)
        return -1;
    }
}