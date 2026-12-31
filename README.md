# LeetCode Algorithmic Solutions (Java)

![Language](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Hard](https://img.shields.io/badge/Hard-12_Solved-ef4743?style=flat-square)
![Medium](https://img.shields.io/badge/Medium-18_Solved-ffc01e?style=flat-square)
[![LeetCode Profile](https://img.shields.io/badge/LeetCode-pr4vxxn-FFA116?style=flat-square&logo=leetcode&logoColor=black)](https://leetcode.com/u/pr4vxxn/)

Curated collection of optimal **Java** solutions to **12 Hard** and **18 Medium** algorithmic problems from LeetCode, organized by difficulty with asymptotic time and space complexity analysis.

---

## Hard Problems (12)

| # | Problem | Solution | Core Pattern | Time | Space |
|---:|---|---|---|---|---|
| 0004 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | [Solution.java](./Hard/0004-median-of-two-sorted-arrays/Solution.java) | Binary Search Partition | `O(log(min(m, n)))` | `O(1)` |
| 0023 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | [Solution.java](./Hard/0023-merge-k-sorted-lists/Solution.java) | Min-Heap / Divide & Conquer | `O(N log k)` | `O(k)` |
| 0032 | [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) | [Solution.java](./Hard/0032-longest-valid-parentheses/Solution.java) | Sentinel Index Stack | `O(n)` | `O(n)` |
| 0041 | [First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | [Solution.java](./Hard/0041-first-missing-positive/Solution.java) | In-Place Cyclic Placement | `O(n)` | `O(1)` |
| 0042 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | [Solution.java](./Hard/0042-trapping-rain-water/Solution.java) | Two-Pointer Boundary Max | `O(n)` | `O(1)` |
| 0051 | [N-Queens](https://leetcode.com/problems/n-queens/) | [Solution.java](./Hard/0051-n-queens/Solution.java) | Backtracking + Diagonal Masks | `O(N!)` | `O(N^2)` |
| 0052 | [N-Queens II](https://leetcode.com/problems/n-queens-ii/) | [Solution.java](./Hard/0052-n-queens-ii/Solution.java) | Backtracking Constraint Search | `O(N!)` | `O(N)` |
| 0084 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | [Solution.java](./Hard/0084-largest-rectangle-in-histogram/Solution.java) | Monotonic Increasing Stack | `O(n)` | `O(n)` |
| 0123 | [Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) | [Solution.java](./Hard/0123-best-time-to-buy-and-sell-stock-iii/Solution.java) | 4-State Dynamic Programming | `O(n)` | `O(1)` |
| 0124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | [Solution.java](./Hard/0124-binary-tree-maximum-path-sum/Solution.java) | Post-Order Tree DP / DFS | `O(n)` | `O(h)` |
| 0135 | [Candy](https://leetcode.com/problems/candy/) | [Solution.java](./Hard/0135-candy/Solution.java) | Bidirectional Greedy Sweep | `O(n)` | `O(n)` |
| 0154 | [Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | [Solution.java](./Hard/0154-find-minimum-in-rotated-sorted-array-ii/Solution.java) | Modified Binary Search | `O(log n)` avg | `O(1)` |

---

## Medium Problems (18)

| # | Problem | Solution | Core Pattern | Time | Space |
|---:|---|---|---|---|---|
| 0003 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | [Solution.java](./Medium/0003-longest-substring-without-repeating-characters/Solution.java) | Sliding Window + HashSet | `O(n)` | `O(min(n, Σ))` |
| 0005 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | [Solution.java](./Medium/0005-longest-palindromic-substring/Solution.java) | Expand Around Center | `O(n^2)` | `O(1)` |
| 0011 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | [Solution.java](./Medium/0011-container-with-most-water/Solution.java) | Greedy Two Pointers | `O(n)` | `O(1)` |
| 0048 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | [Solution.java](./Medium/0048-rotate-image/Solution.java) | In-Place Transpose & Reverse | `O(n^2)` | `O(1)` |
| 0049 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | [Solution.java](./Medium/0049-group-anagrams/Solution.java) | Canonical Key HashMap | `O(N · K log K)` | `O(N · K)` |
| 0053 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | [Solution.java](./Medium/0053-maximum-subarray/Solution.java) | Kadane's Algorithm | `O(n)` | `O(1)` |
| 0056 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | [Solution.java](./Medium/0056-merge-intervals/Solution.java) | Sort + Linear Coalescing | `O(n log n)` | `O(n)` |
| 0072 | [Edit Distance](https://leetcode.com/problems/edit-distance/) | [Solution.java](./Medium/0072-edit-distance/Solution.java) | Wagner-Fischer 2D DP | `O(m · n)` | `O(m · n)` |
| 0079 | [Word Search](https://leetcode.com/problems/word-search/) | [Solution.java](./Medium/0079-word-search/Solution.java) | Grid DFS Backtracking | `O(m · n · 3^L)` | `O(L)` |
| 0098 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | [Solution.java](./Medium/0098-validate-binary-search-tree/Solution.java) | Bounded-Interval DFS | `O(n)` | `O(h)` |
| 0102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | [Solution.java](./Medium/0102-binary-tree-level-order-traversal/Solution.java) | Breadth-First Queue | `O(n)` | `O(n)` |
| 0105 | [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | [Solution.java](./Medium/0105-construct-binary-tree-from-preorder-and-inorder-traversal/Solution.java) | Divide & Conquer + HashMap | `O(n)` | `O(n)` |
| 0128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | [Solution.java](./Medium/0128-longest-consecutive-sequence/Solution.java) | Sequence-Root HashSet | `O(n)` | `O(n)` |
| 0139 | [Word Break](https://leetcode.com/problems/word-break/) | [Solution.java](./Medium/0139-word-break/Solution.java) | 1D Prefix DP + HashSet | `O(n^2)` | `O(n + D)` |
| 0200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | [Solution.java](./Medium/0200-number-of-islands/Solution.java) | Connected-Component Flood Fill | `O(m · n)` | `O(m · n)` |
| 0207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | [Solution.java](./Medium/0207-course-schedule/Solution.java) | Kahn's Topological Sort (BFS) | `O(V + E)` | `O(V + E)` |
| 0215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [Solution.java](./Medium/0215-kth-largest-element-in-an-array/Solution.java) | Bounded Size-k Min-Heap | `O(n log k)` | `O(k)` |
| 0238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | [Solution.java](./Medium/0238-product-of-array-except-self/Solution.java) | Prefix & Suffix Running Product | `O(n)` | `O(1)` |

---

## Repository Structure

```text
leetcode_solutions/
├── Hard/
│   ├── 0004-median-of-two-sorted-arrays/Solution.java
│   ├── ...
│   └── 0154-find-minimum-in-rotated-sorted-array-ii/Solution.java
├── Medium/
│   ├── 0003-longest-substring-without-repeating-characters/Solution.java
│   ├── ...
│   └── 0238-product-of-array-except-self/Solution.java
└── README.md
```
