import java.util.*;
import java.io.*;

public class PC014 {

    static long minimalCost(int n, int[] h, int[] c) {
        long total_custo = 0;
        for (int i = 0; i < n; i++) total_custo += c[i];
        long half = (total_custo + 1) / 2;
        // mediaana
        int[] indices = new int[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        int target = quickSelectWeighted(h, c, indices, 0, n - 1, half);
        long custo = 0;
        for (int i = 0; i < n; i++) {
            custo += (long) c[i] * Math.abs(h[i] - target);
        }
        return custo;
    }

    // QuickSelect, estava a fazer com arrayssort e dava limitexceeded, 
    static int quickSelectWeighted(int[] h, int[] c, int[] indices, int left, int right, long half) {
        while (true) {
            if (left == right) return h[indices[left]];
            int pivotIndex = left + (right - left) / 2;
            pivotIndex = partition(indices, h, left, right, pivotIndex);

            long cur_sum = 0;
            for (int i = left; i < pivotIndex; i++) cur_sum += c[indices[i]];

            if (cur_sum >= half) {
                right = pivotIndex - 1;
            } else {
                long pivot_weight = cur_sum + c[indices[pivotIndex]];
                if (pivot_weight >= half) return h[indices[pivotIndex]];
                half -= pivot_weight;
                left = pivotIndex + 1;
            }
        }
    }
    static int partition(int[] indices, int[] h, int left, int right, int pivotIndex) {
        int pivotValue = h[indices[pivotIndex]];
        swap(indices, pivotIndex, right);
        int storeIndex = left;
        for (int i = left; i < right; i++) {
            if (h[indices[i]] < pivotValue) {
                swap(indices, storeIndex, i);
                storeIndex++;
            }
        }
        swap(indices, storeIndex, right);
        return storeIndex;
    }

    static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader buffer_reader = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(buffer_reader.readLine().trim());

        while (T-- > 0) {
            int n = Integer.parseInt(buffer_reader.readLine().trim());
            int[] h = new int[n];
            int[] c = new int[n];

            String[] alturas = buffer_reader.readLine().trim().split(" ");
            String[] custos = buffer_reader.readLine().trim().split(" ");
            for (int i = 0; i < n; i++) {
                h[i] = Integer.parseInt(alturas[i]);
                c[i] = Integer.parseInt(custos[i]);
            }

            System.out.println(minimalCost(n, h, c));
        }
    }
}
