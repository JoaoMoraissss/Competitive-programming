import java.util.Scanner;
import java.util.Arrays;

public class PC034 {
    static int R, C, B, S;
    static char[][] map;
    static int[][] type; 
    static int[] colCost;
    static int[][] memo;
    static final int INF = 100000000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            R = sc.nextInt();
            C = sc.nextInt();
            B = sc.nextInt();
            S = sc.nextInt();
            
            map = new char[R][C];
            type = new int[R][C]; 
            
            for (int i = 0; i < R; i++) {
                String line = sc.next();
                map[i] = line.toCharArray();
            }

            for (int j = 0; j < C; j++) {
                if (map[0][j] == '#' && type[0][j] == 0) {
                    dfs(0, j, 1);
                }
            }

            for (int j = 0; j < C; j++) {
                if (map[R - 1][j] == '#' && type[R - 1][j] == 0) {
                    dfs(R - 1, j, 2);
                }
            }

            colCost = new int[C];
            for (int j = 0; j < C; j++) {
                int lastNorth = -1;
                int firstSouth = -1;

                for (int i = 0; i < R; i++) {
                    if (type[i][j] == 1) lastNorth = i;
                    if (type[i][j] == 2 && firstSouth == -1) firstSouth = i;
                }

                if (lastNorth != -1 && firstSouth != -1 && firstSouth > lastNorth) {
                    colCost[j] = firstSouth - lastNorth - 1;
                } else {
                    colCost[j] = INF;
                }
            }

            memo = new int[C + 1][B + 1];
            for (int i = 0; i <= C; i++) {
                Arrays.fill(memo[i], -1);
            }

            System.out.println(solve(0, B));
        }
    }

    static void dfs(int r, int c, int t) {
        if (r < 0 || r >= R || c < 0 || c >= C || map[r][c] != '#' || type[r][c] != 0) {
            return;
        }
        type[r][c] = t;
        dfs(r + 1, c, t);
        dfs(r - 1, c, t);
        dfs(r, c + 1, t);
        dfs(r, c - 1, t);
    }

    static int solve(int idx, int k) {
        if (k == 0) return 0;
        if (idx >= C) return INF;
        if (memo[idx][k] != -1) return memo[idx][k];

        int res = solve(idx + 1, k);

        if (colCost[idx] != INF) {
            int take = colCost[idx];
            int nextIdx = idx + S + 1;
            int remaining = solve(nextIdx, k - 1);
            if (remaining != INF) {
                res = Math.min(res, take + remaining);
            }
        }

        return memo[idx][k] = res;
    }
}