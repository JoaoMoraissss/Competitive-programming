import java.util.*;
// este codigo está imcompleto, não conta os espaços nem sabe quando é o EOF
public class estudo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 0;
        boolean upp = false;

        char cur = s.charAt(0);

        // Se o primeiro for maiúsculo, pagas 1x
        if (Character.isUpperCase(cur)) {
            upp = true;
            count++;
        }

        for (int i = 1; i < s.length(); i++) {
            char nxt = s.charAt(i);

            // Se muda de letra (ignorando maiúsculas)
            if (Character.toLowerCase(cur) != Character.toLowerCase(nxt)) {
                count++;
                upp = false; // novo grupo
            } else if (!upp && Character.isUpperCase(nxt)) {
                // Se for a primeira maiúscula num grupo
                upp = true;
                count++;
            }

            cur = nxt;
        }

        // Conta o primeiro grupo (se começar minúscula, ainda não contou)
        if (!Character.isUpperCase(s.charAt(0))) {
            count++;
        }

        System.out.println(count);
    }
}
