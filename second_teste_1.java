import java.util.Scanner;

public class second_teste_1 {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt(); 
        int M = scanner.nextInt(); 
        int K = scanner.nextInt(); 

        //vou ler o poema e tirar a ultima palavra de cada linha
        String[] ultimasPalavras = new String[N + 1];
        scanner.nextLine(); 

        for (int i = 1; i <= N; i++) {
            String linha = scanner.nextLine();
            String[] palavras = linha.split(" ");

            String ult_palavra = (palavras.length == M) ? palavras[M - 1] : ""; 
            // Se a palavra for longa o suficiente, calculo o estado
            if (ult_palavra.length() >= K) {
                ultimasPalavras[i] = ult_palavra.substring(ult_palavra.length() - K);
            } else {
                // Palavra curta não rima com nada, logo vai ser null
                ultimasPalavras[i] = null; 
            }
        }
        
        scanner.close();
        int contagem1 = 0;
        int contagem2= 0;
        int contagem3 = 0;
        int numVersos = N / 4;
    
        for (int v = 0; v < numVersos; v++) {
            // vou testar isto e ver
            int i1 = 4 * v + 1; 
            int i2 = 4 * v + 2; 
            int i3 = 4 * v + 3;
            int i4 = 4 * v + 4; 
            
            //n últimas palavras
            //W é para encurtar o word
            String W1 = ultimasPalavras[i1];
            String W2 = ultimasPalavras[i2];
            String W3 = ultimasPalavras[i3];
            String W4 = ultimasPalavras[i4];

            // Verificar os pares de rimas necessários
            // A rima é verdadeira se ambos os W não forem nulos E forem iguais.
            boolean R1_2 = W1 != null && W2 != null && W1.equals(W2);
            boolean R3_4 = W3 != null && W4 != null && W3.equals(W4);
            
            boolean R1_3 = W1 != null && W3 != null && W1.equals(W3);
            boolean R2_4 = W2 != null && W4 != null && W2.equals(W4);

            boolean R1_4 = W1 != null && W4 != null && W1.equals(W4);
            boolean R2_3 = W2 != null && W3 != null  && W2.equals(W3);
            if (R1_2 && R3_4) {
                contagem1++;
            }
            if (R1_3 && R2_4) {
                contagem2++;
            }
            if (R1_4 && R2_3) {
                contagem3++;
            }
        }
        System.out.println(contagem1 + " " + contagem2+ " " + contagem3);
    }
}

// complexidade O(N*k)