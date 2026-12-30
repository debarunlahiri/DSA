package codeforces;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODEFORCES PRACTICE - popular problems, from 800 rated to graph and DP classics.
 *
 * Each problem has its contest id (for example 4A), so you can open it on
 * codeforces.com, read the full statement and submit your own answer. The text
 * here is only a short summary in simple words.
 *
 * HOW TO USE
 *   javac codeforces/CodeforcesPrep.java          (from the project folder)
 *   java codeforces.CodeforcesPrep
 *   (type the problem number C01..C30 as 1..30, then the sample input)
 *
 * SUBMITTING ON CODEFORCES
 *   Copy the body of one method into main() of a class named Main, and remove
 *   the problem-number line.
 *
 * SECTIONS
 *   C01-C10   Warm up: input, output, strings (rating 800)
 *   C11-C18   Simple maths and loops (800 - 1000)
 *   C19-C23   Sorting, greedy, prefix sums, two pointers
 *   C24-C27   Binary search and dynamic programming
 *   C28-C30   Number theory and graphs
 */
public class CodeforcesPrep {

    // ---------- small helpers ----------

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    // =====================================================================
    // WARM UP
    // =====================================================================

    // ---------------------------------------------------------------------
    // C01. 4A Watermelon
    // Question: Can a watermelon of weight w be cut into two parts that both
    //           have an EVEN weight (both above 0)?
    // Input : w                            Sample: 8
    // Output: YES or NO                    -> YES
    // Idea  : Even + even = even, and the smallest split is 2 + 2, so w must be
    //         even and bigger than 2.
    // Time  : O(1)
    // ---------------------------------------------------------------------
    static void watermelon(Scanner sc) {
        int w = sc.nextInt();
        System.out.println(w > 2 && w % 2 == 0 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // C02. 71A Way Too Long Words
    // Question: Shorten every word longer than 10 letters to
    //           first letter + count of letters between + last letter.
    // Input : n, then n words              Sample: 2 / word / localization
    // Output: one word per line            -> word / l10n
    // Time  : O(total length)
    // ---------------------------------------------------------------------
    static void wayTooLongWords(Scanner sc) {
        int n = sc.nextInt();
        while (n-- > 0) {
            String word = sc.next();
            if (word.length() > 10) {
                word = "" + word.charAt(0) + (word.length() - 2) + word.charAt(word.length() - 1);
            }
            System.out.println(word);
        }
    }

    // ---------------------------------------------------------------------
    // C03. 231A Team
    // Question: Three friends mark 1 if they are sure about a problem. They
    //           solve it if at least two are sure. How many do they solve?
    // Input : n, then n lines of 3 bits    Sample: 3 / 1 1 0 / 1 1 1 / 1 0 0
    // Output: the count                    -> 2
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void team(Scanner sc) {
        int n = sc.nextInt();
        int solved = 0;
        while (n-- > 0) {
            if (sc.nextInt() + sc.nextInt() + sc.nextInt() >= 2) {
                solved++;
            }
        }
        System.out.println(solved);
    }

    // ---------------------------------------------------------------------
    // C04. 158A Next Round
    // Question: A contestant advances if their score is positive AND at least
    //           the score of the k-th place. Scores are given high to low.
    // Input : n k, then n scores           Sample: 8 5 / 10 9 8 7 7 7 5 5
    // Output: number who advance           -> 6
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void nextRound(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] scores = readInts(sc, n);
        int count = 0;
        for (int score : scores) {
            if (score > 0 && score >= scores[k - 1]) {
                count++;
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // C05. 282A Bit++
    // Question: x starts at 0. Each statement is X++, ++X, X-- or --X.
    //           What is x at the end?
    // Input : n, then n statements         Sample: 2 / X++ / --X
    // Output: x                            -> 0
    // Idea  : The middle character is always '+' or '-'.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void bitPlusPlus(Scanner sc) {
        int n = sc.nextInt();
        int x = 0;
        while (n-- > 0) {
            x += sc.next().charAt(1) == '+' ? 1 : -1;
        }
        System.out.println(x);
    }

    // ---------------------------------------------------------------------
    // C06. 263A Beautiful Matrix
    // Question: A 5x5 matrix has a single 1. Swapping neighbour rows or columns
    //           is one move. Moves needed to bring the 1 to the centre?
    // Input : 25 numbers
    // Output: number of moves
    // Idea  : Manhattan distance from the 1 to cell (2, 2).
    // Time  : O(1)
    // ---------------------------------------------------------------------
    static void beautifulMatrix(Scanner sc) {
        for (int row = 0; row < 5; row++) {
            for (int column = 0; column < 5; column++) {
                if (sc.nextInt() == 1) {
                    System.out.println(Math.abs(row - 2) + Math.abs(column - 2));
                }
            }
        }
    }

    // ---------------------------------------------------------------------
    // C07. 112A Petya and Strings
    // Question: Compare two strings ignoring upper / lower case.
    // Input : two strings                  Sample: abs / Abz
    // Output: -1, 0 or 1                   -> -1
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void petyaAndStrings(Scanner sc) {
        String first = sc.next();
        String second = sc.next();
        System.out.println(Integer.signum(first.compareToIgnoreCase(second)));
    }

    // ---------------------------------------------------------------------
    // C08. 339A Helpful Maths
    // Question: A sum uses only 1, 2 and 3. Rewrite it in increasing order.
    // Input : a string like 3+2+1          Sample: 3+2+1
    // Output: sorted sum                   -> 1+2+3
    // Time  : O(n log n)
    // ---------------------------------------------------------------------
    static void helpfulMaths(Scanner sc) {
        String[] parts = sc.next().split("\\+");
        Arrays.sort(parts);
        System.out.println(String.join("+", parts));
    }

    // ---------------------------------------------------------------------
    // C09. 281A Word Capitalization
    // Question: Make the first letter a capital. Leave the rest unchanged.
    // Input : one word                     Sample: konjac
    // Output: the word                     -> Konjac
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void wordCapitalization(Scanner sc) {
        String word = sc.next();
        System.out.println(Character.toUpperCase(word.charAt(0)) + word.substring(1));
    }

    // ---------------------------------------------------------------------
    // C10. 58A Chat Room
    // Question: Can you delete letters from s so that "hello" is left?
    // Input : one string                   Sample: ahhellllloou
    // Output: YES or NO                    -> YES
    // Idea  : Subsequence check. Move forward in "hello" on every match.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void chatRoom(Scanner sc) {
        String text = sc.next();
        String target = "hello";
        int matched = 0;
        for (int i = 0; i < text.length() && matched < target.length(); i++) {
            if (text.charAt(i) == target.charAt(matched)) {
                matched++;
            }
        }
        System.out.println(matched == target.length() ? "YES" : "NO");
    }

    // =====================================================================
    // SIMPLE MATHS AND LOOPS
    // =====================================================================

    // ---------------------------------------------------------------------
    // C11. 1A Theatre Square
    // Question: Fewest a x a tiles needed to cover an n x m square (tiles may
    //           stick out, but must not be broken).
    // Input : n m a                        Sample: 6 6 4
    // Output: number of tiles              -> 4
    // Idea  : ceil(n / a) * ceil(m / a). Use long: the answer can reach 10^18.
    // Time  : O(1)
    // ---------------------------------------------------------------------
    static void theatreSquare(Scanner sc) {
        long n = sc.nextLong();
        long m = sc.nextLong();
        long a = sc.nextLong();
        System.out.println(((n + a - 1) / a) * ((m + a - 1) / a));
    }

    // ---------------------------------------------------------------------
    // C12. 50A Domino Piling
    // Question: Most 2x1 dominoes that fit on an m x n board.
    // Input : m n                          Sample: 2 4
    // Output: count                        -> 4
    // Idea  : Each domino covers 2 cells, so the answer is (m * n) / 2.
    // Time  : O(1)
    // ---------------------------------------------------------------------
    static void dominoPiling(Scanner sc) {
        System.out.println(sc.nextInt() * sc.nextInt() / 2);
    }

    // ---------------------------------------------------------------------
    // C13. 617A Elephant
    // Question: An elephant walks to point x with steps of length 1 to 5.
    //           Fewest steps?
    // Input : x                            Sample: 12
    // Output: steps                        -> 3
    // Idea  : Always take the biggest step: ceil(x / 5).
    // Time  : O(1)
    // ---------------------------------------------------------------------
    static void elephant(Scanner sc) {
        System.out.println((sc.nextInt() + 4) / 5);
    }

    // ---------------------------------------------------------------------
    // C14. 791A Bear and Big Brother
    // Question: Weight a triples every year, weight b doubles. After how many
    //           years is a strictly bigger than b?
    // Input : a b                          Sample: 4 7
    // Output: years                        -> 2
    // Time  : O(log b)
    // ---------------------------------------------------------------------
    static void bearAndBigBrother(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int years = 0;
        while (a <= b) {
            a *= 3;
            b *= 2;
            years++;
        }
        System.out.println(years);
    }

    // ---------------------------------------------------------------------
    // C15. 116A Tram
    // Question: At each stop a people leave and b people enter. What is the
    //           smallest capacity the tram needs?
    // Input : n, then n lines "a b"        Sample: 4 / 0 3 / 2 5 / 4 2 / 4 0
    // Output: capacity                     -> 6
    // Idea  : Track the people inside and remember the maximum.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void tram(Scanner sc) {
        int n = sc.nextInt();
        int inside = 0;
        int capacity = 0;
        while (n-- > 0) {
            int leave = sc.nextInt();
            int enter = sc.nextInt();
            inside += enter - leave;
            capacity = Math.max(capacity, inside);
        }
        System.out.println(capacity);
    }

    // ---------------------------------------------------------------------
    // C16. 266A Stones on the Table
    // Question: Fewest stones to remove so no two neighbours have the same colour.
    // Input : n, then a string of R G B    Sample: 5 / RRRRR
    // Output: stones to remove             -> 4
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void stonesOnTheTable(Scanner sc) {
        int n = sc.nextInt();
        String stones = sc.next();
        int remove = 0;
        for (int i = 1; i < n; i++) {
            if (stones.charAt(i) == stones.charAt(i - 1)) {
                remove++;
            }
        }
        System.out.println(remove);
    }

    // ---------------------------------------------------------------------
    // C17. 1328A Divisibility Problem
    // Question: In one move add 1 to a. Fewest moves to make a divisible by b?
    // Input : t, then t lines "a b"        Sample: 2 / 10 4 / 13 9
    // Output: one answer per line          -> 2 / 5
    // Idea  : (b - a % b) % b. The last % gives 0 when already divisible.
    // Time  : O(t)
    // ---------------------------------------------------------------------
    static void divisibilityProblem(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            System.out.println((b - a % b) % b);
        }
    }

