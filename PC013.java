import java.util.*;
import java.io.*;

public class PC013{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        int T = scanner.nextInt();
        while (T-->0){
            int N= scanner.nextInt();
            int F= scanner.nextInt();
            int[] r= new int[N];
            for (int i = 0; i < N; i++) {
                r[i] = scanner.nextInt();
            }
            int pessoas = F + 1; 
            double ans = maximoVolume(r, pessoas);
            System.out.printf("%.4f%n", ans);
        }
        scanner.close();

    }
// verificamos se é possivel servir os pedaços com tal volume 
    public static boolean servir(double[] volumes, int pessoas, double v){
        int count = 0;
        for(double i: volumes){
            count+=(int)(i/v);
        }
        return count>=pessoas;
    }
    // vai devolver o maior valor do volume para cada  fatia
    public static double maximoVolume(int[] r, int pessoas){
        double[] volumes= new double[r.length];
        double ls= 0; // vai ser o meu limite superior
        for (int i = 0; i < r.length; i++) {
            volumes[i] = Math.PI * r[i] * r[i];
            ls = Math.max(ls, volumes[i]);
        }

        double li= 0; //limite inferior
        for (int t = 0; t < 60; t++) {
            double mid = (li+ ls) / 2.0;
            if (servir(volumes, pessoas, mid)) {
                li= mid;
            } 
            else {
                ls = mid;
            }
        }
        return li;
    }
}









