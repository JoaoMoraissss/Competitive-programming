import java.util.*;


public class estudo3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n= scanner.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = scanner.nextInt();
        }
        Map<Integer, Integer> lastOccurrence = new HashMap<>();
        int[] B = new int[n];

        for (int i = 0; i < n; i++) {
            if (lastOccurrence.containsKey(A[i])) {
                B[i] = lastOccurrence.get(A[i]) + 1; // +1 para posição 1-indexed
            } else {
                B[i] = -1;
            }
            lastOccurrence.put(A[i], i); // atualiza última ocorrência
        }

        // Imprime o resultado
        for (int i = 0; i < n; i++) {
            System.out.print(B[i]);
            if (i < n - 1) System.out.print(" ");
        }
    }
}

        
