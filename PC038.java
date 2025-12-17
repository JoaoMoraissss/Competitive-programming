import java.util.*;
public class PC038 {

    // Vou precisar destas variáveis globais para o DFS não ter de levar argumentos extra
    static int H, W;
    static char[][] map;
    static boolean[][] visited;
    
    // As direções para andar na matriz (Cima, Baixo, Esquerda, Direita)
    // É mais limpo fazer assim do que 4 ifs gigantes
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    // Uma classe simples para ajudar a ordenar o resultado no fim
    static class Language implements Comparable<Language> {
        char name;
        int count;

        public Language(char name, int count) {
            this.name = name;
            this.count = count;
        }

        // Aqui defino a regra de ordenação pedida no enunciado
        @Override
        public int compareTo(Language other) {
            // 1. Primeiro critério: quantidade de estados (decrescente)
            if (this.count != other.count) {
                return other.count - this.count; 
            }
            // 2. Segundo critério: ordem alfabética (crescente)
            return this.name - other.name;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Leio o número de casos de teste
        if (sc.hasNext()) {
            int numTestCases = sc.nextInt();

            for (int t = 1; t <= numTestCases; t++) {
                H = sc.nextInt();
                W = sc.nextInt();

                map = new char[H][W];
                visited = new boolean[H][W];

                // Leitura do mapa
                for (int i = 0; i < H; i++) {
                    String line = sc.next();
                    map[i] = line.toCharArray();
                }

                // Vou usar um mapa para contar quantos estados tem cada letra
                // Podia ser um array int[26], mas HashMap é prático
                Map<Character, Integer> counts = new HashMap<>();

                // Agora percorro a grelha toda à procura de novas "manchas" (estados)
                for (int i = 0; i < H; i++) {
                    for (int j = 0; j < W; j++) {
                        // Se ainda não visitei esta célula, encontrei um novo estado!
                        if (!visited[i][j]) {
                            char currentLang = map[i][j];
                            
                            // Adiciono +1 na contagem desta língua
                            counts.put(currentLang, counts.getOrDefault(currentLang, 0) + 1);
                            
                            // Lanço o flood fill (DFS) para marcar o estado todo como visitado
                            dfs(i, j, currentLang); 
                        }
                    }
                }

                // Agora preciso passar os dados para uma lista para conseguir ordenar
                List<Language> results = new ArrayList<>();
                for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
                    results.add(new Language(entry.getKey(), entry.getValue()));
                }

                // Ordeno usando a lógica que defini na classe Language
                Collections.sort(results);

                // Imprimo a saída no formato pedido
                System.out.println("World #" + t);
                for (Language lang : results) {
                    System.out.println(lang.name + ": " + lang.count);
                }
            }
        }
        sc.close();
    }

    // O meu método de Flood Fill recursivo
    static void dfs(int r, int c, char targetChar) {
        // Marco a célula atual como visitada para não voltar aqui
        visited[r][c] = true;

        // Tento ir nas 4 direções
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];

            // Verifico se estou dentro dos limites da matriz
            if (nr >= 0 && nr < H && nc >= 0 && nc < W) {
                // Só continuo o flood fill se não for visitado E for a mesma letra
                if (!visited[nr][nc] && map[nr][nc] == targetChar) {
                    dfs(nr, nc, targetChar);
                }
            }
        }
    }
} 
// compelxidade temporal O(H×W)
