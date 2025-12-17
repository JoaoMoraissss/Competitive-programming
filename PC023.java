import java.util.*;
import java.io.*;

public class PC023 {
    static int maxSize;
    static long[] B1;
    static long[] B2; 
    public static void update(long[] bit, int idx, long val) {
    // Correção que fiz : Itera enquanto o idx estiver dentro dos limites do array
        while (idx < bit.length) { 
            bit[idx] += val;
            idx += idx & (-idx);
    }
}

    //soma cumulativa de 1 até o idx
    public static long query(long[] bit, int idx) {
        long sum = 0;
        while (idx > 0) {
            sum += bit[idx];
            idx -= idx & (-idx); 
        }
        return sum;
    }

        
    static void rangeUpdate(int p, int q, long v) {
        update(B1, p, v);
        update(B2, p, v * p);
        update(B1, q + 1, -v);
        update(B2, q + 1, -v * (q + 1));
    }

    static long prefixSum(int x) {
        long sumB1 = query(B1, x);
        long sumB2 = query(B2, x);
        return(x + 1) * sumB1 - sumB2;
    }


    static long rangeQuery(int p, int q) {
        return prefixSum(q) - prefixSum(p - 1);
    }

public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner(System.in); 
        PrintWriter pw = new PrintWriter(System.out);

        maxSize = scanner.nextInt(); 
        int C = scanner.nextInt();   
        
        B1 = new long[maxSize + 2];
        B2 = new long[maxSize + 2];

        for (int i = 0; i < C; i++) {
    
            int type = scanner.nextInt();

            if (type == 0) {
                int p = scanner.nextInt();
                int q = scanner.nextInt();
                long v = scanner.nextLong();
                rangeUpdate(p, q, v);
            } else {
                int p = scanner.nextInt();
                int q = scanner.nextInt();
                pw.println(rangeQuery(p, q));
            }
        }
        
        pw.flush();
        pw.close();
    }
}
