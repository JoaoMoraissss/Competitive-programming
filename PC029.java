import java.util.Scanner;
import java.lang.Math;

public class PC029{

    /**
     * Calcula o número mínimo de operações (adicionar, remover, substituir) 
     * para converter a string em um palíndromo.
     * Esta é uma adaptação da Distância de Edição.
     * * @param s A string de entrada.
     * @return O custo mínimo de operações.
     */
    public static int solve(String s) {
        int N = s.length();
        if (N <= 1) {
            return 0; // Palíndromo trivial
        }
        int[][] dp = new int[N][N];
        for (int len = 2; len <= N; len++) {
            for (int i = 0; i <= N - len; i++) {
                int j = i + len - 1; 
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1];
                } 

                else {
                    int costReplace = 1 + dp[i + 1][j - 1];
                    int costRemoveI = 1 + dp[i + 1][j];

                    int costRemoveJ = 1 + dp[i][j - 1];

                    dp[i][j] = Math.min(costReplace, Math.min(costRemoveI, costRemoveJ));
                }
            }
        }

        return dp[0][N - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        if (!scanner.hasNextInt()) {
            return;
        }
        int T = scanner.nextInt();
        scanner.nextLine();

        for (int t = 0; t < T; t++) {
            String input = scanner.nextLine();
            int minOperations = solve(input);
            System.out.println(minOperations);
        }

        scanner.close();
    }
}