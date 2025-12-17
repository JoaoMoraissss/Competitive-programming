import java.util.*;
import java.io.*;

public class PC045 {

    static class Aresta {
        int destino;
        int velocidade;

        public Aresta(int destino, int velocidade) {
            this.destino = destino;
            this.velocidade = velocidade;
        }
    }

    static class Estado implements Comparable<Estado> {
        int no;
        int kUsados;
        int minVelocidade;

        public Estado(int no, int kUsados, int minVelocidade) {
            this.no = no;
            this.kUsados = kUsados;
            this.minVelocidade = minVelocidade;
        }

        @Override
        public int compareTo(Estado o) {
            // Ordem decrescente para termos a maior velocidade primeiro (Max-Heap)
            return o.minVelocidade - this.minVelocidade;
        }
    }

    // Adicionamos esta anotação para suprimir o aviso sobre o array de genéricos
    @SuppressWarnings("unchecked") 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        if (!in.hasNext()) return;

        int N = in.nextInt(); 
        int E = in.nextInt(); 

        // O aviso acontecia aqui. Agora está suprimido pela anotação acima.
        ArrayList<Aresta>[] grafo = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            grafo[i] = new ArrayList<>();
        }

        for (int i = 0; i < E; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            int vel = in.nextInt();
            grafo[u].add(new Aresta(v, vel));
            grafo[v].add(new Aresta(u, vel));
        }

        int K = in.nextInt(); 

        // bestPath[u][k]
        int[][] bestPath = new int[N][K + 1];
        for(int i=0; i<N; i++) Arrays.fill(bestPath[i], -1);

        PriorityQueue<Estado> pq = new PriorityQueue<>();
        
        // Estado inicial: nó 0, 0 renovações, velocidade infinita (nenhum gargalo ainda)
        bestPath[0][0] = Integer.MAX_VALUE;
        pq.add(new Estado(0, 0, Integer.MAX_VALUE));

        int resultadoFinal = 0;

        while (!pq.isEmpty()) {
            Estado atual = pq.poll();
            int u = atual.no;
            int k = atual.kUsados;
            int velAtual = atual.minVelocidade;

            if (velAtual < bestPath[u][k]) continue;
            
            // Se chegamos ao destino, registamos o possível resultado
            if (u == N - 1) {
                resultadoFinal = Math.max(resultadoFinal, velAtual);
                // Não damos 'break' ou 'continue' agressivo porque queremos garantir
                // que exploramos todas as possibilidades ótimas
            }

            for (Aresta vizinho : grafo[u]) {
                int v = vizinho.destino;
                int pesoBase = vizinho.velocidade;

                // 1. Sem renovar
                int novaVel = Math.min(velAtual, pesoBase);
                if (novaVel > bestPath[v][k]) {
                    bestPath[v][k] = novaVel;
                    pq.add(new Estado(v, k, novaVel));
                }

                // 2. Com renovação (se possível)
                if (k < K) {
                    int novaVelRenovada = Math.min(velAtual, pesoBase * 2);
                    if (novaVelRenovada > bestPath[v][k + 1]) {
                        bestPath[v][k + 1] = novaVelRenovada;
                        pq.add(new Estado(v, k + 1, novaVelRenovada));
                    }
                }
            }
        }

        // Verifica o melhor resultado entre todos os K possíveis no nó final
        int maxVelocidade = 0;
        for (int k = 0; k <= K; k++) {
            maxVelocidade = Math.max(maxVelocidade, bestPath[N - 1][k]);
        }

        System.out.println(maxVelocidade);
    }
}
/*
 * COMPLEXIDADE:
 * Tempo: O(K * E * log(K * N))
 * Espaço: O(N * K)
 */