import java.util.*;

public class PC010{
    public static void main(String[] args){

        Scanner scanner= new Scanner(System.in);
        int n= scanner.nextInt();//numero de elementos
        int k= scanner.nextInt(); // tamanaho  da janela
        int[] array= new int[n];

        for (int i = 0; i < n; i++){
            array[i]= scanner.nextInt();
        }

        MultiSet left = new MultiSet();   //tem a mewdiana
        MultiSet right = new MultiSet();  // maiores

        // Tive de ir ao chat, estava a usar uma treeset só que ela não aceita numero repetidos
        Runnable rebalance = () -> {
            while (left.size > right.size + 1) {
                int val = left.lastKey();
                left.remove(val);
                right.add(val);
            }
            while (right.size > left.size) {
                int val = right.firstKey();
                right.remove(val);
                left.add(val);
            }
        };//kakke
        for (int i = 0; i < k; i++) {
            left.add(array[i]);
            rebalance.run();
        }

        StringBuilder stringbuilder = new StringBuilder();
        for (int i = k; i <= n; i++) {
            int med = left.lastKey(); // mediana
            long cost = (long) med * left.size - left.sum
                        + right.sum - (long) med * right.size;
            stringbuilder.append(cost).append(" ");
            if (i == n) break;
            int out = array[i - k];
            int in = array[i];

            if (left.map.containsKey(out)) left.remove(out);
            else right.remove(out);

            if (left.size == 0 || in <= left.lastKey()) left.add(in);
            else right.add(in);

            rebalance.run();
        }
    System.out.println(stringbuilder.toString());

    }

    static class MultiSet {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        long sum = 0;
        int size = 0;

        void add(int x) {
            map.put(x, map.getOrDefault(x, 0) + 1);
            sum += x;
            size++;
        }

        void remove(int x) {
            int c = map.get(x);
            if (c == 1) map.remove(x);
            else map.put(x, c - 1);
            sum -= x;
            size--;
        }

        int firstKey() { return map.firstKey(); }
        int lastKey() { return map.lastKey(); }
    }
}