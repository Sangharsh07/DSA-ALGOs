package Problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


//CodeForces : The Brega Game
//https://codeforces.com/gym/106667/problem/J
public class TheBregaGame{
    static int[] arr;
    static int[] tree;
    static int n;

    // Build Segment Tree
    static void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = start;
            return;
        }

        int mid = start + (end - start) / 2;

        build(2 * node + 1, start, mid);
        build(2 * node + 2, mid + 1, end);

        tree[node] = getMaxIndex(
            tree[2 * node + 1],
            tree[2 * node + 2]
        );
    }

    // Return index of maximum element
    static int getMaxIndex(int i, int j) {

        if (i == -1) return j;
        if (j == -1) return i;

        return arr[i] > arr[j] ? i : j;
    }

    // Range Maximum Index Query
    static int query(int node, int start, int end,
                     int l, int r) {

        // No overlap
        if (start > r || end < l) {
            return -1;
        }

        // Complete overlap
        if (start >= l && end <= r) {
            return tree[node];
        }

        // Partial overlap
        int mid = start + (end - start) / 2;

        int leftIndex = query(
            2 * node + 1, start, mid, l, r
        );

        int rightIndex = query(
            2 * node + 2, mid + 1, end, l, r
        );

        return getMaxIndex(leftIndex, rightIndex);
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        arr = new int[n];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        tree = new int[4 * n];

        build(0, 0, n - 1);

        StringBuilder sb = new StringBuilder();

        while (q-- > 0) {

            st = new StringTokenizer(br.readLine());

            int l = Integer.parseInt(st.nextToken()) - 1;
            int r = Integer.parseInt(st.nextToken()) - 1;

            // Find maximum element index
            int p = query(0, 0, n - 1, l, r);

            // Winner determination
            if (p == l || p == r) {

                sb.append("Adilson\n");

            } else {

                int leftCount = p - l;
                int rightCount = r - p;

                int moves = leftCount + rightCount;

                if (moves % 2 == 0) {
                    sb.append("Reginaldo\n");
                } else {
                    sb.append("Adilson\n");
                }
            }
        }

        System.out.print(sb);
    }
}
