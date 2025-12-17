import java.util.*;;
public class contest2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // tive de passar o int do array para integer para usar o Collections.reverseOrder()
        // https://stackoverflow.com/questions/1354326/java-how-to-sort-an-array-of-floats-in-reverse-order
        Integer[] array = new Integer[n];
        //int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }
        scanner.close();
        Arrays.sort(array, Collections.reverseOrder());
        int C=0;
        for (int i = 0; i < n; i++) {
            if (array[i] >= i+1) {
                C++;
            }

            else {
                break;
            }
        }

         System.out.println(C);
    }   
}
              

   
