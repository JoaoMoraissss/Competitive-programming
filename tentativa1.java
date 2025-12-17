import java.util.Scanner;

public class tentativa1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        boolean crescente= true;
        boolean decrescente= true;
        s=s.toLowerCase();
        for (int i = 1; i < s.length(); i++) {
            if( s.charAt(i)<s.charAt(i-1)){
                crescente= false;
            }
            if( s.charAt(i)>s.charAt(i-1)){
                decrescente= false;
            }
        }

        if (crescente || decrescente) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

    scanner.close();
    }
}
