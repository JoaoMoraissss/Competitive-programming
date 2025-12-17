import java.util.*;

public class PC026 {
        public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int tamAlice = leitor.nextInt();
        long[] notasAlice = new long[tamAlice];
        for (int i = 0; i < tamAlice; i++) {
            notasAlice[i] = leitor.nextLong();
        }

        int tamBob = leitor.nextInt();
        long[] notasBob = new long[tamBob];
        for (int i = 0; i < tamBob; i++) {
            notasBob[i] = leitor.nextLong();
        }

        long[][] dp = new long[tamAlice + 1][tamBob + 1];
        long MENOS_INFINITO = Long.MIN_VALUE / 2;

        for (int i = 0; i <= tamAlice; i++) {
            Arrays.fill(dp[i], MENOS_INFINITO);
        }
        dp[0][0] = 0;

        for (int i = 1; i <= tamAlice; i++) {
            for (int j = 1; j <= tamBob; j++) {
                long produtoAtual = notasAlice[i - 1] * notasBob[j - 1];
                long pontuacaoDoPar = Math.max(dp[i - 1][j - 1], 0) + produtoAtual;
                long ignorarNotaAlice = dp[i - 1][j];
                long ignorarNotaBob = dp[i][j - 1];
                dp[i][j] = Math.max(pontuacaoDoPar, Math.max(ignorarNotaAlice, ignorarNotaBob));
            }
        }
        System.out.println(dp[tamAlice][tamBob]);
        
        leitor.close();
    }
}