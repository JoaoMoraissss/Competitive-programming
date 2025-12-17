import java.util.*;
import java.io.*;

public class PC022 {
    // Fenwick Tree (BIT) 
    static long[] bit;
    static int maxSize; // O M vai ser o número de cidades a Oeste

    public static void update(int idx, int val) {
        while (idx <= maxSize) {
            bit[idx] += val;
            idx += idx & (-idx);
        }
    }

    //soma cumulativa de 1 até o idx
    public static long query(int idx) {
        long sum = 0;
        while (idx > 0) {
            sum += bit[idx];
            idx -= idx & (-idx); 
        }
        return sum;
    }

    // Classe para representar uma Estrada
    static class Estrada  implements Comparable<Estrada > {
        int east;
        int west;

        public Estrada (int east, int west) {
            this.east = east;
            this.west = west;
        }

        
        //Lógica de ordenação:
        @Override
        public int compareTo(Estrada  other) {
            if (this.east != other.east) {
                return Integer.compare(other.east, this.east); // Decrescente
            }
            return Integer.compare(other.west, this.west); // Decrescente
        }
    }
    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);
        int N = scanner.nextInt();
        int M = scanner.nextInt();
        int K = scanner.nextInt();
        maxSize = M;
        bit = new long[M + 1];

        // Guardar as Estradas
        Estrada[] estradas = new Estrada[K];
        for (int i = 0; i < K; i++) {
            int x = scanner.nextInt(); // East
            int y = scanner.nextInt(); // West
            estradas[i] = new Estrada(x, y);
        }

        // Ordenar as Estradas
        Arrays.sort(estradas);

        long totalCrossings = 0;
        for (int i = 0; i < K; i++) {
            int westCity = estradas[i].west;
            
            totalCrossings += query(westCity - 1);
            
            update(westCity, 1);
        }
        out.println(totalCrossings);
        
        out.flush(); 
        out.close(); 
    }
}
