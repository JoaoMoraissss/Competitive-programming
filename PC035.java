import java.util.HashMap;
import java.util.Scanner;

public class PC035 {
    static int R, C;
    static HashMap<Long, Boolean> memo = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int numCases = sc.nextInt();
            for (int i = 1; i <= numCases; i++) {
                R = sc.nextInt();
                C = sc.nextInt();
                
                int[] heights = new int[C];
                char[][] grid = new char[R][C];
                for (int r = 0; r < R; r++) {
                    String line = sc.next();
                    grid[r] = line.toCharArray();
                }

                for (int c = 0; c < C; c++) {
                    int h = 0;
                    for (int r = R - 1; r >= 0; r--) {
                        if (grid[r][c] != '.') {
                            h++;
                        } else {
                            break;
                        }
                    }
                    heights[c] = h;
                }

                memo.clear();
                boolean win = canWin(encode(heights));
                System.out.println("Case #" + i + ": " + (win ? "winning position" : "losing position"));
            }
        }
        sc.close();
    }

    static long encode(int[] heights) {
        long state = 0;
        for (int i = 0; i < heights.length; i++) {
            state |= ((long) heights[i] << (4 * i));
        }
        return state;
    }

    static int[] decode(long state) {
        int[] heights = new int[C];
        for (int i = 0; i < C; i++) {
            heights[i] = (int) ((state >> (4 * i)) & 0xF);
        }
        return heights;
    }

    static boolean canWin(long state) {
        if (memo.containsKey(state)) {
            return memo.get(state);
        }

        int[] h = decode(state);
        
        int count = 0;
        for (int val : h) count += val;
        
        if (count == 1) {
            memo.put(state, false);
            return false;
        }

        for (int c = 0; c < C; c++) {
            for (int r = 0; r < h[c]; r++) {
                if (c == 0 && r == 0) continue;

                long nextState = 0;
                for (int k = 0; k < C; k++) {
                    int newH = h[k];
                    if (k >= c) {
                        newH = Math.min(h[k], r);
                    }
                    nextState |= ((long) newH << (4 * k));
                }

                if (!canWin(nextState)) {
                    memo.put(state, true);
                    return true;
                }
            }
        }

        memo.put(state, false);
        return false;
    }
}
