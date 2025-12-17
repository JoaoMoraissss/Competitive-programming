import java.util.Scanner;

public class PCCF2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt(); 
        for (int i = 0; i < num; i++) {
            int tam = scanner.nextInt(); 

            int k = 0; 

            // primeiro vamos só contar para depois imprimir k
            for (int linha = 1; linha <= tam; linha++) {
                k++;
                if (linha < tam) k++; 
            }

            System.out.println(k); 
            // usei caht gpt para esta parte, não estava a perceber
            for (int linha = 1; linha <= tam; linha++) {
                System.out.println(linha + " 1 " + linha);

                if (linha < tam) {
                    System.out.println(linha + " " + (linha + 1) + " " + tam);
                }
            }
        }

        scanner.close();
    }
}
