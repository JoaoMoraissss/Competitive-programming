import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class PC040{

    // Classe auxiliar para armazenar coordenadas da célula e o tempo
    static class Celula {
        int r, c, tempo;

        public Celula(int r, int c, int tempo) {
            this.r = r;
            this.c = c;
            this.tempo = tempo;
        }
    }
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int R = scanner.nextInt(); // Número de linhas
        int C = scanner.nextInt(); // Número de colunas
        scanner.nextLine(); // Consome o resto da linha

        // Inicialização das estruturas de dados
        char[][] grelha = new char[R][C];
        // minTempo[r][c] armazena o tempo mínimo para a nuvem atingir a célula (r, c)
        int[][] minTempo = new int[R][C]; 
        
        // Fila para o BFS, inicialmente preenchida com todas as células de nuvem
        Queue<Celula> fila = new LinkedList<>();
        
        // Lista para armazenar as coordenadas de todos os aeroportos
        List<Celula> aeroportos = new ArrayList<>();

        // Leitura do mapa e inicialização dos tempos
        // O valor -1 em minTempo[i][j] significa "não visitado"
        for (int i = 0; i < R; i++) {
            String linha = scanner.nextLine();
            for (int j = 0; j < C; j++) {
                grelha[i][j] = linha.charAt(j);
                minTempo[i][j] = -1; // Inicializa como não visitado
                
                if (grelha[i][j] == '#') {
                    // Célula de nuvem inicial: tempo 0
                    minTempo[i][j] = 0;
                    fila.add(new Celula(i, j, 0));
                } else if (grelha[i][j] == 'A') {
                    aeroportos.add(new Celula(i, j, 0)); 
                }
            }
        }
        
        scanner.close(); 


        // O BFS processa as células camada por camada, o que corresponde ao tempo (distância)
        // a partir do conjunto inicial de nuvens.
        while (!fila.isEmpty()) {
            Celula atual = fila.poll();
            int r = atual.r;
            int c = atual.c;
            int tempoAtual = atual.tempo;

            // Verifica os 4 vizinhos (Cima, Baixo, Esquerda, Direita)
            for (int i = 0; i < 4; i++) {
                int nr = r + DR[i];
                int nc = c + DC[i];

                // 1. Verifica os limites: (nr, nc) deve estar dentro da grelha
                if (nr >= 0 && nr < R && nc >= 0 && nc < C) {
                    // 2. Verifica se a célula ainda não foi visitada (minTempo[nr][nc] == -1)
                    if (minTempo[nr][nc] == -1) {
                        // O tempo para alcançar esta nova célula é o tempo da célula atual + 1
                        int novoTempo = tempoAtual + 1;
                        minTempo[nr][nc] = novoTempo;
                        // Adiciona a nova célula à fila para explorar os seus vizinhos
                        fila.add(new Celula(nr, nc, novoTempo));
                    }
                }
            }
        }

        // t1: tempo mínimo até o *primeiro* aeroporto ser coberto
        // t2: tempo máximo até *todos* os aeroportos serem cobertos
        List<Integer> temposAeroportos = new ArrayList<>();

        // Recolhe o tempo que a nuvem leva para chegar a cada aeroporto
        for (Celula aeroporto : aeroportos) {
            int r = aeroporto.r;
            int c = aeroporto.c;
            // O array minTempo agora contém o tempo mínimo (distância de Manhattan) para
            // a nuvem atingir cada célula (r, c)
            temposAeroportos.add(minTempo[r][c]);
        }
        
        int t1 = Collections.min(temposAeroportos);
        int t2 = Collections.max(temposAeroportos);

        // Saída do resultado
        System.out.println(t1 + " " + t2);
    }
}

//Complexidade de Tempo: O(R * C)**