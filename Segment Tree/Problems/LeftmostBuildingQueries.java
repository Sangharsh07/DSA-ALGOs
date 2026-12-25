//2940. Find Building Where Alice and Bob Can Meet
// https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/description/

class SegmentTree {
    int[] tree;
    int n;

    public SegmentTree(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        buildTree(nums, 0, 0, n - 1);
    }

    private void buildTree(int[] nums, int node, int start, int end) {
        if (start == end) {
            tree[node] = start;
            return;
        }

        int mid = start + (end - start) / 2;

        // Build left child, then right child
        buildTree(nums, 2 * node + 1, start, mid);
        buildTree(nums, 2 * node + 2, mid + 1, end);

        int leftIndex = tree[2 * node + 1];
        int rightIndex = tree[2 * node + 2];

        tree[node] = (nums[leftIndex] >= nums[rightIndex]) ? leftIndex : rightIndex;
    }

    public int query(int[] nums, int left, int e) {
        if (left >= n) {
            return -1;
        }
        return query(nums, 0, 0, n - 1, left, n - 1, e);
    }

    private int query(int[] nums, int node, int start, int end, int left, int right, int e) {
        // Out of range, or no building in this segment is strictly taller than e
        if (left > end || right < start || nums[tree[node]] <= e) {
            return -1;
        }

        // Single building that satisfies nums[start] > e
        if (start == end) {
            return start;
        }

        int mid = start + (end - start) / 2;

        // Always try the left half first to get the leftmost valid index
        int leftAns = query(nums, 2 * node + 1, start, mid, left, right, e);
        if (leftAns != -1) {
            return leftAns;
        }

        return query(nums, 2 * node + 2, mid + 1, end, left, right, e);
    }
}

class LeftmostBuildingQueries {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        SegmentTree tree = new SegmentTree(heights);
        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int l = Math.min(queries[i][0], queries[i][1]);
            int r = Math.max(queries[i][0], queries[i][1]);

            if (l == r || heights[r] > heights[l]) {
                ans[i] = r;
            } else {
                ans[i] = tree.query(heights, r + 1, heights[l]);
            }
        }
        return ans;
    }
}
