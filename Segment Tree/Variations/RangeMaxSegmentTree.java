package Variations;

import java.util.Arrays;

public class RangeMaxSegmentTree {

    private final long[] tree;
    private final int n;

    // constructor
    public RangeMaxSegmentTree(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        n = arr.length;
        tree = new long[4 * n];

        if (n > 0) {
            build(arr, 0, 0, n - 1);
        }
    }

    // 1. Build Segment Tree
    private void build(int[] arr, int node, int start, int end) {
        // Base Case : Leaf Node
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = start + (end - start) / 2;

        // Build left and right subtrees
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        // Merge children (Minimum)
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // 2. Point Update
    public void update(int index, int value) {
        // Validate index
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        update(0, 0, n - 1, index, value);
    }

    private void update(int node, int start, int end, int index, int value) {
        // Reach the leaf node
        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = start + (end - start) / 2;

        // Find the child containing the index
        if (index <= mid) {
            update(2 * node + 1, start, mid, index, value);
        } else {
            update(2 * node + 2, mid + 1, end, index, value);
        }

        // Recalculate parent (Minimum)
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    // 3. Range Minimum Query (inclusive)
    public long query(int left, int right) {
        // Validate query range
        if (left < 0 || right >= n || left > right) {
            throw new IndexOutOfBoundsException("Invalid range: [" + left + ", " + right + "]");
        }

        return query(0, 0, n - 1, left, right);
    }

    private long query(int node, int start, int end, int l, int r) {
        // Case 1: No overlap
        if (r < start || l > end) {
            return Long.MIN_VALUE;
        }

        // Case 2: Complete overlap
        if (l <= start && end <= r) {
            return tree[node];
        }

        // Case 3: Partial overlap
        int mid = start + (end - start) / 2;
        long leftMax = query(2 * node + 1, start, mid, l, r);
        long rightMax = query(2 * node + 2, mid + 1, end, l, r);

        return Math.max(leftMax, rightMax);
    }

    // Print internal Segment Tree array
    public void printTree() {
        System.out.println("Segment Tree: " + Arrays.toString(tree));
    }
    

    public static void main(String[] args) {
        int[] nums = { 1, 3, 5, 7, 9, 11 };

        RangeMaxSegmentTree segmentTree = new RangeMaxSegmentTree(nums);

        System.out.println("Original Array: " + java.util.Arrays.toString(nums));

        System.out.println("\nInitial Queries:");
        System.out.println("Max [1, 3]: " + segmentTree.query(1, 3)); // 7
        System.out.println("Max [0, 5]: " + segmentTree.query(0, 5)); // 11
        System.out.println("Max [2, 4]: " + segmentTree.query(2, 4)); // 9

        System.out.println("\nUpdating index 2 to 10...");
        segmentTree.update(2, 10);

        System.out.println("\nQueries After Update:");
        System.out.println("Max [1, 3]: " + segmentTree.query(1, 3)); // 10
        System.out.println("Max [0, 5]: " + segmentTree.query(0, 5)); // 11
        System.out.println("Max [2, 4]: " + segmentTree.query(2, 4)); // 10

        System.out.println("\nInternal Tree:");
        segmentTree.printTree();
    }
}
