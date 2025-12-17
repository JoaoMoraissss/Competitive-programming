import java.util.Scanner;
public class PC003 {
    public static void main(String args[]){
        Scanner scanner= new Scanner(System.in);
        int n= scanner.nextInt();
        scanner.nextLine();
        for (int i= 0; i < n; i++){
            String phrase=scanner.nextLine();
            String[] words = phrase.split(" ");
            String A=words[0];
            String B= words [1];
            if (subsequence(A,B)){
                System.out.println("yes");
            }
            else{
                System.out.println("no");
            }
        }
    scanner.close();
    }


    public static boolean subsequence( String A, String B){
        int j=0;
        int k= 0;

        while (j<A.length() && k < B.length()){
            if (A.charAt(j)== B.charAt(k)){
                j++;
            }
            k++;
        }
        return j==A.length();
    }
}

    

        