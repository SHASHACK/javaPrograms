package coding;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Scanner;

class Questions {
    String questionLink;
    int noOfOccurances;
    String questionName;

    public Questions(String questionLink, int noOfOccurances, String questionName) {
        this.questionLink = questionLink;
        this.noOfOccurances = noOfOccurances;
        this.questionName = questionName;
    }

    @Override
    public String toString() {
        return "Questions{" +
                "questionLink='" + questionLink + '\'' +
                ", noOfOccurances=" + noOfOccurances +
                ", questionName='" + questionName + '\'' +
                '}';
    }
}

public class ARrayInnovation {


    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        PriorityQueue<Questions> pq = new PriorityQueue<Questions>((a,b) -> b.noOfOccurances - a.noOfOccurances);
        for(int i =0;i<235-12;i++){
            String s = sc.nextLine().trim();
            String str[] = s.split("[ ]+");
            if(str[2].length()<3){
                pq.add(new Questions(str[0],Integer.parseInt(str[2]),str[1]));
            }
        }
        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }
    }
}
/*
https://leetcode.com/problems/matchsticks-to-square/	Matchsticks to Square	2
        https://leetcode.com/problems/concatenated-words/	Concatenated Words	3
        https://leetcode.com/problems/validate-ip-address/	Validate IP Address	2
        https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/	Minimum Moves to Equal Array Elements II	5
        https://leetcode.com/problems/lfu-cache/	LFU Cache	11
        https://leetcode.com/problems/sort-characters-by-frequency/	Sort Characters By Frequency	5
        https://leetcode.com/problems/delete-node-in-a-bst/	Delete Node in a BST	6
        https://leetcode.com/problems/serialize-and-deserialize-bst/	Serialize and Deserialize BST	2
        https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/	Find All Numbers Disappeared in an Array	2
        https://leetcode.com/problems/add-two-numbers-ii/	Add Two Numbers II	4
        https://leetcode.com/problems/string-compression/	String Compression	6
        https://leetcode.com/problems/find-all-duplicates-in-an-array/	Find All Duplicates in an Array	4
        https://leetcode.com/problems/find-all-anagrams-in-a-string/	Find All Anagrams in a String	11
        https://leetcode.com/problems/non-overlapping-intervals/	Non-overlapping Intervals	2
        https://leetcode.com/problems/n-ary-tree-level-order-traversal/	N-ary Tree Level Order Traversal	3
        https://leetcode.com/problems/battleships-in-a-board/	Battleships in a Board	4
        https://leetcode.com/problems/partition-equal-subset-sum/	Partition Equal Subset Sum	5
        https://leetcode.com/problems/add-strings/	Add Strings	9
        https://leetcode.com/problems/fizz-buzz/	Fizz Buzz	3
        https://leetcode.com/problems/frog-jump/	Frog Jump	3
        https://leetcode.com/problems/remove-k-digits/	Remove K Digits	3
        https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/	Longest Substring with At Least K Repeating Characters	2
        https://leetcode.com/problems/decode-string/	Decode String	14
        https://leetcode.com/problems/first-unique-character-in-a-string/	First Unique Character in a String	6
        https://leetcode.com/problems/linked-list-random-node/	Linked List Random Node	2
        https://leetcode.com/problems/insert-delete-getrandom-o1/	Insert Delete GetRandom O(1)	12
        https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/	Kth Smallest Element in a Sorted Matrix	4
        https://leetcode.com/problems/combination-sum-iv/	Combination Sum IV	2
        https://leetcode.com/problems/find-leaves-of-binary-tree/	Find Leaves of Binary Tree	4
        https://leetcode.com/problems/design-hit-counter/	Design Hit Counter	8
        https://leetcode.com/problems/logger-rate-limiter/	Logger Rate Limiter	5
        https://leetcode.com/problems/rearrange-string-k-distance-apart/	Rearrange String k Distance Apart	2
        https://leetcode.com/problems/design-snake-game/	Design Snake Game	2
        https://leetcode.com/problems/data-stream-as-disjoint-intervals/	Data Stream as Disjoint Intervals	2
        https://leetcode.com/problems/android-unlock-patterns/	Android Unlock Patterns	2
        https://leetcode.com/problems/intersection-of-two-arrays/	Intersection of Two Arrays	2
        https://leetcode.com/problems/design-tic-tac-toe/	Design Tic-Tac-Toe	7
        https://leetcode.com/problems/top-k-frequent-elements/	Top K Frequent Elements	12
        https://leetcode.com/problems/reverse-string/	Reverse String	5
        https://leetcode.com/problems/palindrome-pairs/	Palindrome Pairs	2
        https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/	Number of Connected Components in an Undirected Graph	2
        https://leetcode.com/problems/coin-change/	Coin Change	14
        https://leetcode.com/problems/bulb-switcher/	Bulb Switcher	3
        https://leetcode.com/problems/shortest-distance-from-all-buildings/	Shortest Distance from All Buildings	7
        https://leetcode.com/problems/count-of-smaller-numbers-after-self/	Count of Smaller Numbers After Self	5
        https://leetcode.com/problems/binary-tree-vertical-order-traversal/	Binary Tree Vertical Order Traversal	3
        https://leetcode.com/problems/burst-balloons/	Burst Balloons	6
        https://leetcode.com/problems/serialize-and-deserialize-binary-tree/	Serialize and Deserialize Binary Tree	20
        https://leetcode.com/problems/nim-game/	Nim Game	2
        https://leetcode.com/problems/game-of-life/	Game of Life	3
        https://leetcode.com/problems/find-the-duplicate-number/	Find the Duplicate Number	11
        https://leetcode.com/problems/walls-and-gates/	Walls and Gates	3
        https://leetcode.com/problems/inorder-successor-in-bst/	Inorder Successor In BST	11
        https://leetcode.com/problems/peeking-iterator/	Peeking Iterator	2
        https://leetcode.com/problems/move-zeroes/	Move Zeroes	10
        https://leetcode.com/problems/perfect-squares/	Perfect Squares	2
        https://leetcode.com/problems/first-bad-version/	First Bad Version	6
        https://leetcode.com/problems/find-the-celebrity/	Find the Celebrity	5
        https://leetcode.com/problems/integer-to-english-words/	Integer to English Words	7
        https://leetcode.com/problems/alien-dictionary/	Alien Dictionary	3
        https://leetcode.com/problems/missing-number/	Missing Number	13
        https://leetcode.com/problems/ugly-number-ii/	Ugly Number II	2
        https://leetcode.com/problems/graph-valid-tree/	Graph Valid Tree	2
        https://leetcode.com/problems/binary-tree-paths/	Binary Tree Paths	2
        https://leetcode.com/problems/meeting-rooms-ii/	Meeting Rooms II	14
        https://leetcode.com/problems/count-univalue-subtrees/	Count Univalue Subtrees	3
        https://leetcode.com/problems/shortest-word-distance/	Shortest Word Distance	2
        https://leetcode.com/problems/valid-anagram/	Valid Anagram	6
        https://leetcode.com/problems/search-a-2d-matrix-ii/	Search a 2D Matrix II	5
        https://leetcode.com/problems/sliding-window-maximum/	Sliding Window Maximum	6
        https://leetcode.com/problems/product-of-array-except-self/	Product of Array Except Self	15
        https://leetcode.com/problems/delete-node-in-a-linked-list/	Delete Node in a Linked List	3
        https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/	Lowest Common Ancestor of a Binary Tree	10
        https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/	Lowest Common Ancestor of a Binary Search Tree	2
        https://leetcode.com/problems/palindrome-linked-list/	Palindrome Linked List	10
        https://leetcode.com/problems/number-of-digit-one/	Number of Digit One	4
        https://leetcode.com/problems/implement-queue-using-stacks/	Implement Queue using Stacks	3
        https://leetcode.com/problems/kth-smallest-element-in-a-bst/	Kth Smallest Element in a BST	2
        https://leetcode.com/problems/majority-element-ii/	Majority Element II	3
        https://leetcode.com/problems/basic-calculator-ii/	Basic Calculator II	11
        https://leetcode.com/problems/basic-calculator/	Basic Calculator	5
        https://leetcode.com/problems/maximal-square/	Maximal Square	7
        https://leetcode.com/problems/contains-duplicate-ii/	Contains Duplicate II	2
        https://leetcode.com/problems/the-skyline-problem/	The Skyline Problem	4
        https://leetcode.com/problems/contains-duplicate/	Contains Duplicate	3
        https://leetcode.com/problems/kth-largest-element-in-an-array/	Kth Largest Element in an Array	12
        https://leetcode.com/problems/shortest-palindrome/	Shortest Palindrome	3
        https://leetcode.com/problems/word-search-ii/	Word Search II	7
        https://leetcode.com/problems/add-and-search-word-data-structure-design/	Add and Search Word - Data structure design	4
        https://leetcode.com/problems/course-schedule-ii/	Course Schedule II	10
        https://leetcode.com/problems/minimum-size-subarray-sum/	Minimum Size Subarray Sum	4
        https://leetcode.com/problems/implement-trie-prefix-tree/	Implement Trie	5
        https://leetcode.com/problems/course-schedule/	Course Schedule	10
        https://leetcode.com/problems/reverse-linked-list/	Reverse Linked List	10
        https://leetcode.com/problems/count-primes/	Count Primes	4
        https://leetcode.com/problems/remove-linked-list-elements/	Remove Linked List Elements	3
        https://leetcode.com/problems/number-of-islands/	Number of Islands	42
        https://leetcode.com/problems/binary-tree-right-side-view/	Binary Tree Right Side View	2
        https://leetcode.com/problems/house-robber/	House Robber	5
        https://leetcode.com/problems/reverse-bits/	Reverse Bits	2
        https://leetcode.com/problems/rotate-array/	Rotate Array	7
        https://leetcode.com/problems/reverse-words-in-a-string-ii/	Reverse Words in a String II	4
        https://leetcode.com/problems/largest-number/	Largest Number	4
        https://leetcode.com/problems/binary-search-tree-iterator/	Binary Search Tree Iterator	9
        https://leetcode.com/problems/excel-sheet-column-number/	Excel Sheet Column Number	6
        https://leetcode.com/problems/majority-element/	Majority Element	6
        https://leetcode.com/problems/excel-sheet-column-title/	Excel Sheet Column Title	4
        https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/	Two Sum II - Input array is sorted	2
        https://leetcode.com/problems/compare-version-numbers/	Compare Version Numbers	4
        https://leetcode.com/problems/find-peak-element/	Find Peak Element	2
        https://leetcode.com/problems/intersection-of-two-linked-lists/	Intersection of Two Linked Lists	8
        https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/	Longest Substring with At Most Two Distinct Characters	2
        https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/	Read N Characters Given Read4 II - Call multiple times	2
        https://leetcode.com/problems/read-n-characters-given-read4/	Read N Characters Given Read4	4
        https://leetcode.com/problems/min-stack/	Min Stack	10
        https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/	Find Minimum in Rotated Sorted Array	7
        https://leetcode.com/problems/maximum-product-subarray/	Maximum Product Subarray	3
        https://leetcode.com/problems/reverse-words-in-a-string/	Reverse Words in a String	34
        https://leetcode.com/problems/evaluate-reverse-polish-notation/	Evaluate Reverse Polish Notation	2
        https://leetcode.com/problems/sort-list/	Sort List	3
        https://leetcode.com/problems/lru-cache/	LRU Cache	52
        https://leetcode.com/problems/reorder-list/	Reorder List	4
        https://leetcode.com/problems/linked-list-cycle-ii/	Linked List Cycle II	2
        https://leetcode.com/problems/linked-list-cycle/	Linked List Cycle	3
        https://leetcode.com/problems/word-break-ii/	Word Break II	3
        https://leetcode.com/problems/word-break/	Word Break	5
        https://leetcode.com/problems/copy-list-with-random-pointer/	Copy List with Random Pointer	12
        https://leetcode.com/problems/single-number/	Single Number	5
        https://leetcode.com/problems/gas-station/	Gas Station	7
        https://leetcode.com/problems/clone-graph/	Clone Graph	4
        https://leetcode.com/problems/sum-root-to-leaf-numbers/	Sum Root to Leaf Numbers	4
        https://leetcode.com/problems/longest-consecutive-sequence/	Longest Consecutive Sequence	8
        https://leetcode.com/problems/word-ladder/	Word Ladder	6
        https://leetcode.com/problems/word-ladder-ii/	Word Ladder II	2
        https://leetcode.com/problems/valid-palindrome/	Valid Palindrome	8
        https://leetcode.com/problems/binary-tree-maximum-path-sum/	Binary Tree Maximum Path Sum	7
        https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/	Best Time to Buy and Sell Stock II	3
        https://leetcode.com/problems/best-time-to-buy-and-sell-stock/	Best Time to Buy and Sell Stock	14
        https://leetcode.com/problems/triangle/	Triangle	3
        https://leetcode.com/problems/pascals-triangle-ii/	Pascal's Triangle II	2
        https://leetcode.com/problems/pascals-triangle/	Pascal's Triangle	4
        https://leetcode.com/problems/flatten-binary-tree-to-linked-list/	Flatten Binary Tree to Linked List	6
        https://leetcode.com/problems/path-sum-ii/	Path Sum II	2
        https://leetcode.com/problems/path-sum/	Path Sum	7
        https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/	Convert Sorted List to Binary Search Tree	3
        https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/	Convert Sorted Array to Binary Search Tree	2
        https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/	Construct Binary Tree from Preorder and Inorder Traversal	4
        https://leetcode.com/problems/maximum-depth-of-binary-tree/	Maximum Depth of Binary Tree	3
        https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/	Binary Tree Zigzag Level Order Traversal	13
        https://leetcode.com/problems/binary-tree-level-order-traversal/	Binary Tree Level Order Traversal	7
        https://leetcode.com/problems/symmetric-tree/	Symmetric Tree	5
        https://leetcode.com/problems/recover-binary-search-tree/	Recover Binary Search Tree	4
        https://leetcode.com/problems/validate-binary-search-tree/	Validate Binary Search Tree	6
        https://leetcode.com/problems/unique-binary-search-trees-ii/	Unique Binary Search Trees II	4
        https://leetcode.com/problems/binary-tree-inorder-traversal/	Binary Tree Inorder Traversal	4
        https://leetcode.com/problems/restore-ip-addresses/	Restore IP Addresses	3
        https://leetcode.com/problems/reverse-linked-list-ii/	Reverse Linked List II	5
        https://leetcode.com/problems/decode-ways/	Decode Ways	4
        https://leetcode.com/problems/merge-sorted-array/	Merge Sorted Array	10
        https://leetcode.com/problems/largest-rectangle-in-histogram/	Largest Rectangle in Histogram	6
        https://leetcode.com/problems/remove-duplicates-from-sorted-list/	Remove Duplicates from Sorted List	2
        https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/	Remove Duplicates from Sorted List II	2
        https://leetcode.com/problems/word-search/	Word Search	16
        https://leetcode.com/problems/subsets/	Subsets	3
        https://leetcode.com/problems/combinations/	Combinations	2
        https://leetcode.com/problems/minimum-window-substring/	Minimum Window Substring	7
        https://leetcode.com/problems/sort-colors/	Sort Colors	8
        https://leetcode.com/problems/search-a-2d-matrix/	Search a 2D Matrix	7
        https://leetcode.com/problems/set-matrix-zeroes/	Set Matrix Zeroes	8
        https://leetcode.com/problems/edit-distance/	Edit Distance	6
        https://leetcode.com/problems/climbing-stairs/	Climbing Stairs	7
        https://leetcode.com/problems/sqrtx/	Sqrt(x)	3
        https://leetcode.com/problems/minimum-path-sum/	Minimum Path Sum	5
        https://leetcode.com/problems/unique-paths-ii/	Unique Paths II	2
        https://leetcode.com/problems/unique-paths/	Unique Paths	9
        https://leetcode.com/problems/rotate-list/	Rotate List	4
        https://leetcode.com/problems/length-of-last-word/	Length of Last Word	2
        https://leetcode.com/problems/merge-intervals/	Merge Intervals	15
        https://leetcode.com/problems/spiral-matrix/	Spiral Matrix	26
        https://leetcode.com/problems/maximum-subarray/	Maximum Subarray	15
        https://leetcode.com/problems/n-queens/	N-Queens	4
        https://leetcode.com/problems/powx-n/	Pow(x, n)	5
        https://leetcode.com/problems/group-anagrams/	Group Anagrams	29
        https://leetcode.com/problems/rotate-image/	Rotate Image	9
        https://leetcode.com/problems/permutations-ii/	Permutations II	3
        https://leetcode.com/problems/permutations/	Permutations	5
        https://leetcode.com/problems/jump-game-ii/	Jump Game II	2
        https://leetcode.com/problems/wildcard-matching/	Wildcard Matching	14
        https://leetcode.com/problems/multiply-strings/	Multiply Strings	12
        https://leetcode.com/problems/trapping-rain-water/	Trapping Rain Water	9
        https://leetcode.com/problems/first-missing-positive/	First Missing Positive	16
        https://leetcode.com/problems/combination-sum/	Combination Sum	6
        https://leetcode.com/problems/sudoku-solver/	Sudoku Solver	5
        https://leetcode.com/problems/valid-sudoku/	Valid Sudoku	8
        https://leetcode.com/problems/search-in-rotated-sorted-array/	Search in Rotated Sorted Array	24
        https://leetcode.com/problems/longest-valid-parentheses/	Longest Valid Parentheses	2
        https://leetcode.com/problems/substring-with-concatenation-of-all-words/	Substring with Concatenation of All Words	2
        https://leetcode.com/problems/divide-two-integers/	Divide Two Integers	3
        https://leetcode.com/problems/implement-strstr/	Implement strStr()	4
        https://leetcode.com/problems/remove-element/	Remove Element	2
        https://leetcode.com/problems/remove-duplicates-from-sorted-array/	Remove Duplicates from Sorted Array	6
        https://leetcode.com/problems/reverse-nodes-in-k-group/	Reverse Nodes in k-Group	13
        https://leetcode.com/problems/swap-nodes-in-pairs/	Swap Nodes in Pairs	7
        https://leetcode.com/problems/merge-k-sorted-lists/	Merge k Sorted Lists	17
        https://leetcode.com/problems/generate-parentheses/	Generate Parentheses	13
        https://leetcode.com/problems/merge-two-sorted-lists/	Merge Two Sorted Lists	13
        https://leetcode.com/problems/valid-parentheses/	Valid Parentheses	22
        https://leetcode.com/problems/remove-nth-node-from-end-of-list/	Remove Nth Node From End of List	6
        https://leetcode.com/problems/4sum/	4 Sum	4
        https://leetcode.com/problems/letter-combinations-of-a-phone-number/	Letter Combinations of a Phone Number	20
        https://leetcode.com/problems/3sum-closest/	3Sum Closest	3
        https://leetcode.com/problems/3sum/	3Sum	20
        https://leetcode.com/problems/longest-common-prefix/	Longest Common Prefix	5
        https://leetcode.com/problems/roman-to-integer	Roman to Integer	6
        https://leetcode.com/problems/integer-to-roman/	Integer to Roman	5
        https://leetcode.com/problems/container-with-most-water/	Container With Most Water	9
        https://leetcode.com/problems/regular-expression-matching/	Regular Expression Matching	11
        https://leetcode.com/problems/string-to-integer-atoi/	String to Integer (atoi)	16
        https://leetcode.com/problems/reverse-integer/	Reverse Integer	2
        https://leetcode.com/problems/longest-palindromic-substring/	Longest Palindromic Substring	18
        https://leetcode.com/problems/median-of-two-sorted-arrays/	Median of Two Sorted Arrays	15
        https://leetcode.com/problems/longest-substring-without-repeating-characters/	Longest Substring Without Repeating Characters	29
        https://leetcode.com/problems/add-two-numbers/	Add Two Numbers	17
        https://leetcode.com/problems/two-sum/	Two Sum	39

 */