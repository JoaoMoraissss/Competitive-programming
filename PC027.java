import java.util.*;

public class PC027 {
    //função auxiliar para obter a cor 
    public static int getRangeColor(int[] prefixSum, int i, int j) {
        int sum = prefixSum[j + 1] - prefixSum[i];
        return sum % 100;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while (T-- > 0) {
            int N = scanner.nextInt();
            int[] colors = new int[N];
            int[] prefixSum = new int[N + 1];
            prefixSum[0] = 0;
            for (int i = 0; i < N; i++) {
                colors[i] = scanner.nextInt();
                prefixSum[i + 1] = prefixSum[i] + colors[i];
            }
            int[][] dp = new int[N][N];
            for (int L = 2; L <= N; L++) {
                for (int i = 0; i <= N - L; i++) {
                    int j = i + L - 1;
                    dp[i][j] = Integer.MAX_VALUE;
                    for (int k = i; k < j; k++) {
                        int corEsquerda = getRangeColor(prefixSum, i, k);
                        int corDireita = getRangeColor(prefixSum, k + 1, j);
                        int custoDaMisturaFinal = corEsquerda * corDireita;
                        int custoTotal = dp[i][k] + dp[k+1][j] + custoDaMisturaFinal;
                        dp[i][j] = Math.min(dp[i][j], custoTotal);
                    }
                }
            }
            System.out.println(dp[0][N - 1]);
        }
        
        scanner.close();
    }
}

