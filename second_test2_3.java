import java.util.*;

public class second_test2_3 {

    private static int N, M, P, K; 
    private static int[] participantes;
    private static ArrayList<Integer>[] adj;
    private static int[][] distancia;

    private static final int NAO_ALCANCADO = -1; 
    private static void bfs(int fonte) {
        Arrays.fill(distancia[fonte], NAO_ALCANCADO);

        Queue<Integer> fila = new LinkedList<>();
        fila.add(fonte);
        distancia[fonte][fonte] = 0; 

        while (!fila.isEmpty()) {
            int u = fila.poll();

            for (int v : adj[u]) {
                if (distancia[fonte][v] == NAO_ALCANCADO) { 
                    distancia[fonte][v] = distancia[fonte][u] + 1;
                    fila.add(v);
                }
            }
        }
    }
    @SuppressWarnings("unchecked")
    private static void resolve() {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        M = scanner.nextInt();
        P = scanner.nextInt();
        K = scanner.nextInt();
        participantes = new int[P];
        adj = new ArrayList[N + 1];
        distancia = new int[N + 1][N + 1];

        for (int i = 1; i <= N; ++i) {
            adj[i] = new ArrayList<>();
        }
        
        //  participantes
        for (int i = 0; i < P; ++i) {
            participantes[i] = scanner.nextInt();
        }

        //  estradas
        for (int i = 0; i < M; ++i) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }
        
        scanner.close();

        //Cálculo de todas as distâncias 
        for (int i = 1; i <= N; ++i) {
            bfs(i);
        }
        int[] tempoChegada = new int[N + 1]; 
        Arrays.fill(tempoChegada, NAO_ALCANCADO);
        int casasRestantes = N;

        for (int casa : participantes) {
            if (tempoChegada[casa] == NAO_ALCANCADO) { 
                tempoChegada[casa] = 0;
                casasRestantes--;
            }
        }

        int diaAtual = 1;

        while (casasRestantes > 0) {
            boolean houvePropagacaoNesteDia = false;
            long alcanceMaximo = (long)diaAtual * K; 

            ArrayList<Integer> novasChegadas = new ArrayList<>();

            for (int u = 1; u <= N; ++u) {
                if (tempoChegada[u] != NAO_ALCANCADO && tempoChegada[u] < diaAtual) {
                    
                    for (int v = 1; v <= N; ++v) {
                        if (tempoChegada[v] == NAO_ALCANCADO) {
                            int dist_uv = distancia[u][v];
                            if (dist_uv != NAO_ALCANCADO && dist_uv <= alcanceMaximo) 
                            {
                                novasChegadas.add(v);
                            }
                        }
                    }
                }
            }
            for (int v : novasChegadas) {
                if (tempoChegada[v] == NAO_ALCANCADO) { 
                    tempoChegada[v] = diaAtual;
                    casasRestantes--;
                    houvePropagacaoNesteDia = true;
                }
            }

            if (!houvePropagacaoNesteDia && casasRestantes > 0) {
                break; 
            }

            diaAtual++;
        }
        for (int i = 1; i <= N; ++i) {
            System.out.print(tempoChegada[i]);
            if (i < N) {
                System.out.print(" ");
            }
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        resolve();
    }
}
