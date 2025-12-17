import java.util.*;

public class contest3 {
    //Como não é por frequência e sim o ultimo a falar, pode ser LinkedList?? ou ArrayList ou circular linked list??
    // não deu certo nem com apoio do hashset, vou fazer com um linledhashset
    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        int n = scanner.nextInt();
        LinkedHashSet<String> teste2 = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            String amigo = scanner.next();
            teste2.remove(amigo);
            teste2.add(amigo);
        }
        // Como  não há addFirst agora tenho de inverter e ver se dá certo
        List<String> lista_resultado = new ArrayList<>(teste2);
        Collections.reverse(lista_resultado);
        for (String amigo : lista_resultado) {
            System.out.println(amigo);
        }
    }
}
