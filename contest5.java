import java.util.*;

public class contest5 {
    // frequencias é map
    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] stickers = new int[n];
        for (int i = 0; i < n; i++) {
            stickers[i] = scanner.nextInt();
        }



        Map<Integer, Integer> frequencias = new HashMap<>();
        for (int x : stickers) {
            if (!frequencias.containsKey(x)) {
                frequencias.put(x, 0); 
            }
            frequencias.put(x, frequencias.get(x) + 1);
        }

        // testar criar uma lista para a seguit ordenar
        List<int[]> listaFrequencias = new ArrayList<>();
        for (int num : frequencias.keySet()) {
            listaFrequencias.add(new int[]{num, frequencias.get(num)});
        }
        // ordenar a listaFrequencias por frequencia decrescente e por numero crescente
          for (int i = 0; i < listaFrequencias.size(); i++) {
            for (int j = i + 1; j < listaFrequencias.size(); j++) {
                int[] a = listaFrequencias.get(i);
                int[] b = listaFrequencias.get(j);
                // ainda nao sei se esta certo, mas na logica do caderno dá, caso dê errado provavelmente é aquiusar um collections.sort
                if (b[1] > a[1] || (b[1] == a[1] && b[0] < a[0])) {
                    listaFrequencias.set(i, b);
                    listaFrequencias.set(j, a);
                }
            }
        }
        List<Integer> resultado = new ArrayList<>();
        int restantes = k;

        // Preencher a lista_resultado com os elementos mais frequentes
        for (int[] par : listaFrequencias) {
            int vezes = Math.min(par[1], restantes);
            for (int i = 0; i < vezes && restantes > 0; i++) {
                resultado.add(par[0]); 
                restantes--; 
            }
            if (restantes == 0) {
                break;
            }
        }
        for (int i = 0; i < resultado.size(); i++) {
            if (i > 0) System.out.print(" "); 
            System.out.print(resultado.get(i));
        }
        System.out.println();
    }
}
    


