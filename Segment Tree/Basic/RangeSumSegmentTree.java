package Basic;
public class RangeSumSegmentTree {

    private final long[] tree;
    private final int n;

    // 1. Build Segment Tree
    private void build(int[] arr, int node, int start, int end) {

        // Base case: Leaf node
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = start + (end - start) / 2;

        // Build left and right subtrees
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        // Merge children
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Constructor
    public RangeSumSegmentTree(int[] arr) {

        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        n = arr.length;
        tree = new long[4 * Math.max(1, n)];

        if (n > 0) {
            build(arr, 0, 0, n - 1);
        }
    }

    // 2. Point Update
    public void update(int index, int value) {

        checkIndex(index);

        update(0, 0, n - 1, index, value);
    }

    private void update(int node, int start, int end,
                        int index, int value) {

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

        // Recalculate parent
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // 3. Range Sum Query (inclusive)
    public long query(int left, int right) {

        checkRange(left, right);

        return query(0, 0, n - 1, left, right);
    }

    private long query(int node, int start, int end,
                       int l, int r) {

        // Case 1: No overlap
        if (r < start || l > end) {
            return 0;
        }

        // Case 2: Complete overlap
        if (l <= start && end <= r) {
            return tree[node];
        }

        // Case 3: Partial overlap
        int mid = start + (end - start) / 2;

        long leftSum = query(
                2 * node + 1, start, mid, l, r
        );

        long rightSum = query(
                2 * node + 2, mid + 1, end, l, r
        );

        return leftSum + rightSum;
    }

    // Validate index
    private void checkIndex(int index) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException(
                    "Invalid index: " + index
            );
        }
    }

    // Validate query range
    private void checkRange(int left, int right) {

        if (left < 0 || right >= n || left > right) {
            throw new IndexOutOfBoundsException(
                    "Invalid range: [" + left + ", " + right + "]"
            );
        }
    }

    // Print internal Segment Tree array
    public void printTree() {
        System.out.println("Segment Tree: "
                + java.util.Arrays.toString(tree));
    }

    // Main method
    public static void main(String[] args) {

        int[] nums = {1, 3, 5, 7, 9, 11};

        RangeSumSegmentTree segmentTree =
                new RangeSumSegmentTree(nums);

        System.out.println("Original Array: "
                + java.util.Arrays.toString(nums));

        System.out.println("\nInitial Queries:");

        System.out.println("Sum [1, 3]: "
                + segmentTree.query(1, 3)); // 15

        System.out.println("Sum [0, 5]: "
                + segmentTree.query(0, 5)); // 36

        System.out.println("Sum [2, 4]: "
                + segmentTree.query(2, 4)); // 21

        // Point update: nums[2] = 10
        System.out.println("\nUpdating index 2 to 10...");

        segmentTree.update(2, 10);

        System.out.println("Sum [1, 3]: "
                + segmentTree.query(1, 3)); // 20

        System.out.println("Sum [0, 5]: "
                + segmentTree.query(0, 5)); // 41

        System.out.println("Sum [2, 4]: "
                + segmentTree.query(2, 4)); // 26

        System.out.println("\nInternal Tree:");

        segmentTree.printTree();
    }
}
