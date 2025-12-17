import java.util.Scanner;

public class DNA{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String dna = scanner.nextLine();
        scanner.close();
        if (dna.isEmpty()) {
            System.out.println(0);
            return;
        }

        int max= 1;
        int cur=1;
        for(int i = 1; i<dna.length(); i++){
            if (dna.charAt(i)==dna.charAt(i-1) ){
                cur++;
                if (max<cur){
                    max=cur;
                }
            }
            else{
                cur=1;
            }

        } 
    System.out.println(max);
    }
}
