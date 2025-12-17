import java.io.BufferedReader; // Para ler a entrada de forma eficiente
import java.io.InputStreamReader; // Para "conectar" a leitura do sistema
import java.io.IOException; // Para lidar com exceções de I/O
import java.io.PrintWriter; // Para escrever a saída de forma eficiente
import java.util.StringTokenizer; // Para "partir" uma linha de entrada em números

public class PC021 {

    /**
     * Esta é uma implementação do Algoritmo de Kadane 1D.
     * Dado um array 1D (int[]), ele encontra a soma máxima
     * de um sub-array contíguo em tempo O(N).
     */
    private static int kadane(int[] arr) {
        int n = arr.length;
        
        // Assumindo que N >= 1, conforme as restrições do problema.
        int maxGlobal = arr[0];
        int maxAtual = arr[0];

        // Começa a partir do segundo elemento
        for (int i = 1; i < n; i++) {
            // O "maxAtual" é ou o elemento atual (começando uma nova subsequência)
            // ou o elemento atual somado à subsequência anterior.
            maxAtual = Math.max(arr[i], maxAtual + arr[i]);
            
            // O "maxGlobal" é o maior "maxAtual" que já vimos.
            maxGlobal = Math.max(maxGlobal, maxAtual);
        }
        
        return maxGlobal;
    }

    public static void main(String[] args) throws IOException {
        
        // --- Configuração de I/O Rápido ---
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        // --- Leitura do Tamanho da Matriz ---
        int N = Integer.parseInt(br.readLine());

        // Declara a matriz 2D
        int[][] matriz = new int[N][N];

        // --- Leitura da Matriz ---
        for (int i = 0; i < N; i++) {
            // Lê a linha inteira (ex: "9 2 -6 2")
            st = new StringTokenizer(br.readLine());
            
            for (int j = 0; j < N; j++) {
                // Pega o próximo "token" (número) da linha
                matriz[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // Esta variável guardará a resposta final.
        // Inicializamos com o menor valor possível.
        int maxSomaRetangulo = Integer.MIN_VALUE;

        // --- Início da Solução O(N^3) ---

        // Loop 1 (O(N)): Fixa a coluna da ESQUERDA (colEsq)
        for (int colEsq = 0; colEsq < N; colEsq++) {
            
            // Este é o nosso array 1D temporário ("comprimido").
            // Ele vai guardar a SOMA ACUMULADA das linhas.
            // É (re)inicializado com zeros em cada iteração da colEsq.
            int[] somasLinhas = new int[N]; // Em Java, é inicializado com 0's por padrão

            // Loop 2 (O(N)): Fixa a coluna da DIREITA (colDir)
            // A colDir começa em colEsq e vai até o fim.
            for (int colDir = colEsq; colDir < N; colDir++) {
                
                // Loop 3 (O(N)): Atualiza o array de "somasLinhas".
                // Esta é a parte da "Cumulative Sum" (Soma Acumulada).
                // Adicionamos os valores da nova `colDir` ao nosso array 1D.
                for (int i = 0; i < N; i++) {
                    somasLinhas[i] += matriz[i][colDir];
                }

                // `somasLinhas[i]` agora contém a soma da linha `i`
                // desde `colEsq` até `colDir`.
                
                // Agora, `somasLinhas` é um problema 1D.
                // Aplicamos o Algoritmo de Kadane a ele.
                
                // (O(N)): Aplicamos o Algoritmo de Kadane 1D
                int maxSomaFatia = kadane(somasLinhas);

                // O resultado do Kadane's é a maior soma de sub-retângulo
                // que TERMINA na `colDir` e COMEÇA na `colEsq`.
                
                // Atualizamos a nossa resposta global.
                maxSomaRetangulo = Math.max(maxSomaRetangulo, maxSomaFatia);
            }
        }
        // O total de loops é N * N * (N + N) = O(N^3)

        // --- Fim da Solução ---
        
        // Imprime a resposta final
        pw.println(maxSomaRetangulo);

        // Fecha o "PrintWriter" para garantir que a saída seja enviada
        pw.close();
    }
}