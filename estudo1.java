import java.util.*;

public class estudo1{
    public static void main(String[] args){
        Scanner scanner=  new Scanner(System.in);
        String palavra = scanner.nextLine().trim();  
        palavra=palavra.toLowerCase();

        boolean isSorted= true;
        boolean isReverseSorted= true;

        for( int i =1; i < palavra.length(); i++){
            if(palavra.charAt(i)< palavra.charAt(i-1)){
                isSorted= false;
            }     
            if (palavra.charAt(i) > palavra.charAt(i-1)) {
                isReverseSorted = false;
            }
        }

        if (isSorted || isReverseSorted){
            System.out.println("yes");
        }

        else{
            System.out.println("no");
        }
    }
}
