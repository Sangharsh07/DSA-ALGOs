package Variations;

import java.util.Arrays;

public class RangeXORSegmentTree {

    private final long[] tree;
    private final int n;

    // Constructor
    public RangeXORSegmentTree(int[] arr) {

        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        n = arr.length;
        tree = new long[4 * Math.max(1, n)]; // Here we handle the arr.length == 0 case.

        if (n > 0) {
            build(arr, 0, 0, n - 1);
        }
    }

    // 1. Build Segment Tree
    private void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = start + (end - start) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = tree[2 * node + 1] ^ tree[2 * node + 2];
    }

    // 2. Range XOR Query
    public long query(int left, int right) {

        if (left < 0 || right >= n || left > right) {
            throw new IndexOutOfBoundsException(
                    "Invalid range: [" + left + ", " + right + "]");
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

        long leftXor = query(2 * node + 1, start, mid, l, r);
        long rightXor = query(2 * node + 2, mid + 1, end, l, r);

        return leftXor ^ rightXor;
    }

    // 3. Point Update
    public void update(int index, int val) {

        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index);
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
            update(2 * node + 1, start, mid, index, val);
        } else {
            update(2 * node + 2, mid + 1, end, index, val);
        }

        tree[node] = tree[2 * node + 1] ^ tree[2 * node + 2];
    }

    // 4. Print Internal Segment Tree
    public void printTree() {
        System.out.println("Segment Tree: " + Arrays.toString(tree));
    }

    // Main Method
    public static void main(String[] args) {

        int[] nums = { 12, 18, 24, 30, 36, 48 };

        RangeXORSegmentTree segmentTree = new RangeXORSegmentTree(nums);

        System.out.println("Original Array: " + Arrays.toString(nums));

        System.out.println("\nInitial Queries:");
        System.out.println("XOR [0, 2]: " + segmentTree.query(0, 2));
        System.out.println("XOR [1, 3]: " + segmentTree.query(1, 3));
        System.out.println("XOR [0, 5]: " + segmentTree.query(0, 5));
        System.out.println("XOR [2, 4]: " + segmentTree.query(2, 4));

        System.out.println("\nUpdating index 2 to 15...");
        segmentTree.update(2, 15);

        System.out.println("\nQueries After Update:");
        System.out.println("XOR [0, 2]: " + segmentTree.query(0, 2));
        System.out.println("XOR [1, 3]: " + segmentTree.query(1, 3));
        System.out.println("XOR [0, 5]: " + segmentTree.query(0, 5));

        System.out.println("\nInternal Tree:");
        segmentTree.printTree();
    }
}
