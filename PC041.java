import java.util.*;

public class PC041 {

    // Nova Representação: 0123 (Topo L->R), 4567 (Fundo L->R)
    // [0] [1] [2] [3]
    // [4] [5] [6] [7]
    
    // Estado Inicial do Problema: (1, 2, 3, 4) e (8, 7, 6, 5)
    private static final String ESTADO_INICIAL = "12348765";

    // A entrada está na ordem horária: (0, 1, 2, 3, 4, 5, 6, 7)
    // Canto Inferior Direito é o 5º elemento (alvoArray[4]).
    public static String mapearAlvo(int[] alvoArray) {
        char[] novoEstado = new char[8];
        
        // Linha Superior (0, 1, 2, 3)
        novoEstado[0] = (char) (alvoArray[0] + '0'); // 1º da lista horária
        novoEstado[1] = (char) (alvoArray[1] + '0'); // 2º
        novoEstado[2] = (char) (alvoArray[2] + '0'); // 3º
        novoEstado[3] = (char) (alvoArray[3] + '0'); // 4º

        // Linha Inferior (4, 5, 6, 7)
        novoEstado[4] = (char) (alvoArray[7] + '0'); // 8º da lista horária (Inferior Esquerdo)
        novoEstado[5] = (char) (alvoArray[6] + '0'); // 7º
        novoEstado[6] = (char) (alvoArray[5] + '0'); // 6º
        novoEstado[7] = (char) (alvoArray[4] + '0'); // 5º da lista horária (Inferior Direito)
        
        return new String(novoEstado);
    }


    // A: Inverte a linha superior com a inferior.
    // (0,1,2,3, 4,5,6,7) -> (4,5,6,7, 0,1,2,3)
    public static String transformarA(String estado) {
        return estado.substring(4, 8) + estado.substring(0, 4);
    }
    
    // B: Rotação circular de 1 coluna para a direita.
    // [0] [1] [2] [3]  -> [3] [0] [1] [2]
    // [4] [5] [6] [7]  -> [7] [4] [5] [6]
    public static String transformarB(String estado) {
        return "" + estado.charAt(3) + estado.charAt(0) + estado.charAt(1) + estado.charAt(2) +
                    estado.charAt(7) + estado.charAt(4) + estado.charAt(5) + estado.charAt(6);
    }

    // C: Rotação horária dos 4 quadrados centrais.
    // Posições centrais (índices): 1, 2, 6, 5 (ordem no sentido horário)
    // Rotação: 1 <- 5, 5 <- 6, 6 <- 2, 2 <- 1(original)
    // [0] [1] [2] [3]
    // [4] [5] [6] [7]
    public static String transformarC(String estado) {
        char[] novoEstado = estado.toCharArray();
        char temp = novoEstado[1]; // Salva o valor da posição 1
        
        // 1 <- 5
        novoEstado[1] = novoEstado[5];
        // 5 <- 6
        novoEstado[5] = novoEstado[6];
        // 6 <- 2
        novoEstado[6] = novoEstado[2];
        // 2 <- temp (original 1)
        novoEstado[2] = temp;
        
        return new String(novoEstado);
    }

 
    public static void solve() {
        Scanner scanner = new Scanner(System.in);
        int[] alvoArray = new int[8];
        for (int i = 0; i < 8; i++) {
            alvoArray[i] = scanner.nextInt();
        }
        scanner.close();

        // Mapeia a entrada para a representação interna (01234567)
        String estadoAlvo = mapearAlvo(alvoArray);
        
        if (ESTADO_INICIAL.equals(estadoAlvo)) {
            System.out.println(0);
            System.out.println("");
            return;
        }

        Queue<String> fila = new LinkedList<>();
        // Mapa: chave=estado, valor=sequência mínima de movimentos
        Map<String, String> distancias = new HashMap<>();

        // Inicialização
        fila.add(ESTADO_INICIAL);
        distancias.put(ESTADO_INICIAL, "");

        while (!fila.isEmpty()) {
            String estadoAtual = fila.poll();
            String moves = distancias.get(estadoAtual);

            // Tenta as transformações na ordem 'A', 'B', 'C' (garante ordem lexicográfica)
            char[] operacoes = {'A', 'B', 'C'};

            for (char op : operacoes) {
                String proximoEstado = null;
                
                // Aplica a transformação
                if (op == 'A') {
                    proximoEstado = transformarA(estadoAtual);
                } else if (op == 'B') {
                    proximoEstado = transformarB(estadoAtual);
                } else if (op == 'C') {
                    proximoEstado = transformarC(estadoAtual);
                }

                if (!distancias.containsKey(proximoEstado)) {
                    String proximoMoves = moves + op;
                    
                    // Condição de paragem: atingiu o alvo.
                    if (proximoEstado.equals(estadoAlvo)) {
                        System.out.println(proximoMoves.length());
                        System.out.println(proximoMoves);
                        return;
                    }
                    
                    distancias.put(proximoEstado, proximoMoves);
                    fila.add(proximoEstado);
                }
            }
        }
    }

    public static void main(String[] args) {
        solve();
    }
}