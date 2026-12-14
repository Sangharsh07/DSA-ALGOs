package Variations;

import java.util.Arrays;

public class RangeGCDSegmentTree {
    private long[] tree;
    private int n;

    // constructors
    public RangeGCDSegmentTree(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        n = arr.length;
        tree = new long[4 * n];

        if (n > 0) {
            build(arr, 0, 0, n - 1);
        }
    }

    // 1. Builder Method
    private void build(int[] arr, int node, int start, int end) {
        // base case
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = start + (end - start) / 2;

        // Build Left & Right tree
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = gcd(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // GCD Calculator
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 2. Range GCD Finder
    public long query(int left, int right) {

        // Validate Range
        if (left < 0 || right >= n || left > right) {
            throw new IndexOutOfBoundsException("Invalid range: [" + left + ", " + right + "]");
        }

        return query(0, 0, n - 1, left, right);
    }

    private long query(int node, int start, int end, int l, int r) {
        // No Overlap
        if (r < start || end < l) {
            return 0;
        }

        // Complete Overlap
        if (l <= start && end <= r) {
            return tree[node];
        }

        int mid = start + (end - start) / 2;
        long leftGcd = query(2 * node + 1, start, mid, l, r);
        long rightGcd = query(2 * node + 2, mid + 1, end, l, r);

        return gcd(leftGcd, rightGcd);
    }

    // 3. Update Operation
    public void update(int index, int val) {
        // Validate index
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        update(0, 0, n - 1, index, val);
    }

    private void update(int node, int start, int end, int index, int val) {

        if (start == end) {
            tree[node] = val;
            return;
        }

        int mid = start + (end - start) / 2;

        if (index <= mid) {
            update(2 * node + 1, 0, mid, index, val);
        } else {
            update(2 * node + 2, mid + 1, end, index, val);
        }

        tree[node] = gcd(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // Print internal Segment Tree array
    public void printTree() {
        System.out.println("Segment Tree: " + Arrays.toString(tree));
    }

    public static void main(String[] args) {
        int[] nums = { 12, 18, 24, 30, 36, 48 };

        RangeGCDSegmentTree segmentTree = new RangeGCDSegmentTree(nums);

        System.out.println("Original Array: " + java.util.Arrays.toString(nums));

        System.out.println("\nInitial Queries:");
        System.out.println("GCD [0, 2]: " + segmentTree.query(0, 2)); // 6
        System.out.println("GCD [1, 3]: " + segmentTree.query(1, 3)); // 6
        System.out.println("GCD [0, 5]: " + segmentTree.query(0, 5)); // 6
        System.out.println("GCD [2, 4]: " + segmentTree.query(2, 4)); // 6

        System.out.println("\nUpdating index 2 to 15...");
        segmentTree.update(2, 15);

        System.out.println("\nQueries After Update:");
        System.out.println("GCD [0, 2]: " + segmentTree.query(0, 2)); // 3
        System.out.println("GCD [1, 3]: " + segmentTree.query(1, 3)); // 3
        System.out.println("GCD [0, 5]: " + segmentTree.query(0, 5)); // 3

        System.out.println("\nInternal Tree:");
        segmentTree.printTree();
    }
}
