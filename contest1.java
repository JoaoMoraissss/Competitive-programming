import java.util.*;

public class contest1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int A = scanner.nextInt();
            int B = scanner.nextInt();
            int K = scanner.nextInt();
            int pares = K / 2;
            int start= pares * (A - B);
            if (K % 2 == 1) {
                start+= A;  
            }
            System.out.println(start);
        }
        scanner.close();
    }
}
