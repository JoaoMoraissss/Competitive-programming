import java.util.*;
import java.io.*;
public class PC011{
    public static void main(String[] args) throws IOException {
        BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(buffer.readLine());
        String[] parts = buffer.readLine().split(" ");
        Integer[] array = new Integer[n];
        for (int i = 0; i < n; i++){
            array[i] = Integer.parseInt(parts[i]);
        }
 //ajuda do chat para tornar o mais saimples possivel
        Arrays.sort(array, new Comparator<Integer>(){
            public int compare(Integer a, Integer b ){
                int bitsA = Integer.bitCount(a);
                int bitsB = Integer.bitCount(b);
                if (bitsA != bitsB){
                    return bitsB -bitsA; //mais 1's primeiro 
                }
                return a-b; // caso seja empate, o valor mais baixo primeiro
            }
        });
        for( int i = 0; i <n; i++){
            System.out.print(array[i]);
            if (i < n-1){
                System.out.print(" ");
            }
        }
        System.out.println();
    
    }
}