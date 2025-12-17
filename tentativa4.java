import java.util.*;

public class tentativa4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();  // lê a linha inteira
        sc.close();

        int cost = 0;
        boolean shiftHeld = false; // indica se o Shift está a ser pressionado
        char prevBase = '\0';      // última tecla base (letra minúscula ou espaço)

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // tecla base: espaço ou letra minúscula correspondente
            char base = (ch == ' ') ? ' ' : Character.toLowerCase(ch);

            // custo de pressionar uma nova tecla base (ou primeira vez)
            if (i == 0 || base != prevBase) {
                cost++;
            }
            prevBase = base;

            // verificar se precisa do Shift
            if (ch == ' ') {
                // espaço não afeta o shift
                continue;
            } else if (Character.isUpperCase(ch)) {
                if (!shiftHeld) {
                    cost++;        // custo de pressionar Shift
                    shiftHeld = true;
                }
            } else { // letra minúscula
                if (shiftHeld) {
                    shiftHeld = false; // soltar Shift é grátis
                }
            }
        }

        System.out.println(cost);
    }
}
