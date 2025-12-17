import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PC005{
    public static void main ( String[] args){
        Scanner scanner = new Scanner(System.in);
        int S= scanner.nextInt();
        Map<Long, Integer> frequencia = new HashMap<>();
        for (int i = 0; i< S; i++){
        //em vez de criar duas listas, uma com a freq e outra com os valores, vou criar um map com o numero e a freq
            long num = scanner.nextInt();    
            if (frequencia.containsKey(num)) {
                frequencia.put(num, frequencia.get(num) + 1);
            }
            else {
                frequencia.put(num, 1);
            }
        }
        long remove = 0;
        for (Map.Entry<Long, Integer> entry : frequencia.entrySet()) {// Ia utilizar frequencia.forEach, mas pesquisei por formas de percorrer um map e optei por um entrySet
            long v = entry.getKey();
            int c = entry.getValue();
            if (c >= v) {
                remove += c - v;
            } else {
                remove += c;
            }
        }
        System.out.println(remove);
    }
}



