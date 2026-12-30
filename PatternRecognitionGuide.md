# Pattern Recognition Guide

How to look at a coding question, spot the pattern, and solve it. All code is Java.
The snippets are fragments to copy into a method. They have not been compiled.

**How to stay awake:** read the story, try the challenge before revealing the answer, and give yourself 1 point for each you get. 20 or more out of 25 makes you a pattern detective. 🕵️

## Quick table

| # | Problem characteristics | Pattern |
|---|---|---|
| 1 | Frequency, duplicates, fast lookup | [HashMap / HashSet](#1-hashmap--hashset) |
| 2 | Pair in a sorted array | [Two Pointers](#2-two-pointers) |
| 3 | Longest or shortest contiguous substring | [Sliding Window](#3-sliding-window) |
| 4 | Repeated range sum queries | [Prefix Sum](#4-prefix-sum) |
| 5 | Multiple range updates | [Difference Array](#5-difference-array) |
| 6 | Searching sorted data | [Binary Search](#6-binary-search) |
| 7 | Minimize maximum or maximize minimum | [Binary Search on Answer](#7-binary-search-on-answer) |
| 8 | Maximum contiguous subarray sum | [Kadane's Algorithm](#8-kadanes-algorithm) |
| 9 | Next greater or smaller element | [Monotonic Stack](#9-monotonic-stack) |
| 10 | Maximum of every window | [Monotonic Deque](#10-monotonic-deque) |
| 11 | Top K, Kth largest or smallest | [Heap](#11-heap) |
| 12 | Overlapping time ranges | [Merge Intervals](#12-merge-intervals) |
| 13 | Values within the range 1 to n | [Cyclic Sort](#13-cyclic-sort--index-placement) |
| 14 | Linked list cycle detection | [Fast and Slow Pointers](#14-fast-and-slow-pointers) |
| 15 | Generate all possible combinations | [Backtracking](#15-backtracking) |
| 16 | Explore connected components | [DFS / BFS](#16-dfs--bfs) |
| 17 | Shortest path in an unweighted graph | [BFS](#17-bfs-shortest-path) |
| 18 | Shortest path with non-negative weights | [Dijkstra](#18-dijkstra) |
| 19 | Task dependencies | [Topological Sort](#19-topological-sort) |
| 20 | Dynamic connectivity | [Union-Find](#20-union-find) |
| 21 | Overlapping subproblems | [Dynamic Programming](#21-dynamic-programming) |
| 22 | Locally optimal decisions | [Greedy](#22-greedy) |
| 23 | Prefix-based word searching | [Trie](#23-trie) |
| 24 | XOR, subsets and binary flags | [Bit Manipulation](#24-bit-manipulation) |
| 25 | Repeated range queries and updates | [Segment Tree / Fenwick Tree](#25-segment-tree--fenwick-tree) |

## Read the constraints first

The size of the input tells you how slow your solution may be.

| Size of n | Time that usually passes | Typical patterns |
|---|---|---|
| up to 20 | O(2^n * n) | Backtracking, bitmask |
| up to 500 | O(n^3) | DP over ranges, Floyd-Warshall |
| up to 5,000 | O(n^2) | DP, checking all pairs |
| up to 10^5 or 10^6 | O(n log n) or O(n) | Sorting, heap, hashing, window, binary search |
| up to 10^18 | O(log n) or O(1) | Maths, binary search on answer |

---

## 1. HashMap / HashSet

### 🕵️ The midnight cake thief

You run a hostel. A cake vanishes at midnight and 500 people swipe their cards at the kitchen door all day. Who swiped **twice** after dark? Reading the whole log again for every name would take till breakfast. Instead you keep a notebook with one line per person. Name already there? Gotcha. The notebook is your HashSet, and you just solved the crime in one pass.

> 🎮 **Your turn:** Swipes: Ana, Bo, Cy, Bo, Ana. Who is the first repeat?

<details><summary>Reveal answer</summary>

Bo. Ana also repeats, but later.

</details>

**Idea.** Remember what you have already seen, so a lookup costs O(1) on average instead of a new scan.

**Spot it when you read:** "count", "frequency", "duplicate", "appears once", "anagram", "find two that add to".

**How it is asked**
- Return the indices of two numbers that add up to a target (Two Sum).
- Find the first character that does not repeat.
- Group words that are anagrams of each other.
- Count subarrays whose sum is k (together with prefix sum).
- You get a log of user IDs. Who visited most often?
- Do two strings use the same letters the same number of times?
- Is there a repeated value within k positions of itself?
- Which products appear in one list but not the other?
- Can a ransom note be built from the letters of a magazine?

```java
// Two Sum on an unsorted array
Map<Integer, Integer> seen = new HashMap<>();          // value -> index
for (int i = 0; i < a.length; i++) {
    Integer j = seen.get(target - a[i]);
    if (j != null) return new int[]{j, i};
    seen.put(a[i], i);                                 // add AFTER checking
}
```

### Understanding it properly

Think about a school attendance register. If someone asks "is Riya present?" and you have only a pile of slips in random order, you must read every slip. If you have a register where each name has its own fixed place, you open that place and look. A `HashMap` is that register: you give it a **key** and it takes you almost straight to the matching **value**. A `HashSet` is the same thing with keys only, used when the only question is "have I seen this before?".

The brute force for most of these questions is two nested loops: for every element, scan all the other elements. With 100,000 elements that is around 10,000,000,000 comparisons, which is far too slow. The inner loop is only *searching* for something, and searching is exactly what a hash map does in one step. So the whole trick is: **replace the inner loop with a lookup**.

### How to think when you see a new question

1. Ask: "For the element in my hand, what would I need to have seen earlier to finish the job?" For Two Sum it is the partner `target - x`. For duplicates it is `x` itself.
2. That "thing I need" becomes the **key**.
3. Ask: "What do I need to know about it?" Only that it exists means a set. How many times means a map to a count. Where it was means a map to an index.
4. Decide the order: ask the question first, then store the current element. Otherwise an element may match itself.
5. Test with duplicates, such as `[3, 3]` with target 6, because that is where mistakes show up.

### The code, line by line

`Map<Integer, Integer> seen = new HashMap<>();` creates an empty register. The key is a number from the array and the value is the position where we saw it.

`for (int i = 0; i < a.length; i++)` walks through the array exactly once. There is no second loop, and that is the entire gain.

`Integer j = seen.get(target - a[i]);` is the important line. If the current number is 7 and the target is 9, only a 2 can complete the pair, so we ask for 2 directly. We use `Integer` and not `int` because `get` returns `null` when the key is missing, and putting `null` into an `int` would crash.

`if (j != null) return new int[]{j, i};` means we found the partner earlier. `j` comes first because it is the smaller index.

`seen.put(a[i], i);` writes the current number into the register so that a later element can find it.

### What to say in the interview

"The brute force checks every pair, which is O(n squared). The inner loop is only looking for one specific value, so I will keep the values I have seen in a hash map. That gives O(n) time, and I pay O(n) extra memory for it." Saying the trade-off (more memory for less time) is what interviewers want to hear.

**Cost:** O(n) time, O(n) space.
**Watch out:** compare `Integer` values with `equals`, not `==`. Use `getOrDefault` or `merge` for counting.
**Follow-up:** "Do it with O(1) extra space." If sorting is allowed, use two pointers.

### Sample interview question

Given an array of numbers, return the first value that appears twice. Return -1 if all are different.

```
Input: [5, 3, 4, 3, 5]
Output: 3
```

### Step by step

| Value read | Set before | Action |
|---|---|---|
| 5 | {} | add 5 |
| 3 | {5} | add 3 |
| 4 | {5,3} | add 4 |
| 3 | {5,3,4} | already there, answer 3 |

### Other ways it is asked

- Count how often each value appears: use a `HashMap<Value, Integer>`.
- Longest run of consecutive numbers: put all in a set, start counting only where x - 1 is missing.
- Are two strings anagrams: count up for one and down for the other.

### 🚀 Real-world example: catch the double payment

A food app sometimes charges a customer twice. Given today's order IDs in the order they arrived, print every ID that was charged more than once, each only once.

```java
import java.util.*;

public class DoublePayment {
    public static void main(String[] args) {
        String[] orders = {"A101", "B202", "A101", "C303", "B202", "A101"};
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new LinkedHashSet<>();    // keeps discovery order
        for (String id : orders) {
            if (!seen.add(id)) {                         // add returns false if present
                repeated.add(id);
            }
        }
        System.out.println("Refund these: " + repeated);
    }
}
```

**Output**

```
Refund these: [A101, B202]
```

**Why this output:** A101 is the first ID to show up again, then B202. The third A101 changes nothing, because a set never holds the same value twice.

## 2. Two Pointers

### 🤝 The snack budget showdown

You and a friend have exactly ₹100 and a shelf of snacks lined up from cheapest to costliest. You grab from the cheap end, your friend from the costly end. "Too expensive!" Your friend steps one snack cheaper. "Money left over!" You step one snack pricier. You walk towards each other until the bill is perfect.

> 🎮 **Your turn:** Prices 10, 20, 35, 50, 80. Which two cost exactly 100?

<details><summary>Reveal answer</summary>

20 and 80.

</details>

**Idea.** Keep two positions and move the one that can improve the result. Each move rules out many pairs at once.

**Spot it when you read:** "sorted array", "pair", "triplet", "palindrome", "remove in place", "merge two sorted".

**How it is asked**
- Find a pair with a given sum in a sorted array.
- Find all triplets that add to zero (sort, fix one, use two pointers).
- Remove duplicates from a sorted array in place.
- Container with most water.
- Find two items whose prices add exactly to a gift card value (sorted prices).
- Square every number of a sorted array and keep it sorted.
- Is a sentence a palindrome if you ignore spaces and punctuation?
- Sort an array holding only 0, 1 and 2 in one pass.
- Is string s a subsequence of string t?

```java
int left = 0, right = a.length - 1;
while (left < right) {
    int sum = a[left] + a[right];
    if (sum == target) break;                          // found
    if (sum < target) left++;                          // need a bigger sum
    else right--;                                      // need a smaller sum
}
```

### Understanding it properly

Imagine a line of people standing from shortest to tallest, and you need two of them whose heights add to exactly 340 cm. Take the shortest and the tallest. If their total is too small, the shortest person is useless: even with the **tallest** partner available, they could not reach 340. So send them away. If the total is too big, the tallest person is useless, because even with the **shortest** partner they overshoot. So send them away.

Every comparison removes one person for good, so after at most n steps you have either found the pair or proved there is none. This is why sorting matters. Without order, "too small" tells you nothing about which side to move.

There are three common styles. **Opposite ends** (pairs, palindromes, container with water). **Same direction**, where one pointer reads and a slower one writes (removing duplicates, moving zeros). **Two different arrays**, one pointer in each (merging two sorted arrays, checking a subsequence).

### How to think when you see a new question

1. Is the input sorted, or can I sort it without losing information? If the question asks for original indices, sorting breaks them, so use a hash map instead.
2. Where should the pointers start? At both ends, both at the start, or one in each array?
3. What exactly makes me move the left one, and what makes me move the right one? Say it in one sentence each.
4. Why can the element I leave behind never be part of the answer? If you cannot explain this, the pattern may be wrong.
5. When do I stop? Usually `left < right` for pairs.

### The code, line by line

`int left = 0, right = a.length - 1;` puts one finger on the smallest value and one on the largest.

`while (left < right)` keeps going while there are two different elements left. Writing `<=` would allow one element to be used twice.

`int sum = a[left] + a[right];` is the pair we are testing now. If the numbers are very large, use `long` to avoid overflow.

`if (sum == target) break;` stops with the answer held in `left` and `right`. After the loop, check `left < right` to know whether you found it or ran out.

`if (sum < target) left++;` moves to a bigger small value, the only way to increase the sum without giving up the large one.

`else right--;` moves to a smaller large value, to bring the sum down.

### What to say in the interview

"Because the array is sorted, comparing the sum with the target tells me which end can be discarded safely. Each step discards one element, so it is O(n) time and O(1) extra space. If the array were not sorted, sorting would cost O(n log n), or I could use a hash map in O(n) with extra memory."

**Cost:** O(n) after sorting, O(1) space.
**Watch out:** skip equal values when the answer must not repeat pairs.
**Follow-up:** "Why is it safe to move that pointer?" Say which pairs you discard and why none of them can work.

### Sample interview question

A sorted array and a target are given. Return the positions (starting at 1) of two numbers that add up to the target.

```
Input: [2, 7, 11, 15], target 18
Output: 2 3
```

### Step by step

| left | right | sum | Move |
|---|---|---|---|
| 2 | 15 | 17 | too small, left++ |
| 7 | 15 | 22 | too big, right-- |
| 7 | 11 | 18 | found |

### Other ways it is asked

- Is it a palindrome: compare both ends and move inward.
- Move all zeros to the end: one pointer reads, one writes.
- Trapping rain water: move the side with the lower wall.

### 🚀 Real-world example: spend the whole gift card

You have a gift card of 1500 and a price list sorted from low to high. Find two different items that use the card exactly.

```java
public class GiftCard {
    public static void main(String[] args) {
        int[] prices = {199, 349, 500, 650, 850, 1000, 1299};
        int card = 1500;
        int left = 0, right = prices.length - 1;
        while (left < right) {
            int total = prices[left] + prices[right];
            if (total == card) {
                System.out.println("Buy " + prices[left] + " and " + prices[right]);
                return;
            }
            if (total < card) left++;
            else right--;
        }
        System.out.println("No exact pair");
    }
}
```

**Output**

```
Buy 500 and 1000
```

**Why this output:** The pairs tried are 199+1299 = 1498 (low, move left), 349+1299 = 1648 (high, move right), 349+1000 = 1349 (low, move left), then 500+1000 = 1500.

## 3. Sliding Window

### 🐛 The hungry caterpillar run

A caterpillar crawls along a leaf of letters. Its head moves forward and eats. But it gets a tummy ache if it swallows the same letter twice, so its tail shrinks forward until the old copy is gone. How long can it ever grow? That length is your answer, and you will never picture this pattern any other way again.

> 🎮 **Your turn:** On the leaf "pwwkew", how long does it get?

<details><summary>Reveal answer</summary>

3, for "wke".

</details>

**Idea.** Grow the window on the right. When it breaks the rule, shrink it from the left.

**Spot it when you read:** "substring" or "subarray" (contiguous), with "longest", "shortest", "at most k", "exactly size k".

**How it is asked**
- Longest substring without repeating characters.
- Smallest subarray with sum at least S (positive numbers).
- Smallest window of s that contains all characters of t.
- Longest substring with at most k distinct characters.
- What is the longest streak of days with at most k days missed?
- Fewest consecutive items whose total reaches a budget.
- Maximum average of any k consecutive readings.
- Most fruit you can collect with only two baskets.
- Find every start position of an anagram of p inside s.

```java
// Longest substring with no repeated character
int[] count = new int[128];                            // ASCII text
int left = 0, best = 0;
for (int right = 0; right < s.length(); right++) {
    count[s.charAt(right)]++;
    while (count[s.charAt(right)] > 1) count[s.charAt(left++)]--;
    best = Math.max(best, right - left + 1);
}
```

### Understanding it properly

Picture a train window moving along a row of houses. You do not count all the visible houses again each time the train moves. One new house appears on the right, one old house disappears on the left, and you only update for those two.

A sliding window is a contiguous part of the array or string, marked by `left` and `right`. The brute force tries every start and every end and then examines the part in between, which is O(n^2) or even O(n^3). The window reuses the work: when you move from one part to the next, almost everything inside is the same.

There are two kinds. A **fixed window** has a given size k: add the new element, remove the one that fell out. A **variable window** grows until it breaks a rule (or meets a goal), then shrinks. For "longest", you shrink while the window is **invalid** and record the length after shrinking. For "shortest", you shrink while the window is **valid** and record the length before each shrink.

It works only when shrinking or growing has a predictable effect. With positive numbers, adding always increases the sum and removing always decreases it. With negative numbers that is no longer true, so the window cannot decide which way to move.

### How to think when you see a new question

1. Is the answer a contiguous piece? "Subsequence" is not contiguous, so the window does not apply.
2. What information must I keep about the window? A sum, a count per letter, or the number of distinct values.
3. When is the window bad (or good enough)? Write that as the `while` condition.
4. Where do I update the answer: inside the shrinking loop (shortest) or after it (longest)?
5. Test an empty string, a string of one repeated letter and a string with all letters different.

### The code, line by line

`int[] count = new int[128];` is a small table with one counter for each ASCII character. It is faster than a map. For Unicode text use a `HashMap`.

`int left = 0, best = 0;` starts the window at the beginning, with no answer yet.

`for (int right = 0; ...)` moves the right edge one step at a time, so every character enters the window once.

`count[s.charAt(right)]++;` records that the new character is now inside.

`while (count[s.charAt(right)] > 1)` checks the rule. Only the character we just added can have become a duplicate, so it is the only one we check.

`count[s.charAt(left++)]--;` removes the leftmost character and then moves `left`. We keep doing this until the older copy of the repeated character has gone.

`best = Math.max(best, right - left + 1);` measures the window, which is now valid. The `+ 1` is needed because both ends are included.

### What to say in the interview

"Although there is a loop inside a loop, `left` only ever moves forward. Across the whole run it moves at most n times, so the total work is O(n)." Interviewers often ask exactly this, so be ready for it.

**Cost:** O(n), because each index enters and leaves once.
**Watch out:** with negative numbers, a sum window does not work. Use prefix sum with a HashMap.
**Follow-up:** "Count the subarrays with exactly k distinct values." Answer: atMost(k) - atMost(k - 1).

### Sample interview question

Find the length of the smallest subarray of positive numbers whose sum is at least S.

```
Input: [2, 3, 1, 2, 4, 3], S = 7
Output: 2   (the part [4, 3])
```

### Step by step

| Window when sum first reaches 7 | Length | Then shrink to |
|---|---|---|
| [2,3,1,2] = 8 | 4 | [3,1,2] = 6 |
| [3,1,2,4] = 10 | 4, then [1,2,4] = 7 gives 3 | [2,4] = 6 |
| [2,4,3] = 9 | 3, then [4,3] = 7 gives 2 | [3] = 3 |

### Other ways it is asked

- Fixed size k: add the new element and subtract the one leaving.
- Replace at most k characters to get one repeated letter: window size minus the top count must be at most k.
- Permutation inside a string: compare letter counts of a window of the same length.

### 🚀 Real-world example: your longest no-repeat playlist

A music app logs the songs you played. What is the longest run of songs without hearing any song twice?

```java
import java.util.*;

public class Playlist {
    public static void main(String[] args) {
        String[] plays = {"Kesariya", "Believer", "Tum Hi Ho", "Believer", "Senorita", "Kesariya"};
        Map<String, Integer> lastSeen = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < plays.length; right++) {
            Integer previous = lastSeen.put(plays[right], right);
            if (previous != null && previous >= left) {
                left = previous + 1;                     // jump past the old copy
            }
            best = Math.max(best, right - left + 1);
        }
        System.out.println("Longest fresh run: " + best);
    }
}
```

**Output**

```
Longest fresh run: 4
```

**Why this output:** The run Tum Hi Ho, Believer, Senorita, Kesariya has four different songs. The second Believer is what forces the window to drop everything up to the first one.

## 4. Prefix Sum

### 🛣️ The road-trip fuel bragging

Your dashboard shows only the total distance since home. A friend asks, "How far did we drive between lunch and tea?" You do not replay the journey. Tea reading minus lunch reading, done. Keep the readings and you can answer a hundred such questions while eating chips.

> 🎮 **Your turn:** Readings at each stop: 0, 40, 95, 130, 200. Distance from stop 1 to stop 3?

<details><summary>Reveal answer</summary>

130 - 40 = 90.

</details>

**Idea.** Store running totals once. Any range sum is then one subtraction.

**Spot it when you read:** "many queries", "sum from l to r", "subarray sum equals k", "balance point".

**How it is asked**
- Answer q range-sum queries on a fixed array.
- Find the index where the left sum equals the right sum.
- Count subarrays with sum k.
- Sum of any rectangle in a matrix (2D prefix sum).
- How much was sold between day l and day r, asked thousands of times?
- How many subarrays have an even sum?
- Longest stretch with equal numbers of wins and losses.
- Where can you split an array so both halves weigh the same?
- Product of all elements except the current one (prefix and suffix products).

```java
long[] p = new long[n + 1];
for (int i = 0; i < n; i++) p[i + 1] = p[i] + a[i];
long sum = p[r + 1] - p[l];                            // a[l..r], 0-based

// count subarrays with sum k
Map<Long, Integer> seen = new HashMap<>(Map.of(0L, 1));
long running = 0, count = 0;
for (int x : a) {
    running += x;
    count += seen.getOrDefault(running - k, 0);
    seen.merge(running, 1, Integer::sum);
}
```

### Understanding it properly

Think of milestones on a highway. To know the distance between the 40 km stone and the 95 km stone, you do not measure the road again. You subtract: 95 - 40 = 55. A prefix sum array is a set of milestones for an array: `p[i]` is the total of the first i elements.

For `a = [3, 1, 4, 2]` the prefix array is `p = [0, 3, 4, 8, 10]`. The sum from index 1 to index 2 is `p[3] - p[1] = 8 - 3 = 5`, which is indeed 1 + 4. Without it, each query walks the range and costs O(n). With q queries that is O(n * q). With it, you pay O(n) once and O(1) per query.

The second use is deeper. A subarray has sum k exactly when `runningNow - runningEarlier = k`, that is, when some earlier running total equals `runningNow - k`. So while walking the array, you only ask a hash map how many earlier totals had that value. The idea also works for counts, XOR and remainders.

### How to think when you see a new question

1. Are there many questions about ranges of an array that does not change?
2. Or does the question ask to count or find subarrays with some exact total, possibly with negative numbers?
3. What should the running value be: a sum, a count of ones, `+1 / -1` for two kinds, or a remainder?
4. What must the empty prefix be? Almost always 0, seen once (for counting) or at index -1 (for longest length).
5. Can the total exceed 2 billion? Then use `long`.

### The code, line by line

`long[] p = new long[n + 1];` makes one more slot than the array. `p[0]` stays 0 and saves you a special case for ranges that start at index 0.

`p[i + 1] = p[i] + a[i];` builds each milestone from the previous one.

`long sum = p[r + 1] - p[l];` takes everything up to and including `r` and removes everything before `l`.

`new HashMap<>(Map.of(0L, 1))` starts the counting version with "a total of 0 has been seen once". Without it you would miss every subarray that begins at the first element.

`running += x;` is the total from the start up to the current element.

`count += seen.getOrDefault(running - k, 0);` counts all earlier cut points that leave a piece of sum exactly k ending here.

`seen.merge(running, 1, Integer::sum);` then records the current total. The order matters: if k is 0 and you record first, you count empty subarrays.

### What to say in the interview

"A sliding window needs the sum to move in one direction, which fails with negatives. Prefix sums with a hash map do not care about signs, and run in O(n) time and O(n) space."

**Cost:** O(n) to build, O(1) per query.
**Watch out:** use `long`. Keep the extra 0 at the start.
**Follow-up:** "What if values change between queries?" Use a Fenwick tree (pattern 25).

### Sample interview question

Return the index where the sum on the left equals the sum on the right, or -1.

```
Input: [1, 7, 3, 6, 5, 6]
Output: 3
```

### Step by step

Total = 28. At each index, right = total - left - a[i].

| i | left | right | Equal? |
|---|---|---|---|
| 0 | 0 | 27 | no |
| 1 | 1 | 20 | no |
| 2 | 8 | 17 | no |
| 3 | 11 | 11 | yes |

### Other ways it is asked

- Longest subarray with equal 0s and 1s: treat 0 as -1 and store the first place of each prefix.
- Subarray sum divisible by k: count equal remainders of the prefix.
- 2D: `P[r][c] = a + P[up] + P[left] - P[diagonal]`.

### 🚀 Real-world example: the cricket overs question

You have the runs scored in each over. Commentators keep asking "how many runs between over a and over b?".

```java
public class CricketOvers {
    public static void main(String[] args) {
        int[] runs = {8, 12, 4, 15, 6, 18, 9};           // overs 1 to 7
        int[] total = new int[runs.length + 1];
        for (int i = 0; i < runs.length; i++) {
            total[i + 1] = total[i] + runs[i];
        }
        int[][] questions = {{1, 3}, {4, 6}, {2, 7}};
        for (int[] q : questions) {
            System.out.println("Overs " + q[0] + "-" + q[1] + ": " + (total[q[1]] - total[q[0] - 1]));
        }
    }
}
```

**Output**

```
Overs 1-3: 24
Overs 4-6: 39
Overs 2-7: 64
```

**Why this output:** The running totals are 0, 8, 20, 24, 39, 45, 63, 72. Each answer is one subtraction, for example overs 4 to 6 is 63 - 24 = 39.

## 5. Difference Array

### 🎈 The party balloon prank

You must tell every guest from seat 3 to seat 900 to stand up. Shouting at each one is exhausting. So you stick a flag "STAND" at seat 3 and "SIT" at seat 901. A helper walks the row once and follows the latest flag. A thousand pranks, two flags each, one walk.

> 🎮 **Your turn:** 5 seats. Add 2 to seats 1..3 and add 5 to seats 3..5. What does seat 3 get?

<details><summary>Reveal answer</summary>

7.

</details>

**Idea.** To add v to every element from l to r, mark only the two ends. One prefix sum at the end applies all updates.

**Spot it when you read:** "add to every element in the range", "many updates, read at the end", "bookings".

**How it is asked**
- Flight bookings: seats booked on flights first to last.
- Array manipulation: largest value after m range additions.
- Car pooling: does the car ever exceed its capacity?
- Each event adds visitors from hour a to hour b. Which hour is busiest?
- Apply many salary raises to ranges of employees, then print all salaries.
- Which point on a line is covered by the most intervals?
- Shift each letter in many ranges of a string.
- Can one bus of fixed capacity serve all trips?

```java
long[] diff = new long[n + 1];
for (int[] u : updates) {                              // {l, r, v}, 0-based
    diff[u[0]] += u[2];
    diff[u[1] + 1] -= u[2];
}
long running = 0, max = Long.MIN_VALUE;
for (int i = 0; i < n; i++) {
    running += diff[i];
    max = Math.max(max, running);
}
```

### Understanding it properly

Suppose you must give 5 rupees to everyone standing from position 2 to position 100,000. Walking down the line and handing out coins takes 99,999 steps, and if there are 100,000 such orders the total is far too slow. Instead, put a note at position 2 saying "from here on, +5" and another at position 100,001 saying "from here on, -5". Each order now takes two steps. When all orders are in, walk the line **once**, keeping a running total of the notes, and give each person what the total says.

That array of notes is the difference array. It is the reverse of the prefix sum: the difference array stores **changes**, and a prefix sum over it turns the changes back into values. If the array already has starting values, add the running total to the original value at each index.

The limitation is important. It works when all updates happen first and reading happens afterwards. If the question mixes them, you need a Fenwick tree or a segment tree.

### How to think when you see a new question

1. Is something added to a whole continuous range, many times?
2. Are the answers needed only after all updates?
3. Are positions 0-based or 1-based, and is the right end included? For a car trip, a passenger who leaves at stop 5 does not occupy the seat from 5 onwards, so subtract at 5 and not at 6.
4. How large can the totals get? Use `long`.
5. If positions are huge (times up to 10^9), use a `TreeMap` of changes in place of an array.

### The code, line by line

`long[] diff = new long[n + 1];` creates the notes, with one spare place so that `r + 1` never goes out of bounds.

`for (int[] u : updates)` processes each order of the form left, right, value.

`diff[u[0]] += u[2];` says that from position `l` onwards, the values go up by `v`.

`diff[u[1] + 1] -= u[2];` says that after `r`, the increase stops. It is `r + 1`, not `r`, because `r` itself must still receive it.

`running += diff[i];` adds up all the notes seen so far, giving the true value at position `i`.

`max = Math.max(max, running);` answers the common question "what is the largest value at the end?".

### What to say in the interview

"Applying each update directly is O(n) per update, O(n * m) in total. I only mark the two boundaries, which is O(1) per update, and rebuild with one pass, so O(n + m)."

**Cost:** O(n + m) instead of O(n * m).
**Watch out:** size n + 1, so that r + 1 is a valid index.
**Follow-up:** "What if queries come between updates?" Use a segment tree or Fenwick tree.

### Sample interview question

There are n flights. Each booking (first, last, seats) reserves seats on every flight in that range. Return the seats per flight.

```
Input: n = 5, bookings (1,2,10), (2,3,20), (2,5,25)
Output: 10 55 45 25 25
```

### Step by step

| Flight | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|
| difference | 10 | 45 | -10 | -20 | 0 | -25 |
| running total | 10 | 55 | 45 | 25 | 25 | |

### Other ways it is asked

- Car pooling: add passengers at pickup, remove at drop, check the running total.
- Busiest moment: +1 at each start, -1 after each end.
- 2D rectangle updates: mark the four corners, then take a 2D prefix sum.

### 🚀 Real-world example: hotel rooms during a festival

A hotel receives group bookings, each saying "from day a to day b we need k rooms". On which day is it busiest?

```java
public class FestivalRooms {
    public static void main(String[] args) {
        int days = 7;
        int[][] bookings = {{1, 3, 20}, {2, 5, 35}, {3, 4, 15}, {6, 7, 50}};  // from, to, rooms
        int[] change = new int[days + 2];
        for (int[] b : bookings) {
            change[b[0]] += b[2];
            change[b[1] + 1] -= b[2];
        }
        int rooms = 0, busiestDay = 1, most = 0;
        for (int day = 1; day <= days; day++) {
            rooms += change[day];
            if (rooms > most) {
                most = rooms;
                busiestDay = day;
            }
        }
        System.out.println("Day " + busiestDay + " needs " + most + " rooms");
    }
}
```

**Output**

```
Day 3 needs 70 rooms
```

**Why this output:** Day by day the rooms are 20, 55, 70, 50, 35, 50, 50. On day 3 all of the first three groups are staying: 20 + 35 + 15.

## 6. Binary Search

### 🎯 The number guessing duel

Your cousin thinks of a number from 1 to 1000 and dares you to find it. Guess 1, 2, 3 and you lose face. Guess 500! "Higher." 750! "Lower." In at most 10 guesses you win, and your cousin thinks you read minds.

> 🎮 **Your turn:** How many guesses at most for 1 to 1,000,000?

<details><summary>Reveal answer</summary>

20.

</details>

**Idea.** Look at the middle and throw away the half that cannot hold the answer.

**Spot it when you read:** "sorted", "first or last position", "rotated", "O(log n)".

**How it is asked**
- First and last position of a value.
- Search in a rotated sorted array.
- First bad version.
- Peak element.
- In which version did the bug first appear?
- How many elements are smaller than x?
- Find the value in a list of unknown length.
- Find the single element in a sorted array where all others appear twice.
- Which insert position keeps the array sorted?

```java
// first index with a[i] >= x  (returns a.length if none)
int low = 0, high = a.length;
while (low < high) {
    int mid = low + (high - low) / 2;                  // no overflow
    if (a[mid] < x) low = mid + 1;
    else high = mid;
}
```

### Understanding it properly

When you look for a word in a paper dictionary, you do not start at page 1. You open the middle, see whether your word comes before or after, and throw away half the book. Then you do the same with what remains. A million items need only about 20 looks, because 2^20 is just over a million.

The deeper idea is not "sorted array" but "**a yes/no property that changes only once**". For "first element >= x", the answers along a sorted array look like `no no no yes yes yes`. Binary search finds the first `yes`. Once you see it this way, the same template covers first and last position, first bad version, peak element and search on answer.

### How to think when you see a new question

1. What is the property that is false on one side and true on the other?
2. What are the smallest and largest possible answers, including "not found"?
3. When `mid` satisfies the property, keep it (`high = mid`). When it does not, discard it (`low = mid + 1`).
4. When the loop ends, `low == high`. What does it point to, and do you need to verify it?
5. Trace arrays of length 1 and 2 by hand.

### The code, line by line

`int low = 0, high = a.length;` sets the range of possible answers. `high` is `a.length`, not `a.length - 1`, because it is possible that every element is smaller than x.

`while (low < high)` continues while more than one candidate remains.

`int mid = low + (high - low) / 2;` finds the middle. Writing `(low + high) / 2` can overflow when both numbers are large.

`if (a[mid] < x) low = mid + 1;` says `mid` is too small, and so is everything on its left, so all of it goes.

`else high = mid;` says `mid` is large enough, but an earlier element might be too, so `mid` stays as a candidate.

### What to say in the interview

"Each comparison halves the search space, so it is O(log n). I am looking for the first position where the condition becomes true, and my loop keeps that position inside `[low, high]` at all times." That last sentence is called the invariant, and stating it shows you did not just memorise the code.

**Cost:** O(log n).
**Watch out:** off-by-one errors and endless loops. Test with 1 and 2 elements. `Arrays.binarySearch` does not promise the first of equal values.
**Follow-up:** "Count how many times x appears." Do lowerBound(x + 1) - lowerBound(x).

### Sample interview question

Find the position of a target in a sorted array that was rotated. Values are distinct.

```
Input: [4, 5, 6, 7, 0, 1, 2], target 0
Output: 4
```

### Step by step

| low | high | mid value | Which half is sorted | Go |
|---|---|---|---|---|
| 0 | 6 | 7 | left (4..7), 0 not inside | right |
| 4 | 6 | 1 | left (0..1), 0 inside | left |
| 4 | 4 | 0 | found | |

### Other ways it is asked

- Minimum of a rotated array: compare the middle with the last element.
- Integer square root: search the largest x with x * x <= n.
- Search a sorted matrix: treat it as one long array, row = mid / columns.

### 🚀 Real-world example: which app update broke it?

Versions 1 to 20 were released. Once a bug appears, every later version has it. Testing one version takes an hour, so find the first bad one with as few tests as possible.

```java
public class FirstBadVersion {
    static boolean isBad(int version) {
        return version >= 14;                            // pretend this is the real test
    }

    public static void main(String[] args) {
        int low = 1, high = 20, tests = 0;
        while (low < high) {
            int mid = low + (high - low) / 2;
            tests++;
            if (isBad(mid)) high = mid;
            else low = mid + 1;
        }
        System.out.println("First bad version: " + low + " after " + tests + " tests");
    }
}
```

**Output**

```
First bad version: 14 after 4 tests
```

**Why this output:** It tests versions 10 (good), 15 (bad), 13 (good) and 14 (bad). Testing one by one would have taken 14 hours.

## 7. Binary Search on Answer

### 🍕 The greedy pizza chef

Your pizza shop must bake all orders before closing. A giant oven costs a fortune and a tiny one is too slow. Which is the **smallest** oven that still finishes in time? You cannot calculate it, but you can try a size and see. Works? Try smaller. Fails? Go bigger. You are bargaining with the universe.

> 🎮 **Your turn:** Orders 4, 4, 4 pizzas, 2 rounds allowed, orders cannot be split. Smallest oven?

<details><summary>Reveal answer</summary>

8.

</details>

**Idea.** You cannot compute the best value directly, but you can check "is value X good enough?". If every value above a point is good (or bad), binary search on X.

**Spot it when you read:** "minimize the maximum", "maximize the minimum", "smallest speed or capacity so that...".

**How it is asked**
- Koko eating bananas: slowest speed that finishes in h hours.
- Smallest ship capacity to deliver in d days.
- Split an array into k parts with the smallest largest sum.
- Place cows in stalls so the closest two are as far apart as possible.
- What is the slowest printer speed that finishes all jobs by the deadline?
- Divide chapters among k readers so the busiest reads as little as possible.
- Fewest days until m bouquets can be made.
- Place k routers so the worst distance to a house is smallest.
- Cut ropes into at least k pieces of the longest possible length.

```java
// smallest capacity that ships all packages within days
int low = Arrays.stream(w).max().getAsInt();
int high = Arrays.stream(w).sum();
while (low < high) {
    int mid = low + (high - low) / 2;
    int used = 1, load = 0;
    for (int x : w) {
        if (load + x > mid) { used++; load = 0; }
        load += x;
    }
    if (used <= days) high = mid;                      // works, try smaller
    else low = mid + 1;
}
```

### Understanding it properly

Some questions ask for the best value of something that is hard to calculate directly, but easy to **test**. You cannot write a formula for Koko's slowest eating speed. But if someone tells you "speed 5", you can easily count the hours and say yes or no. And if speed 5 is fast enough, every faster speed is also fast enough. So the answers line up as `no no no yes yes yes`, and binary search finds the first `yes`.

Notice that you are not searching the input array at all. You are searching the **range of possible answers**. The input is only used inside the check.

"Minimize the maximum" and "maximize the minimum" are the classic signals. In the first, a bigger limit makes the check easier, so look for the smallest limit that passes. In the second, a bigger gap makes the check harder, so look for the largest gap that passes.

### How to think when you see a new question

1. What single number am I being asked for? Call it X.
2. If X is fixed, can I check it with one simple greedy pass?
3. Does a larger X always make the check easier (or always harder)? If not, this pattern does not apply.
4. What is a definitely safe lower limit and upper limit?
5. Am I looking for the first yes or the last yes? That decides how `mid` is rounded.

### The code, line by line

`int low = Arrays.stream(w).max().getAsInt();` sets the smallest sensible capacity. Anything less could not carry the heaviest package at all.

`int high = Arrays.stream(w).sum();` is a capacity that surely works, since everything goes on day one.

`while (low < high)` narrows the range until one capacity is left.

`int used = 1, load = 0;` begins the simulation: one day in use and nothing loaded.

`if (load + x > mid) { used++; load = 0; }` starts a new day when the next package does not fit. Filling each day as much as possible is the greedy choice, and it gives the fewest days.

`load += x;` puts the package on the current day.

`if (used <= days) high = mid;` means `mid` is good enough, and we try to find something smaller. Otherwise `low = mid + 1`.

### What to say in the interview

"The answer is monotonic: if capacity C works, C + 1 also works. Each check is O(n) and there are O(log(sum)) checks, so the total is O(n log(sum))."

**Cost:** O(n log(range)).
**Watch out:** choose limits that surely contain the answer. For "maximize the minimum", use `mid = low + (high - low + 1) / 2`.
**Follow-up:** "Prove that binary search is valid." Show that if X works, every larger X works too.

### Sample interview question

Koko has piles of bananas and h hours. Each hour she eats up to k from one pile. Find the smallest k that finishes in time.

```
Input: piles [3, 6, 7, 11], h = 8
Output: 4
```

### Step by step

Hours needed at speed k is the sum of ceil(pile / k).

| low | high | k | Hours | Result |
|---|---|---|---|---|
| 1 | 11 | 6 | 6 | works, high = 6 |
| 1 | 6 | 3 | 10 | too slow, low = 4 |
| 4 | 6 | 5 | 8 | works, high = 5 |
| 4 | 5 | 4 | 8 | works, high = 4 |

### Other ways it is asked

- Split array into k parts with smallest largest sum: same check as shipping packages.
- Aggressive cows: check if cows fit with gap d, search the largest d.
- Kth smallest in a multiplication table: count how many are <= x.

### 🚀 Real-world example: the delivery truck dilemma

Parcels must leave the warehouse in the given order within 3 days. What is the smallest truck that manages it?

```java
public class SmallestTruck {
    static int daysNeeded(int[] parcels, int capacity) {
        int days = 1, load = 0;
        for (int weight : parcels) {
            if (load + weight > capacity) {
                days++;
                load = 0;
            }
            load += weight;
        }
        return days;
    }

    public static void main(String[] args) {
        int[] parcels = {4, 8, 5, 6, 3, 7, 2};
        int low = 8, high = 35;                          // heaviest parcel, sum of all
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (daysNeeded(parcels, mid) <= 3) high = mid;
            else low = mid + 1;
        }
        System.out.println("Smallest truck: " + low + " kg");
    }
}
```

**Output**

```
Smallest truck: 12 kg
```

**Why this output:** With 12 kg the days are [4, 8], [5, 6] and [3, 7, 2], with loads 12, 11 and 12. With 11 kg the 4 and the 8 no longer fit together, and the parcels need 5 days.

## 8. Kadane's Algorithm

### 🎢 The mood rollercoaster

Each hour of your day scores happiness: +3 free food, -5 surprise test, +4 cricket win. Which unbroken stretch was the best part of your day? If the past has dragged your mood below zero, forget it and start fresh. Kadane is basically good life advice.

> 🎮 **Your turn:** Scores 2, -5, 4, -1, 3. Best stretch?

<details><summary>Reveal answer</summary>

4, -1, 3 = 6.

</details>

**Idea.** At each element choose: extend the previous subarray, or start a new one here.

**Spot it when you read:** "maximum sum contiguous subarray", "best profit in a continuous period".

**How it is asked**
- Maximum subarray sum, also with the start and end positions.
- Maximum sum in a circular array.
- Flip one segment of bits to get the most ones.
- Best day to buy and sell a stock (on daily differences).
- What was the best run of profit and loss days in a row?
- Find the worst losing streak (minimum subarray).
- Maximum sum if you may delete one element.
- Largest absolute value of any subarray sum.
- Longest turbulent or alternating run (same extend-or-restart idea).

```java
long current = a[0], best = a[0];
for (int i = 1; i < a.length; i++) {
    current = Math.max(a[i], current + a[i]);
    best = Math.max(best, current);
}
```

### Understanding it properly

Walk along the array carrying a bag that holds the sum of your current run. At each new number you have only two sensible choices: **add it to the bag**, or **empty the bag and start again from this number**. If the bag holds a negative total, carrying it forward can only make the next sum smaller, so you drop it.

Kadane's algorithm is really a tiny dynamic programming solution. `current` means "the best sum of a subarray that **ends exactly here**". That is easy to compute from the previous one. The overall answer is the largest of these, because every subarray ends somewhere. Brute force checks all start and end pairs in O(n^2); this needs one pass.

### How to think when you see a new question

1. Is it about a contiguous part, and do we want the maximum or minimum total?
2. Can the question be turned into one? "Best time to buy and sell" becomes Kadane on the daily price differences. "Flip a segment of bits" becomes Kadane where a 0 counts +1 and a 1 counts -1.
3. Is an empty subarray allowed? If yes, the answer is never below 0. If no, initialise with the first element.
4. Do you need the positions? Then remember where the current run started.

### The code, line by line

`long current = a[0], best = a[0];` starts both from the first element. Starting at 0 would report 0 for `[-5, -2]`, although the right answer is -2.

`for (int i = 1; ...)` begins at the second element, since the first is already used.

`current = Math.max(a[i], current + a[i]);` is the decision. The left option starts a new run here; the right option extends the old one.

`best = Math.max(best, current);` remembers the highest value `current` ever had, even if it falls later.

### What to say in the interview

"At every index I keep the best subarray ending there. It either extends the previous one or starts fresh. That is O(n) time and O(1) space." If asked for maximum product, explain that you keep both a maximum and a minimum, because multiplying two negatives gives a large positive.

**Cost:** O(n) time, O(1) space.
**Watch out:** start with `a[0]`, not 0, or an all-negative array gives the wrong answer.
**Follow-up:** "Maximum product subarray." Keep both the largest and smallest product, since a negative number swaps them.

### Sample interview question

Return the largest sum of any non-empty contiguous subarray.

```
Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
Output: 6   (the part [4, -1, 2, 1])
```

### Step by step

| x | -2 | 1 | -3 | 4 | -1 | 2 | 1 | -5 | 4 |
|---|---|---|---|---|---|---|---|---|---|
| current | -2 | 1 | -2 | 4 | 3 | 5 | 6 | 1 | 5 |
| best | -2 | 1 | 1 | 4 | 4 | 5 | 6 | 6 | 6 |

### Other ways it is asked

- Also return the positions: remember where the current run started.
- Circular array: answer is max(normal, total - minimum subarray), unless all are negative.
- Largest sum rectangle in a matrix: fix two rows, run Kadane on column sums.

### 🚀 Real-world example: the best streak of your trading game

A game shows your profit or loss for each day. Find the unbroken stretch of days with the highest total, and which days it covers.

```java
public class BestStreak {
    public static void main(String[] args) {
        int[] profit = {-3, 5, -2, 6, -9, 4, 3};
        int current = profit[0], best = profit[0];
        int start = 0, bestStart = 0, bestEnd = 0;
        for (int day = 1; day < profit.length; day++) {
            if (current < 0) {                           // the past only hurts
                current = profit[day];
                start = day;
            } else {
                current += profit[day];
            }
            if (current > best) {
                best = current;
                bestStart = start;
                bestEnd = day;
            }
        }
        System.out.println("Days " + (bestStart + 1) + " to " + (bestEnd + 1) + " earned " + best);
    }
}
```

**Output**

```
Days 2 to 4 earned 9
```

**Why this output:** Days 2, 3 and 4 give 5 - 2 + 6 = 9. The loss of 9 on day 5 wipes the run out, and the last two days reach only 7.

## 9. Monotonic Stack

### 🦒 The giraffe queue

Animals line up and each one asks, "Who is the first animal behind me taller than I am?" Short ones wait, craning their necks. Then a giraffe strolls in and in one go every shorter animal shouts "Found mine!" and leaves. The ones still waiting stay neatly ordered by height.

> 🎮 **Your turn:** Heights 2, 1, 3. Next taller for each?

<details><summary>Reveal answer</summary>

3, 3, none.

</details>

**Idea.** Keep a stack of elements still waiting for an answer. A new element answers every smaller (or bigger) one on top.

**Spot it when you read:** "next greater", "previous smaller", "how many days until warmer", "span".

**How it is asked**
- Next greater element.
- Daily temperatures.
- Stock span.
- Largest rectangle in a histogram.
- For each share price, how many days back was it last higher?
- How many people can each person in a queue see?
- Which building blocks the view of the sunset?
- Delete k digits to make the smallest number.
- How much rain is trapped between bars?

```java
int[] answer = new int[n];
Arrays.fill(answer, -1);
Deque<Integer> stack = new ArrayDeque<>();             // indices
for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && a[stack.peek()] < a[i]) answer[stack.pop()] = a[i];
    stack.push(i);
}
```

### Understanding it properly

Imagine people waiting in a queue for someone taller to arrive. Each new arrival looks at the most recent waiting person. If the newcomer is taller, that person is satisfied and leaves, and the newcomer looks at the next one. When the newcomer finds someone taller than themselves, they stop and join the queue at that end. Because the last to join is the first to be checked, this is a **stack**.

The waiting people are always in decreasing order of height, which is why it is called monotonic. You never need to look deeper once you meet someone taller, since everyone below is taller still.

To find next **smaller** elements, flip the comparison so the stack increases. To find **previous** greater or smaller, read the top of the stack just before pushing the current element.

### How to think when you see a new question

1. Does each element need the nearest element on one side that is bigger or smaller?
2. Next or previous? Greater or smaller? Strictly, or are equals allowed?
3. Store indices, so that you can compute distances and widths.
4. What is the answer for elements that never get popped?
5. For histograms: when a bar is popped, the current index is its right boundary and the new top is its left boundary.

### The code, line by line

`int[] answer = new int[n]; Arrays.fill(answer, -1);` assumes there is no greater element until we find one.

`Deque<Integer> stack = new ArrayDeque<>();` is the recommended stack in Java; the old `Stack` class is slower.

`for (int i = 0; i < n; i++)` reads the elements from left to right.

`while (!stack.isEmpty() && a[stack.peek()] < a[i])` asks whether the current value answers the element on top. Check `isEmpty` first, or `peek` returns `null` and the code crashes.

`answer[stack.pop()] = a[i];` gives that waiting element its answer and removes it.

`stack.push(i);` puts the current index on the stack to wait.

### What to say in the interview

"There is a loop inside a loop, but every index is pushed exactly once and popped at most once, so the total is at most 2n operations, which is O(n)."

**Cost:** O(n), as each index is pushed and popped once.
**Watch out:** store indices, not values. Decide between `<` and `<=` for equal elements.
**Follow-up:** "The array is circular." Loop to 2n and use `i % n`.

### Sample interview question

For each day's temperature, how many days until a warmer one? Use 0 if none.

```
Input: [73, 74, 75, 71, 69, 72, 76, 73]
Output: 1 1 4 2 1 1 0 0
```

### Step by step

| Day read | Days popped | Stack after (day:temp) |
|---|---|---|
| 0:73 | none | 0:73 |
| 1:74 | 0 | 1:74 |
| 2:75 | 1 | 2:75 |
| 3:71 | none | 2:75, 3:71 |
| 4:69 | none | 2:75, 3:71, 4:69 |
| 5:72 | 4, 3 | 2:75, 5:72 |
| 6:76 | 5, 2 | 6:76 |
| 7:73 | none | 6:76, 7:73 |

### Other ways it is asked

- Previous smaller element: look at the top before pushing.
- Remove k digits to get the smallest number: pop bigger digits.
- Sum of subarray minimums: find how far each element is the minimum on both sides.

### 🚀 Real-world example: the stock price "span"

A trading app shows, for each day, how many days in a row (ending today) the price was not higher than today's price.

```java
import java.util.*;

public class StockSpan {
    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        Deque<Integer> higher = new ArrayDeque<>();      // days with higher prices
        for (int day = 0; day < price.length; day++) {
            while (!higher.isEmpty() && price[higher.peek()] <= price[day]) {
                higher.pop();
            }
            int span = higher.isEmpty() ? day + 1 : day - higher.peek();
            System.out.print(span + " ");
            higher.push(day);
        }
    }
}
```

**Output**

```
1 1 1 2 1 4 6
```

**Why this output:** On the last day, 85 beats every price back to day 2, so the span is 6. Only the 100 on day 1 is higher.

## 10. Monotonic Deque

### 👑 King of the hill

A game keeps only the last 3 players in the arena. A stronger newcomer instantly kicks out every weaker one, because they will expire first and can never be king. Old kings retire when their time is up. The front of the line always wears the crown.

> 🎮 **Your turn:** Powers 5, 2, 4 with window 3. Who is in the deque after 4 arrives?

<details><summary>Reveal answer</summary>

5 and 4. The 2 is kicked out.

</details>

**Idea.** A deque of indices whose values only go down. The front is the maximum of the current window.

**Spot it when you read:** "maximum (or minimum) of every window of size k".

**How it is asked**
- Sliding window maximum.
- Longest subarray where max - min is at most a limit.
- DP where each state takes the best of the last k states.
- Highest price in each rolling 7-day period.
- Longest period in which temperature varied by at most 5 degrees.
- Jump forward at most k steps and collect the best score.
- Shortest subarray with sum at least k when numbers may be negative.
- Best value of y1 + y2 + distance for points within k of each other.

```java
Deque<Integer> q = new ArrayDeque<>();
for (int i = 0; i < n; i++) {
    if (!q.isEmpty() && q.peekFirst() <= i - k) q.pollFirst();   // left the window
    while (!q.isEmpty() && a[q.peekLast()] <= a[i]) q.pollLast(); // never useful again
    q.addLast(i);
    if (i >= k - 1) System.out.print(a[q.peekFirst()] + " ");
}
```

### Understanding it properly

Picture a sports team that only keeps players who could still become captain. When a new player joins who is both **younger** and **better** than some current players, those players will never be captain: the newcomer outlasts them and outranks them. So they are dropped. Meanwhile, the current captain retires when they become too old, which means when they leave the window.

The deque holds indices whose values go from largest at the front to smallest at the back. The front is always the maximum of the current window. We add and remove at the back to keep that order, and remove at the front when an index expires. That is why a **double-ended** queue is needed.

A heap could also find each maximum, but it cannot remove the expired element cheaply, and costs O(n log n).

### How to think when you see a new question

1. Do I need a maximum or minimum of a range that only moves forward?
2. Which elements can never win again once the new one arrives?
3. When does the front leave the window?
4. From which index is the first full window ready?
5. For DP of the form "best of the previous k states plus something", the same deque works on the dp values.

### The code, line by line

`Deque<Integer> q = new ArrayDeque<>();` stores indices, so we can tell how old each candidate is.

`if (!q.isEmpty() && q.peekFirst() <= i - k) q.pollFirst();` removes the front when it falls outside the last k positions. Only one can expire per step.

`while (!q.isEmpty() && a[q.peekLast()] <= a[i]) q.pollLast();` removes all weaker candidates from the back.

`q.addLast(i);` adds the current index, which keeps the decreasing order.

`if (i >= k - 1) System.out.print(a[q.peekFirst()] + " ");` prints the maximum once the first window of size k is complete.

### What to say in the interview

"Each index enters the deque once and leaves at most once, so it is O(n) time and O(k) space. It is better than a heap because expired and useless elements are removed immediately."

**Cost:** O(n). A heap would take O(n log n).
**Watch out:** remove the expired index from the front.

### Sample interview question

Print the maximum of every window of size 3.

```
Input: [1, 3, -1, -3, 5, 3, 6, 7], k = 3
Output: 3 3 5 5 6 7
```

### Step by step

| i | value | Deque values | Printed |
|---|---|---|---|
| 0 | 1 | 1 | |
| 1 | 3 | 3 | |
| 2 | -1 | 3, -1 | 3 |
| 3 | -3 | 3, -1, -3 | 3 |
| 4 | 5 | 5 | 5 |
| 5 | 3 | 5, 3 | 5 |
| 6 | 6 | 6 | 6 |
| 7 | 7 | 7 | 7 |

### Other ways it is asked

- Window minimum: reverse the comparison.
- max - min at most limit: keep one deque for each and shrink from the left.
- Jump game with at most k steps: the deque holds the best earlier scores.

### 🚀 Real-world example: the server's peak load monitor

A dashboard receives requests per second and must show the peak of the last 3 seconds, every second.

```java
import java.util.*;

public class PeakLoad {
    public static void main(String[] args) {
        int[] load = {20, 50, 30, 10, 40, 90, 60};
        int k = 3;
        Deque<Integer> best = new ArrayDeque<>();
        for (int i = 0; i < load.length; i++) {
            if (!best.isEmpty() && best.peekFirst() <= i - k) best.pollFirst();
            while (!best.isEmpty() && load[best.peekLast()] <= load[i]) best.pollLast();
            best.addLast(i);
            if (i >= k - 1) System.out.print(load[best.peekFirst()] + " ");
        }
    }
}
```

**Output**

```
50 50 40 90 90
```

**Why this output:** The windows are [20,50,30], [50,30,10], [30,10,40], [10,40,90] and [40,90,60], and each printed number is the largest of its window.

## 11. Heap

### 🏆 The talent show with three chairs

A thousand singers, only three chairs on stage. Each new singer takes a seat, and the weakest of the four walks off. You never rank all thousand. At the end the three best are sitting, and the weakest of them is exactly the 3rd best.

> 🎮 **Your turn:** Scores arrive 7, 2, 9, 4, 8 with 3 chairs. Who is left?

<details><summary>Reveal answer</summary>

7, 8 and 9.

</details>

**Idea.** A `PriorityQueue` always gives the smallest (or largest) item in O(log n).

**Spot it when you read:** "top k", "k closest", "kth largest", "merge k sorted", "running median".

**How it is asked**
- Kth largest element.
- Top k frequent words.
- Merge k sorted lists.
- Median of a data stream (two heaps).
- Show the 10 highest scores of a live game.
- Which k points are closest to the office?
- Smash the two heaviest stones repeatedly; what remains?
- Fewest ropes-joining cost when joining two costs their total length.
- Which server becomes free first for the next request?

```java
// kth largest: keep a min-heap of size k
PriorityQueue<Integer> heap = new PriorityQueue<>();
for (int x : a) {
    heap.add(x);
    if (heap.size() > k) heap.poll();
}
int kth = heap.peek();
```

### Understanding it properly

A hospital emergency room does not treat patients in arrival order. The most serious case goes next, and new patients can arrive at any moment. A heap is that waiting room: you can add an item at any time and always take out the smallest (or largest) one quickly. It does not keep everything fully sorted, only enough to know what is on top, which is why it is cheaper than sorting again and again.

The surprising part for beginners: to find the k **largest**, use a **min**-heap. Think of a club with only k seats. The weakest member sits at the door (the top). When someone new arrives and the club is over capacity, the weakest one is thrown out. At the end, the k strongest remain, and the weakest among them is exactly the kth largest.

### How to think when you see a new question

1. Do I repeatedly need the smallest or largest of a changing collection?
2. Do I need all of it sorted, or only the top few?
3. What should be compared: the value, a frequency, a distance, an end time?
4. How large may the heap grow? Limiting it to k saves time and memory.
5. For a median, use two heaps, one for each half.

### The code, line by line

`PriorityQueue<Integer> heap = new PriorityQueue<>();` creates a min-heap. For a max-heap pass `Collections.reverseOrder()`.

`for (int x : a)` feeds the elements in one by one, so this also works for a stream.

`heap.add(x);` inserts the value and lets it move to its correct level.

`if (heap.size() > k) heap.poll();` removes the smallest whenever there are more than k items.

`int kth = heap.peek();` looks at the top without removing it.

### What to say in the interview

"Sorting costs O(n log n). A heap of size k costs O(n log k) and only O(k) memory, which matters when n is huge and k is small. If I only need it once and may reorder the array, quickselect is O(n) on average."

**Cost:** O(n log k).
**Watch out:** Java's default is a min-heap. For a max-heap use `Collections.reverseOrder()`. Avoid `(a, b) -> a - b`, which can overflow.
**Follow-up:** "Can you do better on average?" Quickselect, O(n) on average.

### Sample interview question

Return the k most frequent numbers.

```
Input: [1, 1, 1, 2, 2, 3], k = 2
Output: 1 2
```

### Step by step

1. Count with a map: 1 -> 3, 2 -> 2, 3 -> 1.
2. Add each number to a min-heap ordered by count.
3. When the heap holds more than 2, remove the smallest count (number 3).
4. The heap now holds 1 and 2.

### Other ways it is asked

- K closest points: max-heap of size k on distance.
- Running median: a max-heap for the low half, a min-heap for the high half, sizes differ by at most 1.
- Task scheduler: always run the task with the most copies left.

### 🚀 Real-world example: trending hashtags

Show the 2 most used hashtags from a stream of posts.

```java
import java.util.*;

public class Trending {
    public static void main(String[] args) {
        String[] tags = {"#ipl", "#food", "#ipl", "#exam", "#food", "#ipl"};
        Map<String, Integer> count = new HashMap<>();
        for (String tag : tags) count.merge(tag, 1, Integer::sum);

        PriorityQueue<String> top = new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));
        for (String tag : count.keySet()) {
            top.add(tag);
            if (top.size() > 2) top.poll();              // drop the least popular
        }
        List<String> result = new ArrayList<>();
        while (!top.isEmpty()) result.add(0, top.poll());
        System.out.println("Trending: " + result);
    }
}
```

**Output**

```
Trending: [#ipl, #food]
```

**Why this output:** #ipl appears 3 times, #food twice and #exam once, so #exam is the one pushed out of the two-seat heap.

## 12. Merge Intervals

### 📅 The overbooked birthday

Friends send their free-to-party times and they overlap all over the place. Line them up by start time and start gluing: if the next one starts before your glued block ends, stick it on. Suddenly a messy group chat becomes a clean timetable.

> 🎮 **Your turn:** Merge [1,4], [3,6], [8,9].

<details><summary>Reveal answer</summary>

[1,6] and [8,9].

</details>

**Idea.** Sort by start time. Each interval either overlaps the last one or begins a new block.

**Spot it when you read:** "meetings", "bookings", "overlap", "free time", "rooms needed".

**How it is asked**
- Merge all overlapping intervals.
- Insert a new interval.
- Fewest meeting rooms.
- Fewest intervals to remove so none overlap (sort by end).
- Show a person's busy blocks from their calendar.
- Can one person attend every meeting?
- Fewest platforms a railway station needs.
- Find the free slots common to two calendars.
- Total length covered by overlapping segments.

```java
Arrays.sort(v, (x, y) -> Integer.compare(x[0], y[0]));
List<int[]> merged = new ArrayList<>();
for (int[] cur : v) {
    int[] last = merged.isEmpty() ? null : merged.get(merged.size() - 1);
    if (last != null && cur[0] <= last[1]) last[1] = Math.max(last[1], cur[1]);
    else merged.add(cur.clone());
}
```

### Understanding it properly

Draw each meeting as a line on a clock. To find the busy periods, sort the lines by where they start and walk from left to right. You hold one "current block". If the next line begins before your block ends, they touch, so stretch the block. If it begins after, there is a gap, so the current block is finished and a new one starts.

Sorting is what makes this simple. After sorting by start, a new interval can only overlap the **latest** block, never an older one, so you do not need to compare all pairs.

Choose the sort key by the question. To **merge**, sort by start. To **keep as many non-overlapping intervals as possible**, sort by end. To **count rooms**, you care about how many are open at the same moment.

### How to think when you see a new question

1. Are the items ranges with a start and an end?
2. Do touching ranges, like [1,2] and [2,3], count as overlapping? Ask.
3. Do I want the union, a count of rooms, or the most I can keep?
4. Is one range completely inside another? `max` of the ends handles it.
5. Test an empty list and a single interval.

### The code, line by line

`Arrays.sort(v, (x, y) -> Integer.compare(x[0], y[0]));` orders the intervals by their start. `Integer.compare` is safer than subtraction, which can overflow.

`List<int[]> merged = new ArrayList<>();` will hold the finished blocks.

`int[] last = ... ;` picks the newest block, or `null` if there is none yet.

`if (last != null && cur[0] <= last[1])` checks for overlap: the new one starts before the block has ended.

`last[1] = Math.max(last[1], cur[1]);` stretches the block. `max` matters because `cur` may end earlier than the block, as in [1,10] and [2,3].

`else merged.add(cur.clone());` begins a new block. The clone stops us from changing the caller's data.

### What to say in the interview

"I sort by start, then one pass is enough because only the last block can overlap the next interval. O(n log n) for sorting and O(n) for the output."

**Cost:** O(n log n).
**Watch out:** ask whether [1,2] and [2,3] count as overlapping.
**Follow-up:** "How many rooms?" Sort starts and ends separately, or use a min-heap of end times.

### Sample interview question

Given meeting times, find the fewest rooms needed.

```
Input: [0,30], [5,10], [15,20]
Output: 2
```

### Step by step

Sort by start and keep a min-heap of end times.

| Meeting | Earliest end | Action | Rooms |
|---|---|---|---|
| [0,30] | none | new room | 1 |
| [5,10] | 30 | busy, new room | 2 |
| [15,20] | 10 | reuse that room | 2 |

### Other ways it is asked

- Insert an interval: copy those before, merge the overlapping ones, copy the rest.
- Intersection of two interval lists: two pointers, move the one that ends first.
- Employee free time: merge all, then report the gaps.

### 🚀 Real-world example: when is the meeting room free?

Given the bookings of one room between 9 and 18 o'clock, print the free slots.

```java
import java.util.*;

public class FreeSlots {
    public static void main(String[] args) {
        int[][] bookings = {{13, 14}, {9, 11}, {10, 12}, {16, 17}};
        Arrays.sort(bookings, (a, b) -> Integer.compare(a[0], b[0]));
        int freeFrom = 9;
        for (int[] b : bookings) {
            if (b[0] > freeFrom) System.out.println("Free " + freeFrom + " to " + b[0]);
            freeFrom = Math.max(freeFrom, b[1]);
        }
        if (freeFrom < 18) System.out.println("Free " + freeFrom + " to 18");
    }
}
```

**Output**

```
Free 12 to 13
Free 14 to 16
Free 17 to 18
```

**Why this output:** After sorting, the bookings 9-11 and 10-12 merge into one busy block from 9 to 12. Every gap between blocks is a free slot.

## 13. Cyclic Sort / Index Placement

### 🪑 Musical chairs with numbers

Numbers 1 to 8 burst into a room with chairs 1 to 8. The rule: go to your own chair, and whoever is sitting there swaps out. When the music stops, the chair holding the wrong guest tells you exactly who skipped the party.

> 🎮 **Your turn:** Array [3, 1, 3]. Which number from 1 to 3 is missing?

<details><summary>Reveal answer</summary>

2.

</details>

**Idea.** If values are 1 to n, value v belongs at index v - 1. Swap each value into its place, then scan for what is wrong.

**Spot it when you read:** "numbers from 1 to n", "missing", "duplicate", "O(1) extra space".

**How it is asked**
- Find the missing number.
- Find all duplicates.
- First missing positive.
- The one repeated and one missing number.
- Ticket numbers 1 to n: which one was issued twice?
- Which roll numbers are absent?
- Find the smallest positive ID not in use.
- Sort a shuffled list of 1 to n with the fewest swaps.
- Find the two missing values from 1 to n.

```java
for (int i = 0; i < n; i++) {
    while (a[i] > 0 && a[i] <= n && a[a[i] - 1] != a[i]) {
        int j = a[i] - 1;
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
for (int i = 0; i < n; i++) {
    if (a[i] != i + 1) return i + 1;                   // first missing positive
}
return n + 1;
```

### Understanding it properly

Think of a classroom where each student has a roll number from 1 to n and a chair with the same number. To find who is absent, ask everyone to sit in their own chair. The empty chairs, or chairs with the wrong person, tell you the answer. You need no extra list, because **the array itself is the set of chairs**.

This works only because the values are limited to 1..n, so every value has an obvious index, `value - 1`. You keep swapping the element at position i into its own chair until position i holds the correct value or something that cannot be placed (out of range, or its chair already has the same number).

The sorting happens in O(n), faster than ordinary sorting, because each swap puts at least one element in its final place.

### How to think when you see a new question

1. Are the values from 1 to n (or 0 to n)?
2. Is O(1) extra space requested?
3. May I change the array? If not, use a sum, XOR or cycle detection.
4. What should I do with values that do not fit?
5. After placing, what does a wrong chair mean: missing number, duplicate, or both?

### The code, line by line

`for (int i = 0; i < n; i++)` visits every chair.

`while (a[i] > 0 && a[i] <= n && a[a[i] - 1] != a[i])` has three checks: the value is positive, it is not larger than n, and its chair does not already hold the same value.

`int j = a[i] - 1;` computes the chair before anything changes. Writing the swap without this variable is a classic bug.

`int t = a[i]; a[i] = a[j]; a[j] = t;` swaps the two. The value now at `i` is new, so the `while` checks it again.

`if (a[i] != i + 1) return i + 1;` finds the first chair with the wrong number.

`return n + 1;` covers the case where every chair is correct.

### What to say in the interview

"The inner while looks expensive, but every swap seats one value permanently, so there are at most n swaps in total. That gives O(n) time and O(1) space."

**Cost:** O(n) time, O(1) space.
**Watch out:** compare values (`a[a[i] - 1] != a[i]`), or duplicates loop for ever.
**Follow-up:** "You may not change the array." Use a sum, XOR, or cycle detection.

### Sample interview question

An array holds n numbers from 1 to n. Some appear twice. Find all numbers that are missing.

```
Input: [4, 3, 2, 7, 8, 2, 3, 1]
Output: 5 6
```

### Step by step

1. Swap every value v to index v - 1 until that place already holds v.
2. The array becomes [1, 2, 3, 4, 3, 2, 7, 8].
3. Index 4 holds 3 and index 5 holds 2, so 5 and 6 are missing.

### Other ways it is asked

- Without swapping: make a[v - 1] negative to mark that v was seen.
- Single missing number from 0 to n: XOR all indices and values.
- Set mismatch: the wrong index shows both the duplicate and the missing value.

### 🚀 Real-world example: the missing exam sheet

Answer sheets are numbered 1 to 8. One was scanned twice, so another is missing. Find both without extra memory.

```java
public class MissingSheet {
    public static void main(String[] args) {
        int[] sheets = {4, 1, 7, 3, 8, 2, 4, 6};
        for (int i = 0; i < sheets.length; i++) {
            while (sheets[sheets[i] - 1] != sheets[i]) {
                int j = sheets[i] - 1;
                int t = sheets[i];
                sheets[i] = sheets[j];
                sheets[j] = t;
            }
        }
        for (int i = 0; i < sheets.length; i++) {
            if (sheets[i] != i + 1) {
                System.out.println("Scanned twice: " + sheets[i] + ", missing: " + (i + 1));
            }
        }
    }
}
```

**Output**

```
Scanned twice: 4, missing: 5
```

**Why this output:** Every sheet moves to its own position. Position 5 has no sheet 5 to take it, so the spare 4 is left sitting there.

## 14. Fast and Slow Pointers

### 🐇 The hare and the tortoise rematch

The tortoise walks one step, the hare two. On a straight track the hare vanishes into the distance. On a circular track the hare comes zooming up from behind and bumps into the tortoise. A collision is proof the track loops. No map needed.

> 🎮 **Your turn:** List 1 → 2 → 3 → 4 → 2. Is there a cycle, and where does it start?

<details><summary>Reveal answer</summary>

Yes, at node 2.

</details>

**Idea.** One pointer moves 1 step and another 2. In a cycle they must meet.

**Spot it when you read:** "cycle", "middle of the linked list", "happy number", "find the duplicate without changing the array".

**How it is asked**
- Does the list have a cycle, and where does it start?
- Find the middle node.
- Is the linked list a palindrome?
- Does following the next pointers ever end?
- How long is the loop?
- Where do two linked lists join?
- Reorder a list as first, last, second, second last.
- Does repeatedly jumping by the array value go round in a circle?

```java
Node slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {                                // cycle
        slow = head;
        while (slow != fast) { slow = slow.next; fast = fast.next; }
        return slow;                                   // start of the cycle
    }
}
return null;
```

### Understanding it properly

Two runners start together on a track. One is twice as fast. On a straight road, the fast one simply reaches the end first. On a circular track, the fast one comes round and **catches the slow one from behind**. So meeting means there is a loop, and reaching the end means there is none.

Why must they meet, and not jump past each other? Once both are inside the loop, the gap between them shrinks by exactly one step each turn, so it must reach zero.

To find where the loop begins: let the straight part have length F and the meeting point be a steps into a loop of length C. Slow walked F + a and fast walked twice that, and the difference must be whole loops. So F + a is a multiple of C. Therefore walking F more steps from the meeting point lands exactly on the loop start, which is why the second phase works.

### How to think when you see a new question

1. Is there a "next" step from each position: a linked list, `a[i]`, or a function such as sum of digit squares?
2. Can following it repeat forever?
3. Do I need to know only whether there is a loop, or also where it starts and how long it is?
4. For the middle of a list: when fast reaches the end, slow is halfway.

### The code, line by line

`Node slow = head, fast = head;` starts both runners at the beginning.

`while (fast != null && fast.next != null)` is needed because fast jumps two nodes. Checking only `fast` would crash on an odd-length list.

`slow = slow.next; fast = fast.next.next;` moves one and two steps.

`if (slow == fast)` compares the node objects themselves, not their values, since two different nodes may hold equal values.

`slow = head;` then both move one step at a time until they meet at the start of the loop.

`return null;` is reached only when the list ends.

### What to say in the interview

"A HashSet of visited nodes also works but uses O(n) memory. Two speeds give the same result in O(n) time and O(1) space."

**Cost:** O(n) time, O(1) space.
**Watch out:** check both `fast` and `fast.next` for null.
**Follow-up:** "Why does moving one pointer to the head find the start?" The distance from the head to the start equals the distance from the meeting point to the start, apart from whole loops.

### Sample interview question

An array of n + 1 numbers holds values 1 to n, with one repeated. Find it without changing the array, using O(1) space.

```
Input: [1, 3, 4, 2, 2]
Output: 2
```

### Step by step

Treat `i -> a[i]` as a linked list. Both pointers start at index 0; slow moves `a[slow]`, fast moves `a[a[fast]]`.

| Step | slow | fast |
|---|---|---|
| 1 | 1 | 3 |
| 2 | 3 | 4 |
| 3 | 2 | 4 |
| 4 | 4 | 4 (meet) |

Now put slow back to 0 and move both one step at a time: (1, 2), (3, 4), (2, 2). They meet at 2, the repeated value.

```java
int slow = 0, fast = 0;
do { slow = a[slow]; fast = a[a[fast]]; } while (slow != fast);
slow = 0;
while (slow != fast) { slow = a[slow]; fast = a[fast]; }
return slow;
```

### Other ways it is asked

- Happy number: the sequence of digit-square sums either reaches 1 or loops.
- Remove the nth node from the end: keep two pointers n nodes apart.
- Palindrome list: find the middle, reverse the second half, compare.

### 🚀 Real-world example: is the playlist stuck on repeat?

A player stores, for each song, which song plays next (-1 means stop). Starting from song 0, does it ever loop, and where does the loop begin?

```java
public class RepeatCheck {
    public static void main(String[] args) {
        int[] next = {1, 2, 3, 4, 2};
        int slow = 0, fast = 0;
        while (fast != -1 && next[fast] != -1) {
            slow = next[slow];
            fast = next[next[fast]];
            if (slow == fast) {
                slow = 0;
                while (slow != fast) {
                    slow = next[slow];
                    fast = next[fast];
                }
                System.out.println("Loop starts at song " + slow);
                return;
            }
        }
        System.out.println("Playlist ends normally");
    }
}
```

**Output**

```
Loop starts at song 2
```

**Why this output:** The order is 0, 1, 2, 3, 4 and then back to 2. No set of visited songs is needed, only two numbers.

## 15. Backtracking

### 🧭 The treasure maze

You explore a cave with chalk. Left tunnel: dead end. Walk back, rub the mark, try the right one. You never get lost because you always undo your last step. Every possible route gets exactly one visit, and hopeless ones are abandoned early.

> 🎮 **Your turn:** How many subsets does {🍎, 🍌, 🍇} have?

<details><summary>Reveal answer</summary>

8, including the empty basket.

</details>

**Idea.** Choose, explore, undo. Stop early when a choice can no longer work.

**Spot it when you read:** "all subsets", "all permutations", "generate every", "place N queens", "solve the Sudoku".

**How it is asked**
- Subsets and permutations.
- Combination sum.
- N-Queens.
- Word search in a grid.
- List every possible team of k players.
- All letter combinations of a phone number.
- Split a string into valid IP addresses.
- Fill a Sudoku board.
- Can the numbers be divided into k groups of equal sum?

```java
void subsets(int start, int[] a, List<Integer> path, List<List<Integer>> out) {
    out.add(new ArrayList<>(path));                    // copy it
    for (int i = start; i < a.length; i++) {
        path.add(a[i]);                                // choose
        subsets(i + 1, a, path, out);                  // explore
        path.remove(path.size() - 1);                  // undo
    }
}
```

### Understanding it properly

Imagine exploring a maze with a piece of chalk. You pick a path, walk as far as you can, and when you hit a dead end you walk back to the last junction, rub out your mark and try the next path. Backtracking is exactly this: **choose, explore, un-choose**.

All possible solutions form a tree. The root is "nothing chosen" and each branch is one more decision. Backtracking walks this tree depth first, using a single shared list for the current path. The "undo" step is what allows one list to serve every branch.

The power comes from **pruning**: as soon as a partial choice can no longer lead to a valid answer, you abandon the whole branch. Without pruning it is just brute force.

### How to think when you see a new question

1. What is one decision? "Take this number or not", "which column for this row".
2. What choices are available at this point?
3. When is the path a complete answer?
4. When can I stop early?
5. Can the same answer be built twice? Use a `start` index, or sort and skip equal values.

### The code, line by line

`void subsets(int start, ...)` takes `start` so that we only choose elements after the last chosen one. This stops [1,2] and [2,1] both appearing.

`out.add(new ArrayList<>(path));` saves a **copy**. If you add `path` itself, every saved answer later changes, and you end up with a list of empty lists.

`for (int i = start; i < a.length; i++)` tries each possible next element.

`path.add(a[i]);` makes the choice.

`subsets(i + 1, a, path, out);` explores everything that can follow it. Passing `i + 1` means each element is used once.

`path.remove(path.size() - 1);` undoes the choice, leaving the path as it was before.

### What to say in the interview

"The search tree has 2^n leaves for subsets, so exponential time is unavoidable when every answer must be listed. I keep it efficient by pruning dead branches early."

**Cost:** exponential, such as O(2^n * n) for subsets or O(n! * n) for permutations.
**Watch out:** add a copy of the path. To avoid repeated answers, sort and skip equal neighbours.
**Follow-up:** "Only count the answers." That often becomes dynamic programming.

### Sample interview question

Given distinct candidates and a target, list all combinations that add to the target. A number may be reused.

```
Input: [2, 3, 6, 7], target 7
Output: [2,2,3] and [7]
```

### Step by step

```
start (need 7)
  take 2 (need 5)
    take 2 (need 3)
      take 2 (need 1) -> dead end
      take 3 (need 0) -> save [2,2,3]
  take 3 (need 4) -> no way
  take 6 (need 1) -> dead end
  take 7 (need 0) -> save [7]
```

### Other ways it is asked

- Each number used once: recurse with i + 1 and skip equal neighbours.
- Generate valid brackets: add ( while open < n, add ) while close < open.
- Palindrome partitioning: cut only where the piece is a palindrome.

### 🚀 Real-world example: crack the forgotten PIN

You remember that your 3-digit lock uses the digits 1, 2 and 3 exactly once each. List every code to try.

```java
public class ForgottenPin {
    static void build(String code, boolean[] used) {
        if (code.length() == 3) {
            System.out.print(code + " ");
            return;
        }
        for (int digit = 1; digit <= 3; digit++) {
            if (used[digit]) continue;
            used[digit] = true;                          // choose
            build(code + digit, used);                   // explore
            used[digit] = false;                         // undo
        }
    }

    public static void main(String[] args) {
        build("", new boolean[4]);
    }
}
```

**Output**

```
123 132 213 231 312 321
```

**Why this output:** There are 3 choices for the first digit, 2 for the second and 1 for the last, so 6 codes in total.

## 16. DFS / BFS

### 🧟 Zombie island survey

A drone scans a map of islands. Each time it spots fresh land, a scout jumps down and paints every connected piece red. Painted land is ignored from then on. The number of jumps equals the number of islands. Easy mission.

> 🎮 **Your turn:** Row "1101011": how many islands?

<details><summary>Reveal answer</summary>

3.

</details>

**Idea.** Visit everything reachable from a start. Each new unvisited start is a new component.

**Spot it when you read:** "islands", "provinces", "regions", "connected", "can you reach".

**How it is asked**
- Number of islands.
- Flood fill.
- Count friend groups.
- Is the graph bipartite?
- How many separate networks are there?
- Colour a region like the paint bucket tool.
- Can every room be opened starting from room 0?
- Which cells can drain water to both oceans?
- Is there a path between two people in a friendship graph?

```java
void dfs(char[][] g, int r, int c) {
    if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
    g[r][c] = '0';                                     // mark visited
    dfs(g, r + 1, c); dfs(g, r - 1, c);
    dfs(g, r, c + 1); dfs(g, r, c - 1);
}
```

### Understanding it properly

A **graph** is just things (nodes) and links between them (edges). A grid is a graph too: each cell is a node, linked to the cells beside it. A **connected component** is a group where you can walk from any member to any other.

To count the groups, look at every node. If it has not been visited, you have found a new group, so count it and then visit **everything** reachable from it, so that none of those start a second count.

**DFS** (depth first) goes as far as possible down one path before returning, like exploring a cave with a rope. It is usually written with recursion. **BFS** (breadth first) visits all neighbours first, then their neighbours, like ripples in water. It uses a queue. For just finding groups, either works.

### How to think when you see a new question

1. What are the nodes, and what makes two of them neighbours? The graph is often hidden inside the story.
2. How do I mark a node as visited: a boolean array, or by changing the grid?
3. What do I collect during the walk: a size, a perimeter, a flag?
4. Is the graph directed? Then "connected" means something different.
5. Could the recursion go too deep?

### The code, line by line

`void dfs(char[][] g, int r, int c)` visits one cell and then spreads out from it.

`if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;` is the stopping rule. The bounds must be checked **before** reading `g[r][c]`, or the array access fails.

`g[r][c] = '0';` sinks the land so it is never visited again. Without this, two neighbouring cells would call each other forever.

`dfs(g, r + 1, c); ...` explores down, up, right and left.

The caller loops over all cells and, on each remaining '1', adds one to the count and calls `dfs`.

### What to say in the interview

"Every cell is processed a constant number of times, so it is O(rows * columns). Changing the grid saves memory; if the input must not be modified, I use a separate visited array."

**Cost:** O(V + E), or O(rows * columns) for a grid.
**Watch out:** deep recursion can overflow the stack on large grids. Use an explicit stack or BFS.
**Follow-up:** "Find the area of the largest island."

### Sample interview question

Count the islands in a grid of 1 (land) and 0 (water).

```
Input:
11000
11000
00100
00011
Output: 3
```

### Step by step

Scan cells row by row. At (0,0) start DFS and erase the top-left block: count 1. The next land found is (2,2): count 2. Then (3,3) with its neighbour (3,4): count 3.

### Other ways it is asked

- Surrounded regions: first mark everything reachable from the border.
- Clone a graph: a map from old node to new node doubles as the visited set.
- Bipartite check: colour neighbours with the opposite colour.

### 🚀 Real-world example: how many friend circles?

Six students are numbered 0 to 5 and you know who is friends with whom. How many separate friend circles are there?

```java
import java.util.*;

public class FriendCircles {
    static void visit(int person, List<List<Integer>> friends, boolean[] seen) {
        seen[person] = true;
        for (int other : friends.get(person)) {
            if (!seen[other]) visit(other, friends, seen);
        }
    }

    public static void main(String[] args) {
        int n = 6;
        int[][] pairs = {{0, 1}, {1, 2}, {3, 4}};
        List<List<Integer>> friends = new ArrayList<>();
        for (int i = 0; i < n; i++) friends.add(new ArrayList<>());
        for (int[] p : pairs) {
            friends.get(p[0]).add(p[1]);
            friends.get(p[1]).add(p[0]);
        }
        boolean[] seen = new boolean[n];
        int circles = 0;
        for (int i = 0; i < n; i++) {
            if (!seen[i]) {
                circles++;
                visit(i, friends, seen);
            }
        }
        System.out.println("Friend circles: " + circles);
    }
}
```

**Output**

```
Friend circles: 3
```

**Why this output:** The circles are {0, 1, 2}, {3, 4} and {5}, who has no friends listed but still counts as a circle.

## 17. BFS Shortest Path

### 🔥 The rumour wildfire

You tell a secret to your two best friends at 9:00. By 9:01 they tell theirs, by 9:02 those tell theirs. The first minute a person hears it is the shortest chain from you to them. That spreading ring is BFS.

> 🎮 **Your turn:** Friends: you-A, you-B, A-C, B-C, C-D. In which minute does D hear it?

<details><summary>Reveal answer</summary>

Minute 3.

</details>

**Idea.** BFS visits nodes in order of distance, so the first time you reach a node is the shortest way.

**Spot it when you read:** "minimum number of steps or moves", where every step costs the same.

**How it is asked**
- Shortest path in a maze.
- Word ladder.
- Rotting oranges (start from many sources at once).
- Knight moves on a chessboard.
- Fewest moves for a knight to reach a square.
- Change one word into another, one letter at a time.
- Minimum turns to open a combination lock.
- How far is each cell from the nearest 0?
- Spread of a virus: how many hours until everyone is infected?

```java
int[] dist = new int[n];
Arrays.fill(dist, -1);
Deque<Integer> q = new ArrayDeque<>();
dist[source] = 0;
q.add(source);
while (!q.isEmpty()) {
    int u = q.poll();
    for (int v : graph.get(u)) {
        if (dist[v] < 0) {
            dist[v] = dist[u] + 1;                     // mark when adding
            q.add(v);
        }
    }
}
```

### Understanding it properly

Drop a stone in still water. The first ripple reaches everything 1 unit away, the next everything 2 units away, and so on. BFS does the same on a graph: it finishes all nodes at distance d before touching any node at distance d + 1. So **the first time you reach a node, you have reached it by the shortest route**.

DFS cannot promise this, because it may wander down a long path first. And BFS works only when every step costs the same. If costs differ, use Dijkstra.

The "node" does not have to be a place. It can be any **state**: a lock showing 0000, a word, the pair (position, keys collected). If each move changes one state into another at a cost of 1, the fewest moves is a BFS.

### How to think when you see a new question

1. What exactly is a state?
2. From a state, which states can I reach in one move?
3. Where do I start? There may be several starting points at once.
4. When do I stop: on reaching a target, or after visiting everything?
5. How many states exist? That is the real cost.

### The code, line by line

`int[] dist = new int[n]; Arrays.fill(dist, -1);` stores the distance to each node, with -1 meaning not yet reached. One array does two jobs.

`Deque<Integer> q = new ArrayDeque<>();` is used as a first-in, first-out queue.

`dist[source] = 0; q.add(source);` starts the first ripple.

`int u = q.poll();` takes the node that has been waiting longest.

`for (int v : graph.get(u))` looks at each neighbour.

`if (dist[v] < 0)` accepts only new nodes. Set the distance **now**, when adding; if you wait until removal, the same node enters the queue many times.

### What to say in the interview

"All edges have equal weight, so BFS gives shortest distances in O(V + E). For several sources I put them all in the queue with distance 0 at the start, rather than running BFS from each."

**Cost:** O(V + E).
**Watch out:** mark a node visited when you add it, not when you remove it.
**Follow-up:** "Print the path." Store the parent of each node.

### Sample interview question

Every minute, fresh oranges next to a rotten one become rotten. How many minutes until none is fresh? (-1 if impossible.)

```
Input:
2 1 1
1 1 0
0 1 1
Output: 4
```

### Step by step

| Minute | Newly rotten cells |
|---|---|
| 0 | (0,0) |
| 1 | (0,1), (1,0) |
| 2 | (0,2), (1,1) |
| 3 | (2,1) |
| 4 | (2,2) |

### Other ways it is asked

- Grid moves: `int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};`
- Walls may be broken k times: the state is (row, column, breaks used).
- Edges cost only 0 or 1: use a deque, adding 0-edges to the front.

### 🚀 Real-world example: escape the maze

Find the fewest steps from the top left to the bottom right of a maze. `#` is a wall.

```java
import java.util.*;

public class EscapeMaze {
    public static void main(String[] args) {
        String[] maze = {"..#.", ".##.", "....", "#.#."};
        int rows = 4, cols = 4;
        int[][] steps = new int[rows][cols];
        for (int[] row : steps) Arrays.fill(row, -1);
        Deque<int[]> queue = new ArrayDeque<>();
        steps[0][0] = 0;
        queue.add(new int[]{0, 0});
        int[][] moves = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] m : moves) {
                int r = cell[0] + m[0], c = cell[1] + m[1];
                if (r >= 0 && c >= 0 && r < rows && c < cols
                        && maze[r].charAt(c) == '.' && steps[r][c] < 0) {
                    steps[r][c] = steps[cell[0]][cell[1]] + 1;
                    queue.add(new int[]{r, c});
                }
            }
        }
        System.out.println("Fewest steps: " + steps[rows - 1][cols - 1]);
    }
}
```

**Output**

```
Fewest steps: 6
```

**Why this output:** The route goes down two cells, right three cells and down one more. The top row is a dead end because of the wall.

## 18. Dijkstra

### 🛵 The delivery hero

You are delivering hot biryani and every road has a different travel time. Always lock in the nearest unvisited place first, then check whether going through it gives a faster way to its neighbours. The biryani arrives warm and your rating survives.

> 🎮 **Your turn:** Home→Shop 2 min, Home→Park 7, Shop→Park 3. Fastest time to Park?

<details><summary>Reveal answer</summary>

5.

</details>

**Idea.** Always settle the closest unsettled node next, using a min-heap.

**Spot it when you read:** "cheapest", "fastest", with different non-negative costs on edges.

**How it is asked**
- Network delay time.
- Cheapest route between two cities.
- Path with minimum effort in a grid.
- Fastest delivery route with travel times.
- Cheapest set of flights from one city to another.
- Path through a grid with the smallest total cost.
- Path where the highest point climbed is as low as possible.
- Which city can reach the fewest others within a distance limit?

```java
long[] dist = new long[n];
Arrays.fill(dist, Long.MAX_VALUE);
PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
dist[source] = 0;
pq.add(new long[]{0, source});
while (!pq.isEmpty()) {
    long[] top = pq.poll();
    int u = (int) top[1];
    if (top[0] > dist[u]) continue;                    // old entry
    for (int[] e : graph.get(u)) {                     // {neighbour, weight}
        long next = dist[u] + e[1];
        if (next < dist[e[0]]) {
            dist[e[0]] = next;
            pq.add(new long[]{next, e[0]});
        }
    }
}
```

### Understanding it properly

Imagine water flowing from your town along pipes of different lengths, at a steady speed. It reaches the nearest town first, then the next nearest, and so on. Dijkstra copies this: among all towns reached but not yet finalised, it takes the closest one. Its distance can no longer improve, because any other route would have to pass through a town that is already farther away.

That argument breaks if an edge can be **negative**, since going farther could then make the total smaller. That is why Dijkstra requires non-negative weights.

The improvement step is called **relaxing** an edge: "is it cheaper to reach v by going through u?". If yes, update v.

### How to think when you see a new question

1. Do edges have different non-negative costs?
2. Is the cost of a path a sum, a maximum, or a product of probabilities? The same method works for all three, with the right comparison.
3. Is the state only the node, or also something else such as stops used or fuel left?
4. One target or all nodes? For one target you can stop when it is removed from the heap.
5. Can totals overflow an int?

### The code, line by line

`long[] dist = new long[n]; Arrays.fill(dist, Long.MAX_VALUE);` starts every node as unreachable.

`PriorityQueue<long[]> pq = ...` holds pairs of distance and node, ordered by distance.

`dist[source] = 0; pq.add(new long[]{0, source});` begins at the source.

`long[] top = pq.poll(); int u = (int) top[1];` takes the closest candidate.

`if (top[0] > dist[u]) continue;` skips stale entries. Java's heap cannot easily update an item, so we add a new copy and ignore the old one.

`long next = dist[u] + e[1];` is the cost of reaching the neighbour through `u`.

`if (next < dist[e[0]]) { dist[e[0]] = next; pq.add(...); }` records the better route.

### What to say in the interview

"With a binary heap this is O((V + E) log V). If all weights were equal I would use BFS, and with negative weights Bellman-Ford."

**Cost:** O((V + E) log V).
**Watch out:** it fails with negative weights. Use Bellman-Ford then.
**Follow-up:** "At most k stops." Add the number of stops to the state, or run Bellman-Ford k + 1 rounds.

### Sample interview question

A signal starts at node 1. Each edge (u, v, t) takes t time. When have all nodes received it? (-1 if never.)

```
Input: edges (1,2,4), (1,3,1), (3,2,2), (2,4,1)
Output: 4
```

### Step by step

| Settled node | Distance | Updates |
|---|---|---|
| 1 | 0 | 2 = 4, 3 = 1 |
| 3 | 1 | 2 = 3 |
| 2 | 3 | 4 = 4 |
| 4 | 4 | |

The largest distance is 4.

### Other ways it is asked

- Minimum effort path: the path cost is the largest step, so use max instead of +.
- Highest success probability: use a max-heap and multiply.
- Count shortest paths: keep a ways array and add on equal distance.

### 🚀 Real-world example: fastest way to the airport

Places are 0 (home), 1, 2, 3 and 4 (airport). Each road has a travel time in minutes. Find the fastest trip.

```java
import java.util.*;

public class AirportRun {
    public static void main(String[] args) {
        int[][] roads = {{0, 1, 10}, {0, 2, 3}, {2, 1, 4}, {1, 3, 2}, {2, 3, 8}, {3, 4, 5}};
        List<List<int[]>> map = new ArrayList<>();
        for (int i = 0; i < 5; i++) map.add(new ArrayList<>());
        for (int[] r : roads) {
            map.get(r[0]).add(new int[]{r[1], r[2]});
            map.get(r[1]).add(new int[]{r[0], r[2]});
        }
        int[] time = new int[5];
        Arrays.fill(time, Integer.MAX_VALUE);
        time[0] = 0;
        PriorityQueue<int[]> next = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        next.add(new int[]{0, 0});                        // {minutes, place}
        while (!next.isEmpty()) {
            int[] top = next.poll();
            if (top[0] > time[top[1]]) continue;
            for (int[] road : map.get(top[1])) {
                int arrival = top[0] + road[1];
                if (arrival < time[road[0]]) {
                    time[road[0]] = arrival;
                    next.add(new int[]{arrival, road[0]});
                }
            }
        }
        System.out.println("Airport in " + time[4] + " minutes");
    }
}
```

**Output**

```
Airport in 14 minutes
```

**Why this output:** The best route is 0, 2, 1, 3, 4, costing 3 + 4 + 2 + 5. The direct road from 0 to 1 takes 10, while going through 2 takes only 7.

## 19. Topological Sort

### 👔 The panic morning

You are late. Socks before shoes, shirt before tie, tie before blazer. Grab whatever has nothing waiting before it, wear it, and see what becomes free. If two things each demand the other first, you are stuck in your pyjamas: that is a cycle.

> 🎮 **Your turn:** A before B, B before C, C before A. What order works?

<details><summary>Reveal answer</summary>

None. It is a cycle.

</details>

**Idea.** Take tasks with no unfinished prerequisite, one by one. If some are never free, there is a cycle.

**Spot it when you read:** "prerequisite", "must be done before", "build order", "dependencies".

**How it is asked**
- Can you finish all courses?
- Give a valid course order.
- Find the letter order of an alien dictionary.
- Minimum time to finish all tasks in parallel.
- In what order should packages be installed?
- Is there a circular dependency between modules?
- How many semesters are needed to finish all courses?
- Which nodes can never lead into a cycle?
- Rebuild an order from several partial orders.

```java
int[] indegree = new int[n];
for (List<Integer> list : graph) for (int v : list) indegree[v]++;
Deque<Integer> q = new ArrayDeque<>();
for (int i = 0; i < n; i++) if (indegree[i] == 0) q.add(i);
List<Integer> order = new ArrayList<>();
while (!q.isEmpty()) {
    int u = q.poll();
    order.add(u);
    for (int v : graph.get(u)) if (--indegree[v] == 0) q.add(v);
}
boolean hasCycle = order.size() < n;
```

### Understanding it properly

Getting dressed has rules: socks before shoes, shirt before jacket. A topological order is any order that respects all such rules. You can begin with anything that waits for nothing. Once you have done it, the things waiting only for it become available.

The **indegree** of a task is how many unfinished prerequisites it has. Kahn's algorithm repeatedly takes a task with indegree 0. If at some point tasks remain but none has indegree 0, they are all waiting on each other. That is a **cycle**, and no valid order exists.

It applies only to directed graphs without cycles, and there may be many correct orders.

### How to think when you see a new question

1. What are the tasks, and what does "A before B" look like in the input?
2. Which direction is the edge? Draw it from the prerequisite to the thing that needs it.
3. Do I need any order, the smallest order alphabetically (use a PriorityQueue), or the number of rounds?
4. What should be returned if there is a cycle?
5. Are there duplicate edges? Count each consistently.

### The code, line by line

`int[] indegree = new int[n];` then `indegree[v]++` for every edge u -> v counts the requirements of each task.

`Deque<Integer> q = new ArrayDeque<>();` holds tasks that are ready now.

`if (indegree[i] == 0) q.add(i);` adds the ones with no requirements.

`int u = q.poll(); order.add(u);` performs a task.

`for (int v : graph.get(u)) if (--indegree[v] == 0) q.add(v);` ticks off that requirement for every dependent task, and queues it if nothing is left.

`boolean hasCycle = order.size() < n;` reports whether some tasks could never start.

### What to say in the interview

"Each node is queued once and each edge is examined once, so O(V + E). The same algorithm detects cycles for free."

**Cost:** O(V + E).
**Watch out:** get the edge direction right: prerequisite -> course.
**Follow-up:** "Is the order unique?" Only if the queue never holds more than one task.

### Sample interview question

There are n courses and pairs (a, b) meaning b comes before a. Return an order to take them all, or nothing if impossible.

```
Input: n = 4, pairs (1,0), (2,0), (3,1), (3,2)
Output: 0 1 2 3
```

### Step by step

| Queue | Take | Indegrees of 0,1,2,3 afterwards |
|---|---|---|
| [0] | 0 | 0,0,0,2 |
| [1,2] | 1 | 0,0,0,1 |
| [2] | 2 | 0,0,0,0 |
| [3] | 3 | done |

### Other ways it is asked

- Alien dictionary: the first different letter of neighbouring words gives an edge.
- Parallel study: count BFS levels to get the number of semesters.
- Longest path in a DAG: relax edges in topological order.

### 🚀 Real-world example: cooking in the right order

A recipe has steps that depend on each other. Print an order in which to do them.

```java
import java.util.*;

public class Recipe {
    public static void main(String[] args) {
        String[] step = {"boil water", "chop veggies", "add noodles", "stir fry", "serve"};
        int[][] before = {{0, 2}, {1, 3}, {2, 3}, {3, 4}};   // first must precede second
        int[] waiting = new int[step.length];
        List<List<Integer>> unlocks = new ArrayList<>();
        for (int i = 0; i < step.length; i++) unlocks.add(new ArrayList<>());
        for (int[] b : before) {
            unlocks.get(b[0]).add(b[1]);
            waiting[b[1]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < step.length; i++) if (waiting[i] == 0) ready.add(i);
        while (!ready.isEmpty()) {
            int now = ready.poll();
            System.out.println(step[now]);
            for (int later : unlocks.get(now)) {
                if (--waiting[later] == 0) ready.add(later);
            }
        }
    }
}
```

**Output**

```
boil water
chop veggies
add noodles
stir fry
serve
```

**Why this output:** Boiling and chopping wait for nothing, so both start in the queue. Stir frying needs both the chopped vegetables and the noodles.

## 20. Union-Find

### 🏰 The clash of clans

Ten tiny kingdoms start alone. Each alliance merges two, and the smaller king bows to the bigger one. Spies ask, "Are these two on the same side?" Just follow each to their supreme king and compare crowns.

> 🎮 **Your turn:** 5 kingdoms. Alliances 1-2, 3-4, 2-3. How many sides remain?

<details><summary>Reveal answer</summary>

2.

</details>

**Idea.** Each group has a leader. Joining two groups links their leaders.

**Spot it when you read:** "connections added one at a time", "are a and b connected now", "redundant edge".

**How it is asked**
- Redundant connection.
- Accounts merge.
- Number of provinces.
- Minimum spanning tree (Kruskal).
- Merge user accounts that share an email address.
- After which event is everyone connected?
- Fewest cable moves to connect all computers.
- Connect all cities at the lowest cost.
- Are these equality and inequality rules consistent?

```java
int find(int x) {
    while (parent[x] != x) {
        parent[x] = parent[parent[x]];                 // path compression
        x = parent[x];
    }
    return x;
}

boolean union(int a, int b) {
    int x = find(a), y = find(b);
    if (x == y) return false;                          // already joined: cycle
    if (size[x] < size[y]) { int t = x; x = y; y = t; }
    parent[y] = x;
    size[x] += size[y];
    return true;
}
```

### Understanding it properly

At a party, people form friend groups. Each group picks one **leader**. To check whether two people are in the same group, ask each "who is your leader?" and compare. When two groups become friends, one leader simply starts following the other, and the whole group comes with them.

`parent[x]` is the person x reports to. Follow the chain until someone reports to themselves; that is the leader. Two optimisations keep chains short. **Path compression** re-points people closer to the leader as you climb. **Union by size** puts the smaller group under the larger. Together, each operation is practically constant time.

It is excellent at **adding** links and answering "same group?". It cannot easily remove links.

### How to think when you see a new question

1. Are things being joined into groups over time?
2. Do I only need to know whether two items are together, not the path between them?
3. What are the items? Grid cells, emails and letters can be numbered.
4. Do I need group sizes or the number of groups?
5. Would processing the input in reverse turn removals into additions?

### The code, line by line

Before use, set `parent[i] = i` and `size[i] = 1`: everyone leads a group of one.

`while (parent[x] != x)` climbs until reaching the leader.

`parent[x] = parent[parent[x]];` makes x skip one level, shortening the chain for next time.

`int x = find(a), y = find(b);` gets both leaders.

`if (x == y) return false;` means they are already connected, so this link would form a cycle.

`if (size[x] < size[y]) { swap }` makes sure `x` is the bigger group.

`parent[y] = x; size[x] += size[y];` joins them.

### What to say in the interview

"DFS would have to search again after every new edge. Union-Find updates incrementally, with almost O(1) amortised time per operation."

**Cost:** almost O(1) per operation.
**Watch out:** set `parent[i] = i` and `size[i] = 1` first. Compare leaders, not parents.
**Follow-up:** "Edges are removed instead." Process the queries backwards.

### Sample interview question

Edges are added one by one to a tree of n nodes, plus one extra. Return the edge that creates a cycle.

```
Input: (1,2), (1,3), (2,3)
Output: 2 3
```

### Step by step

| Edge | Leaders | Action |
|---|---|---|
| (1,2) | 1 and 2 | join |
| (1,3) | 1 and 3 | join |
| (2,3) | 1 and 1 | same group, this edge is extra |

### Other ways it is asked

- Number of groups: start at n and subtract 1 after every successful union.
- Kruskal: sort edges by weight and keep those that join two groups.
- Grid problems: give cell (r, c) the number r * columns + c.

### 🚀 Real-world example: are we on the same network?

Five computers get cables one at a time. After each cable, report how many separate networks remain.

```java
public class Cables {
    static int[] parent = {0, 1, 2, 3, 4};

    static int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public static void main(String[] args) {
        int[][] cables = {{0, 1}, {2, 3}, {1, 3}, {0, 2}, {3, 4}};
        int networks = 5;
        for (int[] c : cables) {
            int a = find(c[0]), b = find(c[1]);
            if (a != b) {
                parent[a] = b;
                networks--;
            }
            System.out.print(networks + " ");
        }
    }
}
```

**Output**

```
4 3 2 2 1
```

**Why this output:** The fourth cable joins 0 and 2, which are already connected, so it is wasted and the count stays at 2.

## 21. Dynamic Programming

### 🪜 The lazy staircase

You climb stairs taking 1 or 2 steps. How many different ways up 10 stairs? Do not list them. To reach stair 10 you came from 9 or 8, so add their counts. Past you did the work, present you just adds. Laziness, but make it genius.

> 🎮 **Your turn:** How many ways to climb 5 stairs?

<details><summary>Reveal answer</summary>

8.

</details>

**Idea.** The same smaller problem appears again and again. Solve it once and store it.

**Spot it when you read:** "number of ways", "minimum cost", "longest", "can you make", where each choice affects later ones.

**How to solve any DP**
1. Say in words what `dp[i]` means.
2. Write how it comes from smaller states.
3. Set the base cases.
4. Choose the order, then see whether fewer states can be kept.

**How it is asked**
- 1D: climbing stairs, house robber, coin change.
- 2D: longest common subsequence, edit distance, grid paths.
- Choose or skip: 0/1 knapsack, partition equal subset sum.
- Ranges: matrix chain, longest palindromic subsequence.
- In how many ways can a message of digits be decoded?
- Largest total from houses without robbing two neighbours.
- Can the array be split into two equal halves?
- Fewest edits to turn one word into another.
- Can a sentence be broken into dictionary words?

```java
// fewest coins that make amount
int[] dp = new int[amount + 1];
Arrays.fill(dp, amount + 1);                           // means impossible
dp[0] = 0;
for (int s = 1; s <= amount; s++)
    for (int c : coins)
        if (c <= s) dp[s] = Math.min(dp[s], dp[s - c] + 1);
return dp[amount] > amount ? -1 : dp[amount];
```

### Understanding it properly

Ask someone what 1+1+1+1+1 is, and they count: 5. Add another "+1" and they say 6 at once, without recounting, because they **remembered** the previous result. That is dynamic programming.

A problem suits DP when two things are true. **Overlapping subproblems:** the same smaller question is asked many times. **Optimal substructure:** the best answer to the big question is built from best answers to smaller ones. Plain recursion for Fibonacci computes the same values millions of times; storing each result makes it linear.

There are two styles. **Memoization** (top down) writes the natural recursion and caches results. **Tabulation** (bottom up) fills a table from the smallest case upward. Both do the same work. Start with whichever you find easier to explain.

### How to think when you see a new question

1. **Find the decision.** At each step, what are my options?
2. **Define the state** in one English sentence: "`dp[s]` is the fewest coins that make s." If you cannot say it clearly, the code will not work.
3. **Write the transition:** how the state is built from smaller ones.
4. **Set the base case**, the answer that needs no thinking.
5. **Choose the order** so that needed values are ready.
6. **Optimise memory** only after it works.

### The code, line by line

`int[] dp = new int[amount + 1];` has one entry for every amount from 0 to the target.

`Arrays.fill(dp, amount + 1);` marks all as impossible. No real answer can exceed `amount`, so `amount + 1` is a safe "infinity" that will not overflow when 1 is added.

`dp[0] = 0;` is the base case: zero coins make zero.

`for (int s = 1; s <= amount; s++)` solves the amounts in increasing order.

`for (int c : coins)` tries each coin as the last one used.

`if (c <= s) dp[s] = Math.min(dp[s], dp[s - c] + 1);` says: the rest is `s - c`, which is already solved, plus this one coin.

`return dp[amount] > amount ? -1 : dp[amount];` translates "still infinity" into -1.

### What to say in the interview

"A greedy choice can fail here, so I consider every last coin. There are `amount` states with one loop over the coins each, so O(amount * coins) time and O(amount) space."

**Cost:** number of states x work per state.
**Watch out:** in 0/1 knapsack with one array, loop the capacity downwards, or an item is used twice.
**Follow-up:** "Print the chosen items", or "Reduce the memory".

### Sample interview question

Find the length of the longest common subsequence of two strings.

```
Input: "abcde", "ace"
Output: 3
```

### Step by step

`dp[i][j]` = answer for the first i letters of one and first j of the other. Equal letters: diagonal + 1. Else the larger of up and left.

| | "" | a | c | e |
|---|---|---|---|---|
| "" | 0 | 0 | 0 | 0 |
| a | 0 | 1 | 1 | 1 |
| b | 0 | 1 | 1 | 1 |
| c | 0 | 1 | 2 | 2 |
| d | 0 | 1 | 2 | 2 |
| e | 0 | 1 | 2 | 3 |

### Other ways it is asked

- Memoization: write the recursion first, then cache results. Often easier to explain.
- Longest increasing subsequence: O(n^2) DP, or O(n log n) with binary search.
- Stocks with cooldown: states are holding, sold and resting.

### 🚀 Real-world example: the backpack for a trek

Your bag holds 7 kg. Each item has a weight and a usefulness score, and can be taken once. What is the best total score?

```java
public class TrekBag {
    public static void main(String[] args) {
        String[] item = {"tent", "stove", "camera", "food"};
        int[] weight = {4, 2, 1, 3};
        int[] score = {10, 4, 3, 7};
        int[] best = new int[8];                          // best score for each capacity
        for (int i = 0; i < item.length; i++) {
            for (int cap = 7; cap >= weight[i]; cap--) {  // downwards: use item once
                best[cap] = Math.max(best[cap], best[cap - weight[i]] + score[i]);
            }
        }
        System.out.println("Best score: " + best[7]);
    }
}
```

**Output**

```
Best score: 17
```

**Why this output:** Take the tent (4 kg, 10) and the food (3 kg, 7): exactly 7 kg for a score of 17. Tent, stove and camera also reach 17, and no combination scores more.

## 22. Greedy

### 🍩 The donut marathon

A food festival has stalls with different closing times and you want to visit the most. Always pick the one that finishes earliest, so you have the most time left. Sometimes the obvious choice is brilliant. Sometimes it is a trap, so test it!

> 🎮 **Your turn:** Coins 1, 3, 4 and amount 6. Does "biggest coin first" give the fewest?

<details><summary>Reveal answer</summary>

No. It gives 3 coins (4+1+1); the best is 2 (3+3).

</details>

**Idea.** Take the best choice available now and never go back. It is correct only if that choice can always be part of an optimal answer.

**Spot it when you read:** "maximum number of activities", "fewest arrows or platforms", "can you reach the end".

**How it is asked**
- Activity selection (pick the earliest finishing).
- Jump game.
- Gas station.
- Fractional knapsack.
- Attend as many events as possible.
- Fewest coins when the coin system is standard.
- Can you complete a round trip with these fuel stations?
- Split a string into as many parts as possible with no letter in two parts.
- Arrange numbers to form the largest possible value.

```java
// most meetings in one room
Arrays.sort(v, (x, y) -> Integer.compare(x[1], y[1]));  // by end time
int count = 0, freeAt = Integer.MIN_VALUE;
for (int[] m : v) {
    if (m[0] >= freeAt) { count++; freeAt = m[1]; }
}
```

### Understanding it properly

A greedy method makes the choice that looks best right now and never reconsiders. It is fast and short, but **only sometimes correct**. The skill is not writing it, it is knowing whether it is safe.

For meetings in one room, choosing the one that **ends first** is safe. Suppose the best schedule starts with some other meeting. Replace it with the earliest-ending one: it ends no later, so all the following meetings still fit, and the schedule is just as good. This is called an **exchange argument**.

Choosing the shortest meeting, or the one that starts first, sounds reasonable and is wrong. Always try to break your rule with a small example before trusting it.

### How to think when you see a new question

1. What rule would a sensible person follow by hand?
2. Can I find a tiny input where that rule fails? Try three or four items.
3. If it fails, switch to DP.
4. If it holds, explain why the choice never hurts.
5. What must be sorted so that the best choice is easy to find? Or is a heap needed because new choices appear over time?

### The code, line by line

`Arrays.sort(v, (x, y) -> Integer.compare(x[1], y[1]));` orders the meetings by **end** time.

`int count = 0, freeAt = Integer.MIN_VALUE;` starts with no meetings and a room that has always been free.

`for (int[] m : v)` considers them from the earliest ending.

`if (m[0] >= freeAt)` accepts the meeting only if it starts when the room is already free.

`count++; freeAt = m[1];` books it and notes when the room becomes free.

### What to say in the interview

"Picking the earliest ending meeting leaves the most time for the rest, and by an exchange argument it is part of some optimal answer. Sorting makes it O(n log n)."

**Cost:** usually O(n log n) for the sort.
**Watch out:** test small counterexamples. For coins {1, 3, 4} and amount 6, greedy gives 4+1+1 but 3+3 is better.
**Follow-up:** "Why is greedy correct here?" Use an exchange argument: swapping your choice into any optimal answer does not make it worse.

### Sample interview question

a[i] is the longest jump from position i. Can you reach the last position?

```
Input: [2, 3, 1, 1, 4]
Output: true
```

### Step by step

| i | a[i] | Farthest reach |
|---|---|---|
| 0 | 2 | 2 |
| 1 | 3 | 4, the end is reachable |

With [3, 2, 1, 0, 4] the reach stops at 3, so the answer is false.

### Other ways it is asked

- Fewest jumps: count a jump each time you pass the end of the current range.
- Minimum arrows for balloons: sort by end and shoot at the end.
- Assign cookies: sort both and give the smallest cookie that fits.

### 🚀 Real-world example: the fuel stop planner

Your car runs 300 km on a full tank. Given the fuel pumps along a 950 km highway, what is the fewest number of refills?

```java
public class FuelStops {
    public static void main(String[] args) {
        int[] pumps = {150, 280, 400, 520, 700, 820};
        int road = 950, range = 300;
        int filledAt = 0, stops = 0, i = 0;
        while (filledAt + range < road) {
            int farthest = filledAt;
            while (i < pumps.length && pumps[i] <= filledAt + range) farthest = pumps[i++];
            if (farthest == filledAt) {
                System.out.println("Stranded!");
                return;
            }
            filledAt = farthest;
            stops++;
            System.out.print("Fill at " + farthest + " km. ");
        }
        System.out.println("Total stops: " + stops);
    }
}
```

**Output**

```
Fill at 280 km. Fill at 520 km. Fill at 820 km. Total stops: 3
```

**Why this output:** Always drive to the farthest pump you can still reach. Stopping earlier could never help, because it would leave you with less road covered.

## 23. Trie

### 🔮 The mind-reading keyboard

You type "bir" and your phone already offers "biryani" and "birthday". It did not scan a million words. It walked b, then i, then r, and everything below that spot is a suggestion. You built a fortune teller out of letters.

> 🎮 **Your turn:** Insert "to", "tea", "ten". How many letter nodes, not counting the root?

<details><summary>Reveal answer</summary>

5: t, o, e, a, n.

</details>

**Idea.** A tree with one letter per edge. Words with the same start share a path.

**Spot it when you read:** "prefix", "autocomplete", "dictionary of words", "starts with".

**How it is asked**
- Implement insert, search and startsWith.
- Autocomplete suggestions.
- Word search II (many words in a grid).
- Maximum XOR of two numbers (a trie of bits).
- Suggest three product names as the user types.
- Is any word a prefix of another phone number?
- Find all dictionary words hidden in a letter grid.
- What is the longest word that can be built one letter at a time?
- Find the longest common prefix of many strings.

```java
class Node { Node[] next = new Node[26]; boolean end; }

void insert(Node root, String word) {
    Node cur = root;
    for (char c : word.toCharArray()) {
        if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
        cur = cur.next[c - 'a'];
    }
    cur.end = true;
}
```

### Understanding it properly

Think of a phone's contact search. After you type "ra", only names starting with "ra" remain. A trie organises words so that this is natural: the first letter chooses a branch, the second letter a branch below it, and so on. "car", "cat" and "cart" share the path c -> a, so common beginnings are stored **once**.

The nodes do not need to store their own letter; the position in the parent's array tells which letter it is. A flag `end` marks that a real word finishes at this node, which is how "car" is distinguished from a mere prefix of "cart".

A HashSet can tell whether a whole word exists, but cannot efficiently answer "which words start with this?".

### How to think when you see a new question

1. Are there many words and many questions about prefixes?
2. What must each node hold: an end flag, a count, the word itself, suggestions?
3. What is the alphabet? 26 letters can use an array; anything else a map.
4. Am I searching a grid for many words? Walk the grid and the trie together and stop when the path leaves the trie.
5. For XOR questions, store numbers bit by bit from the highest.

### The code, line by line

`class Node { Node[] next = new Node[26]; boolean end; }` gives each node 26 possible children and the word flag.

`Node cur = root;` starts at the empty prefix.

`for (char c : word.toCharArray())` goes through the word letter by letter.

`c - 'a'` converts the letter to an index: 'a' is 0 and 'z' is 25.

`if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();` builds the branch only if it does not exist yet.

`cur = cur.next[c - 'a'];` steps down.

`cur.end = true;` marks the finished word.

Searching follows the same steps but returns false as soon as a child is missing.

### What to say in the interview

"Insert and search cost O(L), the length of the word, no matter how many words are stored. The price is memory, up to 26 references per node."

**Cost:** O(length) per insert or search.
**Watch out:** `end` separates a full word from a prefix. `next[26]` assumes lowercase letters only.
**Follow-up:** "Count words with a given prefix." Keep a counter in each node.

### Sample interview question

Design a type with insert(word), search(word) and startsWith(prefix).

```
insert("apple")
search("apple")    -> true
search("app")      -> false
startsWith("app")  -> true
insert("app")
search("app")      -> true
```

### Step by step

1. Inserting apple builds the chain a-p-p-l-e and marks e as an end.
2. search("app") reaches the second p, but it is not marked, so false.
3. startsWith only needs the path to exist.
4. Inserting app adds no nodes, it only marks the second p.

### Other ways it is asked

- Wildcard search with '.': try every child at that position.
- Replace words by their shortest root: stop at the first marked node.
- Many strings with few letters shared: a HashMap of children saves memory.

### 🚀 Real-world example: search box suggestions

As a shopper types "ph", show the product names that start with it.

```java
public class Suggest {
    static class Node {
        Node[] next = new Node[26];
        String word;
    }

    static void print(Node node) {
        if (node == null) return;
        if (node.word != null) System.out.println(node.word);
        for (Node child : node.next) print(child);        // a to z, so alphabetical
    }

    public static void main(String[] args) {
        String[] products = {"phone", "pen", "photoframe", "laptop", "phonecase"};
        Node root = new Node();
        for (String product : products) {
            Node node = root;
            for (char c : product.toCharArray()) {
                if (node.next[c - 'a'] == null) node.next[c - 'a'] = new Node();
                node = node.next[c - 'a'];
            }
            node.word = product;
        }
        Node node = root;
        for (char c : "ph".toCharArray()) {
            if (node != null) node = node.next[c - 'a'];
        }
        print(node);
    }
}
```

**Output**

```
phone
phonecase
photoframe
```

**Why this output:** Only the branch under p and h is visited. A word is printed before its longer versions, so phone comes before phonecase.

## 24. Bit Manipulation

### 💡 The secret light switches

A spy panel has 8 switches, each standing for one superpower. The whole panel is just one number. Flip, test and combine powers in a single instruction. And XOR is the magic trick where doing it twice makes it disappear.

> 🎮 **Your turn:** What is 5 ^ 9 ^ 5?

<details><summary>Reveal answer</summary>

9.

</details>

**Idea.** An integer is a row of 32 switches. Bit operations work on them very fast.

**Spot it when you read:** "appears twice except one", "without extra space", "power of two", "all subsets" with n up to 20.

**How it is asked**
- Single number.
- Count the set bits.
- Missing number using XOR.
- Generate subsets with a mask.
- Which single number has no partner?
- How many bits differ between two numbers?
- Add two numbers without using + or -.
- Find the maximum AND or XOR of any pair.
- Does a set of words share no letters (compare 26-bit masks)?

| Task | Code |
|---|---|
| Is bit i set? | `(x & (1 << i)) != 0` |
| Set bit i | `x \| (1 << i)` |
| Clear bit i | `x & ~(1 << i)` |
| Toggle bit i | `x ^ (1 << i)` |
| Remove the lowest set bit | `x & (x - 1)` |
| Power of two? | `x > 0 && (x & (x - 1)) == 0` |

```java
int single = 0;
for (int x : a) single ^= x;                           // pairs cancel

for (int mask = 0; mask < (1 << n); mask++) {          // every subset
    for (int i = 0; i < n; i++) {
        if ((mask & (1 << i)) != 0) { /* a[i] is chosen */ }
    }
}
```

### Understanding it properly

A computer stores 5 as `101`: one 4, no 2, one 1. Each position is a switch that is on or off. Bit operators work on all the switches at once.

`&` (AND) gives 1 only where both have 1, so it is used to **test** a switch. `|` (OR) gives 1 where either has 1, so it **turns on**. `^` (XOR) gives 1 where they differ, so it **flips**. `<<` shifts left, and `1 << i` is a number with only switch i on.

XOR is special: `x ^ x = 0` and `x ^ 0 = x`, and order does not matter. So in a list where everything appears twice except one, all pairs vanish and the loner remains.

A set of up to 30 items can also be written as one integer: bit i is on when item i is in the set.

### How to think when you see a new question

1. Do things appear in pairs, or is there a "no extra memory" demand?
2. Is n small (about 20), suggesting all subsets?
3. Can a property be stored as a few flags, such as which of 26 letters a word uses?
4. Is it about powers of two?
5. Might the values be negative or need 64 bits? Use `>>>` and `long` as required.

### The code, line by line

`int single = 0;` starts from the value that changes nothing under XOR.

`for (int x : a) single ^= x;` combines everything; equal pairs cancel.

`for (int mask = 0; mask < (1 << n); mask++)` counts from 0 to 2^n - 1. Each number is a different subset.

`for (int i = 0; i < n; i++)` examines each item.

`if ((mask & (1 << i)) != 0)` asks whether switch i is on, meaning item i is in this subset. Compare with `!= 0`, since the result is 2^i and not 1.

### What to say in the interview

"XOR solves it in O(n) time and O(1) space, where a hash set would need O(n) memory. For subsets the cost is O(n * 2^n), fine up to about n = 20."

**Watch out:** use `1L << i` for i of 31 or more. Put brackets around bit operations, because `==` binds tighter than `&`.
**Follow-up:** "Two numbers appear once." XOR all, pick one set bit, and split the numbers into two groups by it.

### Sample interview question

Every number appears twice except two. Find those two.

```
Input: [1, 2, 1, 3, 2, 5]
Output: 3 5
```

### Step by step

1. XOR of everything = 3 ^ 5 = 6 (binary 110).
2. Lowest set bit = 6 & -6 = 2.
3. Group with that bit: 2, 3, 2 gives 3.
4. Group without it: 1, 1, 5 gives 5.

### Other ways it is asked

- Every number appears three times except one: count each bit modulo 3.
- Bits of 0..n: `bits[i] = bits[i >> 1] + (i & 1)`.
- Bitmask DP: `dp[mask]` for assigning n tasks to n people, n up to about 20.

### 🚀 Real-world example: app permissions in one number

Store a user's permissions (read, write, delete, share) in a single integer and check them.

```java
public class Permissions {
    static final int READ = 1, WRITE = 2, DELETE = 4, SHARE = 8;

    public static void main(String[] args) {
        int user = 0;
        user |= READ | WRITE | SHARE;                     // grant
        System.out.println("Value: " + user);
        System.out.println("Can delete? " + ((user & DELETE) != 0));
        user ^= SHARE;                                    // toggle off
        System.out.println("Can share? " + ((user & SHARE) != 0));
        System.out.println("Permissions held: " + Integer.bitCount(user));
    }
}
```

**Output**

```
Value: 11
Can delete? false
Can share? false
Permissions held: 2
```

**Why this output:** Read, write and share are 1 + 2 + 8 = 11, which is 1011 in binary. Toggling share leaves 0011: two permissions.

## 25. Segment Tree / Fenwick Tree

### 📊 The live scoreboard

A game has a million players and scores change every second while fans keep asking "total of players 100 to 5000?". Recounting melts your server. Keep team-lead totals and manager totals instead, so each change climbs only a short ladder of bosses.

> 🎮 **Your turn:** In a Fenwick tree, how many elements does tree[8] cover?

<details><summary>Reveal answer</summary>

All 8, positions 1 to 8.

</details>

**Idea.** Store sums of blocks, so both an update and a range query take O(log n).

**Spot it when you read:** "updates and queries mixed", "range sum or minimum", "count smaller elements to the right".

**How it is asked**
- Range sum query with updates.
- Count inversions.
- Range minimum with updates (segment tree).
- Live leaderboard: update a score and ask for a rank.
- How many earlier elements are larger than this one?
- Booking system: book a range and ask the peak load.
- Minimum of a range while values keep changing.
- Count range sums that fall between two limits.

**Which one?** Fenwick is shorter and good for sums and counts. A segment tree also handles minimum, maximum and, with lazy propagation, range updates.

```java
// Fenwick tree, positions 1..n
long[] tree = new long[n + 1];

void add(int i, long v) {
    for (; i <= n; i += i & -i) tree[i] += v;
}

long sum(int i) {                                      // sum of 1..i
    long s = 0;
    for (; i > 0; i -= i & -i) s += tree[i];
    return s;
}
// range sum l..r = sum(r) - sum(l - 1)
```

### Understanding it properly

A shop wants two things all day: change the sales of one hour, and ask for the total between two hours. A plain array updates in O(1) but sums in O(n). A prefix array sums in O(1) but every update rewrites O(n) entries. These trees give a balance: **both in O(log n)**.

The idea is to store totals of **blocks**, like a company where team leads know team totals and managers know department totals. Changing one value only affects the chain of bosses above it, and a range total is put together from a few blocks.

In a **Fenwick tree**, `tree[i]` covers a block that ends at i, whose size is the lowest set bit of i. So `tree[6]` (binary 110) covers 2 elements, 5 and 6, and `tree[8]` covers all 8. A **segment tree** is a binary tree where each node holds the answer for a half of its parent's range. It is longer to write but handles more, including minimum, maximum and range updates.

### How to think when you see a new question

1. Are updates and queries mixed together? If there are no updates, a prefix sum is enough.
2. Is the operation a sum or count? Fenwick. Minimum, maximum or range update? Segment tree.
3. What are the positions: array indices, or values (for counting smaller elements)?
4. Are the values huge? Compress them first.

### The code, line by line

`long[] tree = new long[n + 1];` uses positions 1 to n, because index 0 has no lowest set bit.

`for (; i <= n; i += i & -i) tree[i] += v;` adds `v` to every block containing position i. `i & -i` isolates the lowest set bit.

`long s = 0; for (; i > 0; i -= i & -i) s += tree[i];` collects blocks from i downwards until nothing is left, giving the sum of 1..i.

`sum(r) - sum(l - 1)` then gives any range.

To **set** a value rather than add, call `add(i, newValue - oldValue)` and remember the new value.

### What to say in the interview

"Both operations touch at most about log n entries, so O(log n) each with O(n) memory. I would choose Fenwick for sums because it is short and hard to get wrong."

**Cost:** O(log n) per update or query.
**Watch out:** a Fenwick tree starts at index 1. To set a value, add the difference between new and old.
**Follow-up:** "Update a whole range." Use lazy propagation.

### Sample interview question

Support two operations on an array: change one value, and return the sum from l to r.

```
Input: [1, 3, 5], sum(1,3), set position 2 to 2, sum(1,3)
Output: 9 then 8
```

### Step by step

| tree index | Covers | Value before | After set |
|---|---|---|---|
| 1 | a1 | 1 | 1 |
| 2 | a1..a2 | 4 | 3 |
| 3 | a3 | 5 | 5 |

sum(3) = tree[3] + tree[2]: 9 before, 8 after. The update added 2 - 3 = -1.

### Other ways it is asked

- Count smaller numbers after each element: walk from the right, add to the tree and query.
- Range minimum: a segment tree where each node holds the minimum of its two children.
- Huge value range: compress values to their sorted positions first.

### 🚀 Real-world example: the live cricket scoreboard

Six overs are being scored. Scores get corrected after review, and viewers keep asking for the total of a range of overs.

```java
public class LiveScore {
    static long[] tree = new long[7];                     // overs 1..6

    static void add(int over, int runs) {
        for (; over < tree.length; over += over & -over) tree[over] += runs;
    }

    static long total(int over) {
        long sum = 0;
        for (; over > 0; over -= over & -over) sum += tree[over];
        return sum;
    }

    public static void main(String[] args) {
        int[] runs = {6, 11, 4, 9, 13, 7};
        for (int i = 0; i < runs.length; i++) add(i + 1, runs[i]);
        System.out.println("Overs 2-5: " + (total(5) - total(1)));
        add(3, 2);                                        // review: over 3 had 6, not 4
        System.out.println("Overs 2-5 after review: " + (total(5) - total(1)));
    }
}
```

**Output**

```
Overs 2-5: 37
Overs 2-5 after review: 39
```

**Why this output:** Overs 2 to 5 are 11 + 4 + 9 + 13 = 37. The review adds 2 runs, and only the few tree entries covering over 3 are changed.

---

## How to answer in an interview

1. **Repeat the question** and ask about size, negatives, duplicates, empty input and sorted order.
2. **State the brute force** and its cost.
3. **Name the clue** that points to a pattern: "It asks for the longest contiguous part, so I will try a sliding window."
4. **Explain the idea**, then write the code.
5. **Dry run** a small example and one edge case.
6. **Give time and space cost.**

## Patterns that look alike

| If you are unsure between | Ask |
|---|---|
| Sliding Window or Prefix Sum | Can values be negative? If yes, use prefix sum with a HashMap. |
| Greedy or Dynamic Programming | Can you find a case where the best choice now is wrong later? If yes, use DP. |
| BFS or Dijkstra | Do all edges cost the same? If yes, BFS is enough. |
| DFS/BFS or Union-Find | Are edges added between questions? If yes, use Union-Find. |
| Prefix Sum or Fenwick Tree | Do values change between queries? If yes, use Fenwick. |
| Backtracking or DP | Do you need every solution, or only a count or a best value? |

## Practice questions

Name the pattern before you read the answer.

| Question | Pattern |
|---|---|
| Longest run of days with total spend at most B (spend is never negative) | Sliding Window |
| Smallest number of pages per student when books are split among m students | Binary Search on Answer |
| For each price, how many days since it was last higher | Monotonic Stack |
| The 10 most searched words today | HashMap + Heap |
| Order in which to compile modules | Topological Sort |
| Fewest button presses to open a lock | BFS |
| Ways to climb stairs with steps of 1, 2 or 3 | Dynamic Programming |
| Whether two users are in the same network after each new friendship | Union-Find |
