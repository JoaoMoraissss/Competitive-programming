import java.util.*;

public class PC039 {


    // Mudei de array [] para List<List<>> para não ter warnings do compilador.
    // adj.get(i) devolve a lista de letras que vêm DEPOIS da letra 'i'.
    static List<List<Integer>> adj;
    
    // Arrays auxiliares para o DFS e para saber que letras existem no input
    static boolean[] visited;
    static boolean[] exists; 
    
    // A stack é essencial para o Topological Sort: guarda a ordem inversa
    static Stack<Integer> topoOrder; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Verifico se há input para ler
        if (sc.hasNext()) {
            int numWords = sc.nextInt();
            
            // Guardo todas as palavras num array para as poder comparar aos pares
            String[] words = new String[numWords];
            for (int i = 0; i < numWords; i++) {
                words[i] = sc.next();
            }

            // Como mudei para List<List>, tenho de inicializar o "esqueleto" primeiro
            adj = new ArrayList<>();
            for (int i = 0; i < 26; i++) {
                adj.add(new ArrayList<>()); // Crio uma lista vazia para cada letra A-Z
            }
            
            visited = new boolean[26];
            exists = new boolean[26];
            topoOrder = new Stack<>();

            // 1. Marcar quais letras realmente aparecem no problema
            // Isto evita que eu tente ordenar letras que nem sequer existem (tipo 'Q' ou 'Z' se não aparecerem)
            for (String w : words) {
                for (char c : w.toCharArray()) {
                    exists[c - 'A'] = true;
                }
            }

            // 2. Construção do Grafo (A parte lógica principal)
            // Comparo a palavra atual (i) com a próxima (i+1) para descobrir a regra de precedência
            for (int i = 0; i < numWords - 1; i++) {
                String w1 = words[i];
                String w2 = words[i + 1];
                
                // Só consigo comparar até ao tamanho da menor palavra
                int len = Math.min(w1.length(), w2.length());
                for (int k = 0; k < len; k++) {
                    char c1 = w1.charAt(k);
                    char c2 = w2.charAt(k);
                    
                    // Encontrei a primeira letra diferente!
                    if (c1 != c2) {
                        // Se c1 aparece antes de c2 nas palavras ordenadas,
                        // então no alfabeto alienígena c1 vem antes de c2.
                        // Crio uma aresta: c1 -> c2
                        
                        // NOTA: Uso .get() porque agora é uma Lista de Listas
                        adj.get(c1 - 'A').add(c2 - 'A');
                        
                        // Break fundamental: o resto das letras da palavra não define a ordem
                        break;
                    }
                }
            }

            // 3. Topological Sort (Ordenação Topológica)
            // Percorro o alfabeto (0..25). Se a letra existe e não foi visitada, lanço o DFS.
            for (int i = 0; i < 26; i++) {
                if (exists[i] && !visited[i]) {
                    dfs(i);
                }
            }

            // 4. Imprimir o resultado
            // A stack tem os elementos na ordem inversa de finalização do DFS,
            // que corresponde exatamente à ordem topológica correta.
            StringBuilder sb = new StringBuilder();
            while (!topoOrder.isEmpty()) {
                // Converto de volta de int (0..25) para char ('A'..'Z')
                sb.append((char)('A' + topoOrder.pop()));
            }
            System.out.println(sb.toString());
        }
        
        sc.close();
    }

    static void dfs(int u) {
        visited[u] = true;

        // Vou a todos os vizinhos (filhos) deste nó
        // Uso adj.get(u) em vez de adj[u]
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(v);
            }
        }

        // Truque do Topological Sort:
        // Só adiciono o nó à stack DEPOIS de visitar todos os seus descendentes.
        // Assim garanto que quem depende de mim fica depois de mim na stack (antes no pop).
        topoOrder.push(u);
    }
}

/*
 * COMPLEXIDADE:
 * * Temporal: O(N * L)
 * - N é o número de palavras
 * - L é o comprimento máximo das palavras
 * - A construção do grafo domina o tempo, pois percorremos as palavras caractere a caractere.
 * - O DFS é desprezável (O(V+E)) porque V e E são muito pequenos (max 26 letras).
 * * Espacial: O(1) (considerando o alfabeto fixo)
 * - O grafo tem no máximo 26 nós e 26^2 arestas.
 * - O espaço é constante independentemente do número de palavras N.
 */