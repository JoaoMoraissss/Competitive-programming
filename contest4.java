// Example solution for CSES: Dynamic Range Sum Queries
// Pedro Ribeiro (DCC/FCUP)
// O((n+num_queries) log n) using segment trees (with arrays)
// tentativa baseada no documento fornecido pelo professor
import java.util.*;

public class contest4 {

    static final int MAX = 200_005;
    static final int MAX_ST = MAX * 4;

    static class Node {
        int pref, suff, best, len;
        Node() {}
        Node(int pref, int suff, int best, int len) {
            this.pref = pref;
            this.suff = suff;
            this.best = best;
            this.len = len;
        }
    }

    static Node[] segmentTree = new Node[MAX_ST];
    static int[] A = new int[MAX];
    static int n;

    // funçao nova para verificar se o numero contem 42
    static boolean encontrei42(int x) {
        String s = Integer.toString(x);
        return s.contains("42");
    }

    static Node merge(Node L, Node R) {
        if (L.len == 0) return R;
        if (R.len == 0) return L;

        Node res = new Node();
        res.len = L.len + R.len;
        res.pref = (L.pref == L.len) ? L.len + R.pref : L.pref;
        res.suff = (R.suff == R.len) ? R.len + L.suff : R.suff;
        res.best = Math.max(Math.max(L.best, R.best), L.suff + R.pref);
        return res;
    }

   // Build initial segtree from vector v
    static void build(int pos, int start, int end) {
        if (start == end) {
            segmentTree[pos] = new Node(A[start], A[start], A[start], 1);
        } else {
            int middle = (start + end) / 2;
            build(pos * 2, start, middle);
            build(pos * 2 + 1, middle + 1, end);
            segmentTree[pos] = merge(segmentTree[pos * 2], segmentTree[pos * 2 + 1]);
        }
    }

    // Update node n to value v
    static void update(int pos, int start, int end, int n, int v) {
        if (start > n || end < n) return;
        if (start == end) {
            segmentTree[pos] = new Node(v, v, v, 1);
        } else {
            int middle = (start + end) / 2;
            update(pos * 2, start, middle, n, v);
            update(pos * 2 + 1, middle + 1, end, n, v);
            segmentTree[pos] = merge(segmentTree[pos * 2], segmentTree[pos * 2 + 1]);
        }
    }

    // Make a query of interval [a,b]
    static Node query(int pos, int start, int end, int a, int b) {
        if (end < a || start > b) return new Node(0, 0, 0, 0);
        if (a <= start && end <= b) return segmentTree[pos];

        int middle = (start + end) / 2;
        Node L = query(pos * 2, start, middle, a, b);
        Node R = query(pos * 2 + 1, middle + 1, end, a, b);
        return merge(L, R);
    }


    //começa o trabalho aqui
    public static void main(String[] args) {
        FastScanner scanner = new FastScanner(System.in);
        n = scanner.nextInt();
        int num_queries = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            int x = scanner.nextInt();
            if (encontrei42(x)) {
                A[i] = 1;
            } else {
                A[i] = 0;
            }
        }

        build(1, 1, n);
        for (int i = 0; i < num_queries; i++) {
            int op = scanner.nextInt();
            if (op == 1) {
                int pos = scanner.nextInt();
                int val = scanner.nextInt();
                if (encontrei42(val)) {
                    update(1, 1, n, pos, 1);
                } else {
                    update(1, 1, n, pos, 0);
                }
            } else {
                int l = scanner.nextInt();
                int r = scanner.nextInt();
                Node res = query(1, 1, n, l, r);
                System.out.println(res.best);
            }
        }
    }
}