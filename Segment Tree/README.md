# Range Sum Segment Tree – Java

A beginner-friendly implementation of a **Segment Tree** in Java supporting efficient range sum queries and point updates.

This implementation uses an array-based recursive Segment Tree with 0-based indexing.

## 📚 Table of Contents

1. [Introduction](#introduction)
2. [Why Segment Tree?](#why-segment-tree)
3. [Operations](#operations)
4. [Tree Representation](#tree-representation)
5. [Query Logic](#query-logic)
6. [Update Logic](#update-logic)
7. [Complexity Analysis](#complexity-analysis)
8. [Important Formulas](#important-formulas)
9. [Common Mistakes](#common-mistakes)
10. [Practice Problems](#practice-problems)

## 1. Introduction

A Segment Tree is a binary tree data structure used to efficiently perform range queries and updates on an array.

It divides an array into smaller segments and stores information about each segment in a tree.

For this implementation, every node stores the sum of its corresponding segment.

**Supported operations:**

- Build Segment Tree
- Point Update
- Range Sum Query

## 2. Why Segment Tree?

Consider an array:

`[1, 3, 5, 7, 9, 11]`

Suppose we frequently need to:
- Calculate the sum between two indices.
- Update an element at a particular index.
- Calculate another range sum after updating.

### Without Segment Tree

| Operation | Time Complexity |
|---|---|
| Range Sum Query | O(n) |
| Point Update | O(1) |

### With Segment Tree

| Operation | Time Complexity |
|---|---|
| Build | O(n) |
| Range Sum Query | O(log n) |
| Point Update | O(log n) |

Segment Tree is useful when we have frequent range queries and updates.

## 3. Operations

### A. Build

Build the tree recursively.

- If `start == end`, we reached a leaf.
- Store the corresponding array element.
- Otherwise, divide the segment into two halves.
- Recursively build left and right children.
- Merge their results.

### B. Point Update

Update a particular index.

- Find the leaf representing the required index.
- Change its value.
- Recalculate all ancestor nodes.

### C. Range Sum Query

Calculate the sum within an inclusive range `[left, right]`.

There are three possible cases:

**1. No Overlap**

The current segment is outside the query range.

Return `0`.

**2. Complete Overlap**

The current segment is completely inside the query range.

Return `tree[node]`.

**3. Partial Overlap**

The current segment partially overlaps the query range.

Recursively query both children and add their results.

## 4. Tree Representation

This implementation uses an array to represent the binary tree.

For 0-based indexing:

| Node | Formula |
|---|---|
| Root | 0 |
| Left Child | 2 * node + 1 |
| Right Child | 2 * node + 2 |
| Parent | (node - 1) / 2 |

Tree allocation:

`tree = new long[4 * n];`

We use approximately `4 * n` space to safely accommodate the tree.

## 5. Query Logic

```java
// No overlap
if (r < start || l > end) {
    return 0;
}

// Complete overlap
if (l <= start && end <= r) {
    return tree[node];
}

// Partial overlap
int mid = start + (end - start) / 2;

long left = query(2 * node + 1, start, mid, l, r);
long right = query(2 * node + 2, mid + 1, end, l, r);

return left + right;
```

These three conditions are the most important part of a recursive Segment Tree query.

## 6. Update Logic

```java
if (start == end) {
    tree[node] = value;
    return;
}

int mid = start + (end - start) / 2;

if (index <= mid) {
    update(2 * node + 1, start, mid, index, value);
} else {
    update(2 * node + 2, mid + 1, end, index, value);
}

// Recalculate parent
tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
```

Important: After updating a leaf, always recalculate the parent nodes.

## 7. Complexity Analysis

| Operation | Time Complexity |
|---|---|
| Build | O(n) |
| Point Update | O(log n) |
| Range Query | O(log n) |
| Space | O(4n) |

## 8. Important Formulas

| Concept | Formula |
|---|---|
| Midpoint | start + (end - start) / 2 |
| Left Child | 2 * node + 1 |
| Right Child | 2 * node + 2 |
| Parent | (node - 1) / 2 |
| Tree Size | 4 * n |

## 9. Common Mistakes

1. Storing the index instead of the array value at a leaf.
2. Forgetting to call `build()` in the constructor.
3. Mixing 0-based and 1-based tree indexing.
4. Returning an incorrect identity value for no overlap.
5. Forgetting to recalculate parent nodes after updates.
6. Using `int` when range sums can exceed the integer limit.
7. Not handling empty input arrays.

## 10. Other Segment Tree Variations

The same recursive structure can be modified for different problems.

| Variation | Merge Operation | No Overlap |
|---|---|---|
| Range Sum | a + b | 0 |
| Range Minimum | Math.min(a,b) | Integer.MAX_VALUE |
| Range Maximum | Math.max(a,b) | Integer.MIN_VALUE |
| Range GCD | gcd(a,b) | 0 |
| Range LCM | lcm(a,b) | 1 |
| Range XOR | a ^ b | 0 |
| Range AND | a & b | -1 |
| Range OR | a \| b | 0 |
| Range Product | a * b | 1 |

Advanced variations to learn:

- Frequency Segment Tree
- Maximum Subarray Sum Segment Tree
- Lazy Propagation
- Persistent Segment Tree
- Dynamic Segment Tree
- Merge Sort Tree

## 11. Practice Problems

1. [Range Sum Query - Mutable (LeetCode 307)](https://leetcode.com/problems/range-sum-query-mutable/)
2. [Count of Smaller Numbers After Self (LeetCode 315)](https://leetcode.com/problems/count-of-smaller-numbers-after-self/)
3. [Count of Range Sum (LeetCode 327)](https://leetcode.com/problems/count-of-range-sum/)
4. [Reverse Pairs (LeetCode 493)](https://leetcode.com/problems/reverse-pairs/)
5. [Falling Squares (LeetCode 699)](https://leetcode.com/problems/falling-squares/)
6. [Range Module (LeetCode 715)](https://leetcode.com/problems/range-module/)

## Key Takeaway

A Segment Tree is based on dividing an array into smaller segments, recursively solving each segment, and merging their results.

Master these three operations:

- Build
- Update
- Query

Once these are clear, learning other Segment Tree variations becomes much easier.

**Language:** Java

**Topic:** Data Structures and Algorithms

**Difficulty:** Medium