    // ---------------------------------------------------------------------
    // C18. 1352A Sum of Round Numbers
    // Question: Split n into round numbers (one non-zero digit, like 700).
    // Input : t, then t numbers            Sample: 2 / 5009 / 7
    // Output: how many parts, then the parts
    //         -> 2 / 9 5000 / 1 / 7
    // Idea  : Every non-zero digit becomes one round number.
    // Time  : O(number of digits)
    // ---------------------------------------------------------------------
    static void sumOfRoundNumbers(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            List<String> parts = new ArrayList<>();
            for (int place = 1; n > 0; place *= 10, n /= 10) {
                if (n % 10 != 0) {
                    parts.add(String.valueOf(n % 10 * place));
                }
            }
            System.out.println(parts.size());
            System.out.println(String.join(" ", parts));
        }
    }

    // =====================================================================
    // SORTING / GREEDY / PREFIX SUM / TWO POINTERS
    // =====================================================================

    // ---------------------------------------------------------------------
    // C19. 160A Twins
    // Question: Take the fewest coins so that your sum is strictly more than
    //           the sum of the coins left behind.
    // Input : n, then n coins              Sample: 3 / 2 1 2
    // Output: number of coins              -> 2
    // Idea  : Sort and take the biggest coins first.
    // Time  : O(n log n)
    // ---------------------------------------------------------------------
    static void twins(Scanner sc) {
        int n = sc.nextInt();
        int[] coins = readInts(sc, n);
        Arrays.sort(coins);
        int total = Arrays.stream(coins).sum();
        int mine = 0;
        int taken = 0;
        for (int i = n - 1; mine <= total - mine; i--) {
            mine += coins[i];
            taken++;
        }
        System.out.println(taken);
    }

    // ---------------------------------------------------------------------
    // C20. 580A Kefa and First Steps
    // Question: Length of the longest non-decreasing continuous part.
    // Input : n, then the array            Sample: 6 / 2 2 1 3 4 1
    // Output: length                       -> 3
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void kefaAndFirstSteps(Scanner sc) {
        int n = sc.nextInt();
        int[] numbers = readInts(sc, n);
        int current = 1;
        int best = 1;
        for (int i = 1; i < n; i++) {
            current = numbers[i] >= numbers[i - 1] ? current + 1 : 1;
            best = Math.max(best, current);
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // C21. 279B Books
    // Question: You have t minutes. Starting at any book, read books one after
    //           another, only ones you can finish. Most books?
    // Input : n t, then reading times      Sample: 4 5 / 3 1 2 1
    // Output: number of books              -> 3
    // Idea  : Sliding window. Shrink from the left while the time is over t.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void books(Scanner sc) {
        int n = sc.nextInt();
        long t = sc.nextLong();
        int[] minutes = readInts(sc, n);
        long used = 0;
        int left = 0;
        int best = 0;
        for (int right = 0; right < n; right++) {
            used += minutes[right];
            while (used > t) {
                used -= minutes[left++];
            }
            best = Math.max(best, right - left + 1);
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // C22. 466C Number of Ways
    // Question: In how many ways can the array be cut into 3 non-empty parts
    //           with equal sums?
    // Input : n, then the array            Sample: 5 / 1 2 3 0 3
    // Output: number of ways               -> 2
    // Idea  : The total must divide by 3. Walk left to right: count places where
    //         the prefix is total/3; at each place where it is 2*total/3, add
    //         that count. Stop before the last element (part 3 is not empty).
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void numberOfWays(Scanner sc) {
        int n = sc.nextInt();
        int[] numbers = readInts(sc, n);
        long total = 0;
        for (int number : numbers) {
            total += number;
        }
        if (total % 3 != 0) {
            System.out.println(0);
            return;
        }
        long prefix = 0;
        long firstCuts = 0;
        long ways = 0;
        for (int i = 0; i < n - 1; i++) {
            prefix += numbers[i];
            if (prefix == total / 3 * 2) {      // check this first: parts must not be empty
                ways += firstCuts;
            }
            if (prefix == total / 3) {
                firstCuts++;
            }
        }
        System.out.println(ways);
    }

    // ---------------------------------------------------------------------
    // C23. 977C Less or Equal
    // Question: Print any x (1 to 10^9) such that exactly k elements are <= x,
    //           or -1 if there is no such x.
    // Input : n k, then the array          Sample: 7 4 / 3 7 5 1 10 3 20
    // Output: x                            -> 5
    // Idea  : Sort. For k = 0 the answer is 1 if the smallest is above 1.
    //         Otherwise a[k-1] works unless a[k] is equal to it.
    // Time  : O(n log n)
    // ---------------------------------------------------------------------
    static void lessOrEqual(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] numbers = readInts(sc, n);
        Arrays.sort(numbers);
        if (k == 0) {
            System.out.println(numbers[0] > 1 ? 1 : -1);
        } else if (k < n && numbers[k - 1] == numbers[k]) {
            System.out.println(-1);
        } else {
            System.out.println(numbers[k - 1]);
        }
    }

    // =====================================================================
    // BINARY SEARCH AND DYNAMIC PROGRAMMING
    // =====================================================================

    // ---------------------------------------------------------------------
    // C24. 706B Interesting Drink
    // Question: n shops sell a drink at prices x. For each day with m coins,
    //           how many shops can you buy from?
    // Input : n, prices, q, then q values  Sample: 5 / 3 10 8 6 11 / 4 / 1 10 3 11
    // Output: one count per line           -> 0 / 4 / 1 / 5
    // Idea  : Sort prices, then binary search the first price above m.
    // Time  : O((n + q) log n)
    // ---------------------------------------------------------------------
    static void interestingDrink(Scanner sc) {
        int n = sc.nextInt();
        int[] prices = readInts(sc, n);
        Arrays.sort(prices);
        int q = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (q-- > 0) {
            int money = sc.nextInt();
            int low = 0;
            int high = n;
            while (low < high) {
                int middle = (low + high) / 2;
                if (prices[middle] <= money) {
                    low = middle + 1;
                } else {
                    high = middle;
                }
            }
            out.append(low).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // C25. 189A Cut Ribbon
    // Question: Cut a ribbon of length n into pieces of length a, b or c.
    //           Most pieces?
    // Input : n a b c                      Sample: 5 5 3 2
    // Output: number of pieces             -> 2
    // Idea  : DP. best[len] = 1 + best[len - piece]. Unreachable lengths stay
    //         very negative.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void cutRibbon(Scanner sc) {
        int n = sc.nextInt();
        int[] pieces = readInts(sc, 3);
        int[] best = new int[n + 1];
        Arrays.fill(best, -1_000_000);
        best[0] = 0;
        for (int length = 1; length <= n; length++) {
            for (int piece : pieces) {
                if (length >= piece) {
                    best[length] = Math.max(best[length], best[length - piece] + 1);
                }
            }
        }
        System.out.println(best[n]);
    }

    // ---------------------------------------------------------------------
    // C26. 455A Boredom
    // Question: Picking a number x earns x points but removes every x-1 and
    //           x+1. Most points?
    // Input : n, then the array            Sample: 9 / 1 2 1 3 2 2 2 2 3
    // Output: points                       -> 10
    // Idea  : House Robber on values. points[v] = v * count(v).
    // Time  : O(n + max value)
    // ---------------------------------------------------------------------
    static void boredom(Scanner sc) {
        int n = sc.nextInt();
        long[] points = new long[100_001];
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            points[value] += value;
        }
        long twoBack = 0;
        long oneBack = 0;
        for (long gain : points) {
            long best = Math.max(oneBack, twoBack + gain);
            twoBack = oneBack;
            oneBack = best;
        }
        System.out.println(oneBack);
    }

    // ---------------------------------------------------------------------
    // C27. 1352C K-th Not Divisible by n
    // Question: Find the k-th positive number that n does not divide.
    // Input : t, then t lines "n k"        Sample: 2 / 3 7 / 4 12
    // Output: one answer per line          -> 10 / 15
    // Idea  : Each block of n numbers has n-1 good ones, so we skip
    //         (k - 1) / (n - 1) multiples.
    // Time  : O(1) per test
    // ---------------------------------------------------------------------
    static void kthNotDivisible(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            System.out.println(k + (k - 1) / (n - 1));
        }
    }

    // =====================================================================
    // NUMBER THEORY AND GRAPHS
    // =====================================================================

    // ---------------------------------------------------------------------
    // C28. 230B T-primes
    // Question: Does each number have exactly 3 divisors?
    // Input : n, then n numbers (<= 10^12) Sample: 3 / 4 5 6
    // Output: YES or NO per number         -> YES / NO / NO
    // Idea  : Only squares of primes have 3 divisors. Sieve primes up to 10^6,
    //         then check the square root.
    // Time  : O(10^6 log log 10^6 + n)
    // ---------------------------------------------------------------------
    static void tPrimes(Scanner sc) {
        int limit = 1_000_000;
        boolean[] composite = new boolean[limit + 1];
        composite[0] = true;
        composite[1] = true;
        for (int i = 2; (long) i * i <= limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    composite[j] = true;
                }
            }
        }
        int n = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (n-- > 0) {
            long x = sc.nextLong();
            long root = Math.round(Math.sqrt(x));
            boolean good = root * root == x && !composite[(int) root];
            out.append(good ? "YES" : "NO").append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // C29. 520B Two Buttons
    // Question: A screen shows n. Red doubles it, blue subtracts 1. Fewest
    //           clicks to show m?
    // Input : n m                          Sample: 10 1
    // Output: clicks                       -> 9
    // Idea  : Work backwards from m: halve when even, else add 1, until m <= n.
    //         Then add the difference.
    // Time  : O(log m)
    // ---------------------------------------------------------------------
    static void twoButtons(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int clicks = 0;
        while (m > n) {
            m = m % 2 == 0 ? m / 2 : m + 1;
            clicks++;
        }
        System.out.println(clicks + n - m);
    }

    // ---------------------------------------------------------------------
    // C30. 20C Dijkstra?
    // Question: Print a shortest path from vertex 1 to vertex n in a weighted
    //           undirected graph, or -1 if there is none.
    // Input : n m, then m lines "a b w"
    //         Sample: 5 6 / 1 2 2 / 2 5 5 / 2 3 4 / 1 4 1 / 4 3 3 / 3 5 1
    // Output: the vertices on the path     -> 1 4 3 5
    // Idea  : Dijkstra with a PriorityQueue, remembering each vertex's parent.
    //         Use long distances.
    // Time  : O((n + m) log m)
    // ---------------------------------------------------------------------
    static void dijkstraPath(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int w = sc.nextInt();
            graph.get(a).add(new int[]{b, w});
            graph.get(b).add(new int[]{a, w});
        }
        long[] distance = new long[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[1] = 0;
        PriorityQueue<long[]> queue = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        queue.add(new long[]{0, 1});
        while (!queue.isEmpty()) {
            long[] top = queue.poll();
            int vertex = (int) top[1];
            if (top[0] > distance[vertex]) {
                continue;                       // old entry
            }
            for (int[] edge : graph.get(vertex)) {
                long next = distance[vertex] + edge[1];
                if (next < distance[edge[0]]) {
                    distance[edge[0]] = next;
                    parent[edge[0]] = vertex;
                    queue.add(new long[]{next, edge[0]});
                }
            }
        }
        if (distance[n] == Long.MAX_VALUE) {
            System.out.println(-1);
            return;
        }
        Deque<String> path = new ArrayDeque<>();
        for (int vertex = n; vertex != 0; vertex = parent[vertex]) {
            path.addFirst(String.valueOf(vertex));
        }
        System.out.println(String.join(" ", path));
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeforcesPrep::watermelon, CodeforcesPrep::wayTooLongWords, CodeforcesPrep::team,
                CodeforcesPrep::nextRound, CodeforcesPrep::bitPlusPlus, CodeforcesPrep::beautifulMatrix,
                CodeforcesPrep::petyaAndStrings, CodeforcesPrep::helpfulMaths, CodeforcesPrep::wordCapitalization,
                CodeforcesPrep::chatRoom, CodeforcesPrep::theatreSquare, CodeforcesPrep::dominoPiling,
                CodeforcesPrep::elephant, CodeforcesPrep::bearAndBigBrother, CodeforcesPrep::tram,
                CodeforcesPrep::stonesOnTheTable, CodeforcesPrep::divisibilityProblem, CodeforcesPrep::sumOfRoundNumbers,
                CodeforcesPrep::twins, CodeforcesPrep::kefaAndFirstSteps, CodeforcesPrep::books,
                CodeforcesPrep::numberOfWays, CodeforcesPrep::lessOrEqual, CodeforcesPrep::interestingDrink,
                CodeforcesPrep::cutRibbon, CodeforcesPrep::boredom, CodeforcesPrep::kthNotDivisible,
                CodeforcesPrep::tPrimes, CodeforcesPrep::twoButtons, CodeforcesPrep::dijkstraPath);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
