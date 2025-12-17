import java.util.Scanner;
import java.util.Arrays;

public class PC033 {
    static int N, K, Target;
    static long[][][][] memo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int numCases = sc.nextInt();
            while (numCases-- > 0) {
                N = sc.nextInt();
                K = sc.nextInt();
                Target = N / 2;

                memo = new long[Target + 1][Target + 1][K + 1][2];
                for (int i = 0; i <= Target; i++) {
                    for (int j = 0; j <= Target; j++) {
                        for (int k = 0; k <= K; k++) {
                            Arrays.fill(memo[i][j][k], -1);
                        }
                    }
                }

                System.out.println(solve(1, 0, 1, 0));
            }
        }
    }

    static long solve(int a, int b, int streak, int last) {
        if (a == Target && b == Target) return 1;
        if (memo[a][b][streak][last] != -1) return memo[a][b][streak][last];

        long count = 0;

        if (a < Target) {
            if (last == 0) {
                if (streak < K) count += solve(a + 1, b, streak + 1, 0);
            } else {
                count += solve(a + 1, b, 1, 0);
            }
        }

        if (b < Target && b < a) {
            if (last == 1) {
                if (streak < K) count += solve(a, b + 1, streak + 1, 1);
            } else {
                count += solve(a, b + 1, 1, 1);
            }
        }

        return memo[a][b][streak][last] = count;
    }
}