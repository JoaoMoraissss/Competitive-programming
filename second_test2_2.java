import java.util.*;
import java.io.*;
// vou tentar usar uma estratégia greedy porque ele vai escolher o melhor tendo em conta a ordem alfabética 

public class second_test2_2{

    // Estrutura para guardar a posição e os candidatos ordenados
    private static class posicaoCandidatos {
        int index;
        List<Character> candidatos; 

        public posicaoCandidatos(int index, List<Character> candidatos) {
            this.index = index;
            this.candidatos = candidatos;
        }
    }
    // Função de potência
    private static long potencias(long base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int M = scanner.nextInt();
        int C = scanner.nextInt();
        // com jeitinho tenho de usar long....
        long K = scanner.nextLong(); 
        String palavra = scanner.next(); 
        String[] listaOpcoes = new String[M];
        for (int i = 0; i < M; i++) {
            listaOpcoes[i] = scanner.next();
        }
        //identificar posições '#' e ordenar candidatos
        List<posicaoCandidatos> illegiblePositions = new ArrayList<>();
        int contador = 0; 

        for (int i = 0; i < N; i++) {
            if (palavra.charAt(i) == '#') {
                List<Character> currentcandidatos = new ArrayList<>();
                String opcoes = listaOpcoes[contador];
                
                // Adiciona e ordena os candidatos por causa da ordem alfabética que tem de ter 
                for (char c : opcoes.toCharArray()) {
                    currentcandidatos.add(c);
                }
                Collections.sort(currentcandidatos); // fui buscar ao stackoverflow
                illegiblePositions.add(new posicaoCandidatos(i, currentcandidatos));
                contador++;
            }
        }
        char[] palavraFinal = palavra.toCharArray();
    

        // Algoritmo Greedy
        for (int j = 0; j < M; j++) {
            posicaoCandidatos info = illegiblePositions.get(j);
            
            // remaining_illegible é o número de posições '#' que faltam preencher (após esta)
            int remaining_illegible = M - (j + 1); 
            long C_long = C;
            long tamanho_bloco;
            if (remaining_illegible == 0) {
                // C^0 = 1
                tamanho_bloco = 1;
            } else {
                // Cálculo de C^remaining_illegible. Usamos uma função auxiliar para potência.
                tamanho_bloco = potencias(C_long, remaining_illegible);
            }
            for (int l = 0; l < C; l++) {
                if (K > tamanho_bloco) {
        
                    K -= tamanho_bloco;
                } else {

                    palavraFinal[info.index] = info.candidatos.get(l);
                    break;
                }
            }
        }
        System.out.println(new String(palavraFinal)); 
        scanner.close();
    }
}