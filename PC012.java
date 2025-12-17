import java.util.*;

public class PC012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long m = sc.nextLong();
        long[] t = new long[n];
        for (int i = 0; i < n; i++) t[i] = sc.nextLong();
        long low = 0; //tava a usar int mas um amigo disse que era melhor long
        long high = Arrays.stream(t).min().getAsLong() * m;
        long res = high;

        while (low <= high) {
            long mid = (low + high) / 2;
            long produtos = 0;
            for (long time : t) {
                produtos += mid / time;
                if (produtos >= m){
                    break;
                }
            }
            if (produtos >= m) {
                res = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        System.out.println(res);
    }
}
