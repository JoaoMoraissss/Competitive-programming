import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.Collections;

public class PC028 {
    private static void calculateStrictLIS(int[] arr, int n, int[] lis_len) {

        ArrayList<Integer> tails = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            int num = arr[i];
            int j = Collections.binarySearch(tails, num);
            if (j < 0) {
                j = -(j + 1);
            }

            if (j == tails.size()) {
                tails.add(num);
            } else {
                tails.set(j, num);
            }
            lis_len[i] = j + 1;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        
        StringBuilder sb = new StringBuilder();

        for (int t = 0; t < T; t++) {
            String line = br.readLine();
            if (line == null || line.trim().isEmpty()) {
                continue;
            }
            
            StringTokenizer st = new StringTokenizer(line);
            int N = Integer.parseInt(st.nextToken());
            
            if (N == 0) {
                 sb.append("0\n");
                 continue;
            }

            int[] A = new int[N];
            for (int i = 0; i < N; i++) {
                A[i] = Integer.parseInt(st.nextToken());
            }
            int[] lis_left = new int[N];
            calculateStrictLIS(A, N, lis_left);
            int[] B = new int[N];
            for (int i = 0; i < N; i++) {
                B[i] = A[N - 1 - i];
            }
            int[] lds_temp = new int[N];
            calculateStrictLIS(B, N, lds_temp);

            int[] lds_right = new int[N];
            for (int i = 0; i < N; i++) {
                lds_right[i] = lds_temp[N - 1 - i];
            }
            int maxWavio = 0;
            for (int i = 0; i < N; i++) {
                int arm_length = Math.min(lis_left[i], lds_right[i]);
                int current_wavio_length = arm_length * 2 - 1;
                
                maxWavio = Math.max(maxWavio, current_wavio_length);
            }
            sb.append(maxWavio).append("\n");
        }
        System.out.print(sb.toString());
    }
}