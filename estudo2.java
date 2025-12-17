import java.util.*;

public class estudo2{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        int n= scanner.nextInt();
        int w = scanner.nextInt();
        int[] heights = new int[n];
        for (int i = 0; i < n; i++){
            heights[i]= scanner.nextInt();
        }
        scanner.close();
        //ordena as alturas de forma crescente
        Arrays.sort(heights);
        // calcula o n´umero de linhas necessárias
        int rows=(n+w-1)/w;
         // Verifica para cada coluna se está visível (se cada pessoa da frente é menor que quem está atrás)
        boolean possible = true;
        for (int col = 0; col < w; col++) {
            for (int row = 1; row < rows; row++) {
                int currIdx = row * w + col;
                int prevIdx = (row - 1) * w + col;
                if (currIdx < n && heights[prevIdx] >= heights[currIdx]) {
                    possible = false;
                    break;
                }
            }
            if (!possible) break;
        }

        System.out.println(possible ? "yes" : "no");
    }
}