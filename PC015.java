import java.util.*;
import java.io.*;
// neste exercicio tive tive muito ajuda do copilot
public class PC015{
    static class Node {
        int max;
        int count;
        Node(int max, int count) {
            this.max = max;
            this.count = count;
        }
    }

    static class Tree {
        int n;
        Node[] tree;
        Tree(int[] arr) {
            n = arr.length;
            tree = new Node[4 * n];
            build(arr, 1, 0, n - 1);
        }
        private Node combine(Node a, Node b) {
            if (a == null) return b;
            if (b == null) return a;
            if (a.max > b.max) return a;
            if (b.max > a.max) return b;
            return new Node(a.max, a.count + b.count);
        }

        private void build(int[] arr, int node, int l, int r) {
            if (l == r) {
                tree[node] = new Node(arr[l], 1);
                return;
            }
            int mid = (l + r) / 2;
            build(arr, node * 2, l, mid);
            build(arr, node * 2 + 1, mid + 1, r);
            tree[node] = combine(tree[node * 2], tree[node * 2 + 1]);
        }

        private Node query(int node, int l, int r, int ql, int qr) {
            if (qr < l || ql > r) return null; 
            if (ql <= l && r <= qr) return tree[node];
            int mid = (l + r) / 2;
            Node left = query(node * 2, l, mid, ql, qr);
            Node right = query(node * 2 + 1, mid + 1, r, ql, qr);
            return combine(left, right);
        }

        Node query(int l, int r) {
            return query(1, 0, n - 1, l, r);
        }
    }
    public static void main(String[] args) throws IOException {
        FastReader in = new FastReader();
        StringBuilder string_build = new StringBuilder();
        int n = in.nextInt();
        int q = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = in.nextInt();
        }

        Tree st = new Tree(arr);

        for (int i = 0; i < q; i++) {
            int l = in.nextInt() - 1;
            int r = in.nextInt() - 1;
            Node res = st.query(l, r);
            string_build.append(res.max).append(" ").append(res.count).append("\n");
        }
        System.out.print(string_build.toString());
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;
        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }
        String next() throws IOException {
            while (st == null || !st.hasMoreElements()){
                st = new StringTokenizer(br.readLine());
            }
            return st.nextToken();
        }
        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}
