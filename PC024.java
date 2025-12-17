import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.StringTokenizer;

public class PC024 {
    static int N;
    
    static long[][] bit;
    static long[][] matrix;

    static void update(int x, int y, long delta) {
        for (int i = x; i <= N; i += (i & -i)) {
            for (int j = y; j <= N; j += (j & -j)) {
                bit[i][j] += delta;
            }
        }
    }
    static long query(int x, int y) {
        long sum = 0;
        for (int i = x; i > 0; i -= (i & -i)) {
            for (int j = y; j > 0; j -= (j & -j)) {
                sum += bit[i][j];
            }
        }
        return sum;
    }
    static long getSum(int x1, int y1, int x2, int y2) {
        int r1 = x1 + 1;
        int c1 = y1 + 1;
        int r2 = x2 + 1;
        int c2 = y2 + 1;
        return query(r2, c2) 
             - query(r1 - 1, c2) 
             - query(r2, c1 - 1) 
             + query(r1 - 1, c1 - 1);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        bit = new long[N + 1][N + 1];
        matrix = new long[N][N];
        while (true) {
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                break;
            }

            st = new StringTokenizer(line);
            String command = st.nextToken();

            if (command.equals("SET")) {
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                long num = Long.parseLong(st.nextToken());
                int r = x + 1;
                int c = y + 1;
                long delta = num - matrix[x][y];
                matrix[x][y] = num; // Armazena o novo valor
                update(r, c, delta); // Propaga a diferença na BIT

            } else if (command.equals("SUM")) {
                int x1 = Integer.parseInt(st.nextToken());
                int y1 = Integer.parseInt(st.nextToken());
                int x2 = Integer.parseInt(st.nextToken());
                int y2 = Integer.parseInt(st.nextToken());
                pw.println(getSum(x1, y1, x2, y2));

            } else if (command.equals("END")) {
                break;
            }
        }
        pw.close();
    }
} 