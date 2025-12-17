import java.util.*;
public class tentativa3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = scanner.nextInt();
        }
        scanner.close();
        int[] B = new int[n];
        Map<Integer, Integer> lastOccurrence = new HashMap<>();
        for (int i = 0; i < n; i++) {
           if (lastOccurrence.containsKey(A[i])) {
               B[i] = lastOccurrence.get(A[i])+1;
           } else {
               B[i] = -1;
           }
           lastOccurrence.put(A[i], i);
        }
        for (int i = 0; i < n; i++) {
            System.out.print(B[i]);
            if (i < n - 1) {
                System.out.print(" ");
            }
        }   
    }
}


