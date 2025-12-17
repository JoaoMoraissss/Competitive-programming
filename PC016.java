import java.util.*;

public class PC016 {
    static int[] segTree;

    static void build(int[] arr, int node, int l, int r) {
        if (l == r) segTree[node] = arr[l];
        else {
            int mid = (l + r) / 2;
            build(arr, node * 2, l, mid);
            build(arr, node * 2 + 1, mid + 1, r);
            segTree[node] = Math.max(segTree[node * 2], segTree[node * 2 + 1]);
        }
    }

    static int query(int node, int l, int r, int ql, int qr) {
        if (qr < l || ql > r) return 0;
        if (ql <= l && r <= qr) return segTree[node];
        int mid = (l + r) / 2;
        return Math.max(
            query(node * 2, l, mid, ql, qr),
            query(node * 2 + 1, mid + 1, r, ql, qr)
        );
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt(), q = scanner.nextInt();
        int[] a = new int[n + 1];
        for (int i = 1; i <= n; i++) a[i] = scanner.nextInt();

        int[] left = new int[n + 1], right = new int[n + 1], freq = new int[n + 1];
        int start = 1;
        for (int i = 1; i <= n; i++) {
            if (i == n || a[i] != a[i + 1]) {
                for (int j = start; j <= i; j++) {
                    left[j] = start;
                    right[j] = i;
                    freq[j] = i - start + 1;
                }
                start = i + 1;
            }
        }

        // criar lista com tamanho dos blocos
        ArrayList<Integer> blockFreq = new ArrayList<>();
        ArrayList<Integer> blockStart = new ArrayList<>();
        for (int i = 1; i <= n; ) {
            int j = right[i];
            blockFreq.add(j - i + 1);
            blockStart.add(i);
            i = j + 1;
        }

        int m = blockFreq.size();
        int[] arr = new int[m];
        for (int i = 0; i < m; i++) arr[i] = blockFreq.get(i);

        segTree = new int[4 * m];
        build(arr, 1, 0, m - 1);

        // Achar o índice do bloco a partir da posição original
        int[] posToBlock = new int[n + 1];
        for (int b = 0; b < m; b++) {
            int lBlock = blockStart.get(b);
            int rBlock = lBlock + arr[b] - 1;
            for (int i = lBlock; i <= rBlock; i++) posToBlock[i] = b;
        }

        StringBuilder out = new StringBuilder();

        while (q-- > 0) {
            int l = scanner.nextInt(), r = scanner.nextInt();

            if (a[l] == a[r]) {
                out.append(r - l + 1).append("\n");
                continue;
            }

            int leftPart = right[l] - l + 1;
            int rightPart = r - left[r] + 1;

            int leftBlock = posToBlock[right[l]] + 1;
            int rightBlock = posToBlock[left[r]] - 1;

            int middlePart = 0;
            if (leftBlock <= rightBlock)
                middlePart = query(1, 0, m - 1, leftBlock, rightBlock);

            int ans = Math.max(leftPart, Math.max(rightPart, middlePart));
            out.append(ans).append("\n");
        }

        System.out.print(out);
    }
}