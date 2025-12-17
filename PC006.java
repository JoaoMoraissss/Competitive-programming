import java.util.*;

public class PC006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;
            Map<String, Integer> frequencia = new HashMap<>();
            for (int i = 0; i < n; i++) {
                int[] linha = new int[5];
                for (int j = 0; j < 5; j++) {
                    linha[j] = sc.nextInt();
                }
                Arrays.sort(linha);
                //passar pra string
                String key = Arrays.toString(linha); 
                frequencia.put(key, frequencia.getOrDefault(key, 0) + 1);
            }
            int maxfrequencia = 0;
            for (int i : frequencia.values()) {
                if (i > maxfrequencia) {
                    maxfrequencia = i;
                }
            }
            int winners = 0;
            for (int i : frequencia.values()) {
                if (i == maxfrequencia) {
                    winners += i;
                }
            }
            System.out.println(winners);
        }

        sc.close();
    }
}



