package codeforces;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODEFORCES PRACTICE - part 5.
 *
 * Each method is named after its contest id (p265A = problem 265A). The
 * questions are written in our own words. In a sample, "/" means a new line.
 *
 * HOW TO USE
 *   javac codeforces/CodeforcesPrep5.java          (from the project folder)
 *   java codeforces.CodeforcesPrep5
 *   (type the problem number 1..39, then the input)
 */
public class CodeforcesPrep5 {

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    static String join(int[] numbers) {
        StringBuilder out = new StringBuilder();
        for (int number : numbers) {
            out.append(number).append(' ');
        }
        return out.toString().trim();
    }

    // ---------------------------------------------------------------------
    // 01. 265A Colorful Stones
    // Question: You start on stone 1 and step forward each time an instruction
    //           matches the colour under you. Where do you end?
    // Input   : stone string, instruction string
    // Output  : final position
    // Sample  : RGB / RRR
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p265A(Scanner sc) {
        String stones = sc.next();
        int at = 0;
        for (char c : sc.next().toCharArray()) {
            if (stones.charAt(at) == c) {
                at++;
            }
        }
        System.out.println(at + 1);
    }

    // ---------------------------------------------------------------------
    // 02. 272A Dima and Friends
    // Question: Friends and Dima show 1 to 5 fingers and counting goes round
    //           from Dima. In how many ways can Dima avoid being picked?
    // Input   : n friends, then their finger counts
    // Output  : number of ways
    // Sample  : 1 / 1
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p272A(Scanner sc) {
        int n = sc.nextInt();
        int sum = Arrays.stream(readInts(sc, n)).sum();
        int ways = 0;
        for (int mine = 1; mine <= 5; mine++) {
            if ((sum + mine) % (n + 1) != 1) {
                ways++;
            }
        }
        System.out.println(ways);
    }

    // ---------------------------------------------------------------------
    // 03. 275A Lights Out
    // Question: A 3x3 grid starts all on. Pressing a light toggles it and its
    //           side neighbours. Show the grid after the given presses.
    // Input   : 9 press counts
    // Output  : 3 rows of 0 and 1
    // Sample  : 1 0 0 / 0 0 0 / 0 0 1
    // Result  : 001 / 010 / 100
    // ---------------------------------------------------------------------
    static void p275A(Scanner sc) {
        int[][] total = new int[5][5];
        for (int r = 1; r <= 3; r++) {
            for (int c = 1; c <= 3; c++) {
                int presses = sc.nextInt();
                total[r][c] += presses;
                total[r - 1][c] += presses;
                total[r + 1][c] += presses;
                total[r][c - 1] += presses;
                total[r][c + 1] += presses;
            }
        }
        for (int r = 1; r <= 3; r++) {
            for (int c = 1; c <= 3; c++) {
                System.out.print(total[r][c] % 2 == 0 ? 1 : 0);
            }
            System.out.println();
        }
    }

    // ---------------------------------------------------------------------
    // 04. 276A Lunch Rush
    // Question: A restaurant gives joy f, minus (t - k) if lunch time t exceeds
    //           the break k. What is the best joy?
    // Input   : n k, then n lines f t
    // Output  : the joy
    // Sample  : 2 5 / 3 3 / 4 5
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p276A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int best = Integer.MIN_VALUE;
        while (n-- > 0) {
            int f = sc.nextInt();
            int t = sc.nextInt();
            best = Math.max(best, f - Math.max(0, t - k));
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 05. 285A Slightly Decreasing Permutations
    // Question: Print a permutation of 1..n with exactly k places where the
    //           next element is smaller.
    // Input   : n k
    // Output  : the permutation
    // Sample  : 5 2
    // Result  : 5 4 1 2 3
    // ---------------------------------------------------------------------
    static void p285A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = i < k ? n - i : i - k + 1;
        }
        System.out.println(join(p));
    }

    // ---------------------------------------------------------------------
    // 06. 289B Polo the Penguin and Matrix
    // Question: In one move add or subtract d from one cell. Fewest moves to
    //           make all cells equal, or -1.
    // Input   : n m d, then the matrix
    // Output  : number of moves
    // Sample  : 2 2 2 / 2 4 / 6 8
    // Result  : 4
    // Idea    : Move everything to the median.
    // ---------------------------------------------------------------------
    static void p289B(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();
        int[] a = readInts(sc, n * m);
        Arrays.sort(a);
        int median = a[a.length / 2];
        int moves = 0;
        for (int value : a) {
            int difference = Math.abs(value - median);
            if (difference % d != 0) {
                System.out.println(-1);
                return;
            }
            moves += difference / d;
        }
        System.out.println(moves);
    }

    // ---------------------------------------------------------------------
    // 07. 294A Shaass and Oskols
    // Question: Birds sit on n wires. Shooting bird y on wire x sends the birds
    //           left of it one wire up and right of it one wire down.
    // Input   : n, counts, m, then m shots x y
    // Output  : birds on each wire
    // Sample  : 3 / 10 10 10 / 1 / 2 5
    // Result  : 14 0 15
    // ---------------------------------------------------------------------
    static void p294A(Scanner sc) {
        int n = sc.nextInt();
        int[] wire = readInts(sc, n);
        int m = sc.nextInt();
        while (m-- > 0) {
            int x = sc.nextInt() - 1;
            int y = sc.nextInt();
            if (x > 0) {
                wire[x - 1] += y - 1;
            }
            if (x < n - 1) {
                wire[x + 1] += wire[x] - y;
            }
            wire[x] = 0;
        }
        for (int birds : wire) {
            System.out.println(birds);
        }
    }

    // ---------------------------------------------------------------------
    // 08. 296A Yaroslav and Permutations
    // Question: Swapping neighbours, can the array be made to have no two equal
    //           neighbours?
    // Input   : n, then n numbers
    // Output  : YES or NO
    // Sample  : 4 / 7 7 7 4
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p296A(Scanner sc) {
        int n = sc.nextInt();
        int[] count = new int[1001];
        int most = 0;
        for (int i = 0; i < n; i++) {
            most = Math.max(most, ++count[sc.nextInt()]);
        }
        System.out.println(most <= (n + 1) / 2 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 09. 304A Pythagorean Theorem II
    // Question: Count right triangles with 1 <= a <= b <= c <= n.
    // Input   : n
    // Output  : the count
    // Sample  : 5
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p304A(Scanner sc) {
        int n = sc.nextInt();
        int count = 0;
        for (int a = 1; a <= n; a++) {
            for (int b = a; b <= n; b++) {
                int square = a * a + b * b;
                int c = (int) Math.round(Math.sqrt(square));
                if (c <= n && c * c == square) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 10. 313A Ilya and Bank Account
    // Question: You may delete the last or the second last digit of n, or
    //           nothing. What is the largest result?
    // Input   : n
    // Output  : the best number
    // Sample  : -10
    // Result  : 0
    // ---------------------------------------------------------------------
    static void p313A(Scanner sc) {
        int n = sc.nextInt();
        int withoutLast = n / 10;
        int withoutSecond = n / 100 * 10 + n % 10;
        System.out.println(Math.max(n, Math.max(withoutLast, withoutSecond)));
    }

    // ---------------------------------------------------------------------
    // 11. 320A Magic Numbers
    // Question: Is the number built only from the pieces 1, 14 and 144?
    // Input   : n
    // Output  : YES or NO
    // Sample  : 114114
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p320A(Scanner sc) {
        System.out.println(sc.next().matches("(144|14|1)+") ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 12. 322A Ciel and Dancing
    // Question: In each song a boy and a girl dance, and at least one of them
    //           is dancing for the first time. Maximize the songs.
    // Input   : n m
    // Output  : count, then the pairs
    // Sample  : 2 1
    // Result  : 2 / 1 1 / 2 1
    // ---------------------------------------------------------------------
    static void p322A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println(n + m - 1);
        for (int girl = 1; girl <= m; girl++) {
            System.out.println("1 " + girl);
        }
        for (int boy = 2; boy <= n; boy++) {
            System.out.println(boy + " 1");
        }
    }

    // ---------------------------------------------------------------------
    // 13. 330A Cakeminator
    // Question: Eat any row or column with no strawberry (S). How many cells
    //           can be eaten?
    // Input   : r c, then r rows
    // Output  : number of cells
    // Sample  : 3 4 / S... / .... / ..S.
    // Result  : 8
    // ---------------------------------------------------------------------
    static void p330A(Scanner sc) {
        int r = sc.nextInt();
        int c = sc.nextInt();
        boolean[] badRow = new boolean[r];
        boolean[] badColumn = new boolean[c];
        for (int i = 0; i < r; i++) {
            String row = sc.next();
            for (int j = 0; j < c; j++) {
                if (row.charAt(j) == 'S') {
                    badRow[i] = true;
                    badColumn[j] = true;
                }
            }
        }
        int eaten = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (!badRow[i] || !badColumn[j]) {
                    eaten++;
                }
            }
        }
        System.out.println(eaten);
    }

    // ---------------------------------------------------------------------
    // 14. 334A Candy Bags
    // Question: Bags hold 1 to n*n candies. Give n brothers n bags each with
    //           equal totals.
    // Input   : n (even)
    // Output  : n lines of bag sizes
    // Sample  : 2
    // Result  : 1 4 / 2 3
    // ---------------------------------------------------------------------
    static void p334A(Scanner sc) {
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            StringBuilder out = new StringBuilder();
            for (int j = 0; j < n / 2; j++) {
                int small = i * n / 2 + j + 1;
                out.append(small).append(' ').append(n * n + 1 - small).append(' ');
            }
            System.out.println(out.toString().trim());
        }
    }

    // ---------------------------------------------------------------------
    // 15. 336A Vasily the Bear and Triangle
    // Question: Find the smallest isosceles right triangle at the origin that
    //           contains the rectangle with corners (0,0) and (x,y).
    // Input   : x y
    // Output  : x1 y1 x2 y2 with x1 < x2
    // Sample  : 10 5
    // Result  : 0 15 15 0
    // ---------------------------------------------------------------------
    static void p336A(Scanner sc) {
        int x = sc.nextInt();
        int y = sc.nextInt();
        int s = Math.abs(x) + Math.abs(y);
        int sx = x > 0 ? s : -s;
        int sy = y > 0 ? s : -s;
        System.out.println(x > 0 ? "0 " + sy + " " + sx + " 0" : sx + " 0 0 " + sy);
    }

    // ---------------------------------------------------------------------
    // 16. 340A The Wall
    // Question: Iahub paints every x-th brick and Floyd every y-th. How many
    //           bricks in [a, b] get both colours?
    // Input   : x y a b
    // Output  : the count
    // Sample  : 2 3 6 18
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p340A(Scanner sc) {
        int x = sc.nextInt();
        int y = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int lcm = x;
        while (lcm % y != 0) {
            lcm += x;
        }
        System.out.println(b / lcm - (a - 1) / lcm);
    }

    // ---------------------------------------------------------------------
    // 17. 342A Xenia and Divisors
    // Question: Split n numbers (each up to 7) into triples a < b < c where a
    //           divides b and b divides c, or print -1.
    // Input   : n, then n numbers
    // Output  : the triples
    // Sample  : 6 / 1 1 2 2 4 6
    // Result  : 1 2 4 / 1 2 6
    // ---------------------------------------------------------------------
    static void p342A(Scanner sc) {
        int n = sc.nextInt();
        int[] c = new int[8];
        for (int i = 0; i < n; i++) {
            c[sc.nextInt()]++;
        }
        int six = c[6];
        int four = c[4];
        int threes = c[3];
        int twoSix = six - threes;                      // triples 1 2 6
        boolean ok = c[5] == 0 && c[7] == 0 && twoSix >= 0
                && c[1] == n / 3 && c[2] == four + twoSix && four + six == n / 3;
        if (!ok) {
            System.out.println(-1);
            return;
        }
        for (int i = 0; i < four; i++) {
            System.out.println("1 2 4");
        }
        for (int i = 0; i < twoSix; i++) {
            System.out.println("1 2 6");
        }
        for (int i = 0; i < threes; i++) {
            System.out.println("1 3 6");
        }
    }

    // ---------------------------------------------------------------------
    // 18. 343A Rational Resistance
    // Question: Fewest unit resistors (series or parallel) to get resistance
    //           a/b.
    // Input   : a b
    // Output  : the count
    // Sample  : 3 2
    // Result  : 3
    // Idea    : Sum of the quotients in Euclid's algorithm.
    // ---------------------------------------------------------------------
    static void p343A(Scanner sc) {
        long a = sc.nextLong();
        long b = sc.nextLong();
        long count = 0;
        while (b != 0) {
            count += a / b;
            long rest = a % b;
            a = b;
            b = rest;
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 19. 349A Cinema Line
    // Question: Tickets cost 25. People pay with 25, 50 or 100 in order. Can
    //           everyone get change?
    // Input   : n, then n notes
    // Output  : YES or NO
    // Sample  : 3 / 25 25 50
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p349A(Scanner sc) {
        int n = sc.nextInt();
        int small = 0;
        int medium = 0;
        while (n-- > 0) {
            int note = sc.nextInt();
            if (note == 25) {
                small++;
            } else if (note == 50) {
                medium++;
                small--;
            } else if (medium > 0) {
                medium--;
                small--;
            } else {
                small -= 3;
            }
            if (small < 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    // ---------------------------------------------------------------------
    // 20. 352A Jeff and Digits
    // Question: From cards showing 0 or 5, make the largest number divisible
    //           by 90, or print -1.
    // Input   : n, then n cards
    // Output  : the number
    // Sample  : 4 / 5 0 5 0
    // Result  : 0
    // ---------------------------------------------------------------------
    static void p352A(Scanner sc) {
        int n = sc.nextInt();
        int fives = Arrays.stream(readInts(sc, n)).sum() / 5;
        int zeros = n - fives;
        if (zeros == 0) {
            System.out.println(-1);
        } else if (fives < 9) {
            System.out.println(0);
        } else {
            System.out.println("5".repeat(fives / 9 * 9) + "0".repeat(zeros));
        }
    }

    // ---------------------------------------------------------------------
    // 21. 361A Levko and Table
    // Question: Print an n x n table where every row and column sums to k.
    // Input   : n k
    // Output  : the table
    // Sample  : 2 4
    // Result  : 4 0 / 0 4
    // ---------------------------------------------------------------------
    static void p361A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int[] row = new int[n];
            row[i] = k;
            System.out.println(join(row));
        }
    }

    // ---------------------------------------------------------------------
    // 22. 379A New Year Candles
    // Question: You have a candles; every b burnt-out candles make a new one.
    //           How many hours of light?
    // Input   : a b
    // Output  : hours
    // Sample  : 4 2
    // Result  : 7
    // ---------------------------------------------------------------------
    static void p379A(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a + (a - 1) / (b - 1));
    }

    // ---------------------------------------------------------------------
    // 23. 384A Coder
    // Question: Place the most non-attacking "coders" (attack side cells) on an
    //           n x n board.
    // Input   : n
    // Output  : count, then the board with C and .
    // Sample  : 2
    // Result  : 2 / C. / .C
    // ---------------------------------------------------------------------
    static void p384A(Scanner sc) {
        int n = sc.nextInt();
        System.out.println((n * n + 1) / 2);
        for (int r = 0; r < n; r++) {
            StringBuilder row = new StringBuilder();
            for (int c = 0; c < n; c++) {
                row.append((r + c) % 2 == 0 ? 'C' : '.');
            }
            System.out.println(row);
        }
    }

    // ---------------------------------------------------------------------
    // 24. 385A Bear and Raspberry
    // Question: Borrow a barrel on day i, sell at x[i], buy back at x[i+1] and
    //           pay c. What is the best profit?
    // Input   : n c, then n prices
    // Output  : profit (0 if none)
    // Sample  : 5 1 / 5 10 7 3 20
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p385A(Scanner sc) {
        int n = sc.nextInt();
        int c = sc.nextInt();
        int[] x = readInts(sc, n);
        int best = 0;
        for (int i = 0; i + 1 < n; i++) {
            best = Math.max(best, x[i] - x[i + 1] - c);
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 25. 387A George and Sleep
    // Question: George woke at s after sleeping for t. When did he go to bed?
    // Input   : s and t as hh:mm
    // Output  : hh:mm
    // Sample  : 05:50 / 05:44
    // Result  : 00:06
    // ---------------------------------------------------------------------
    static void p387A(Scanner sc) {
        String[] s = sc.next().split(":");
        String[] t = sc.next().split(":");
        int woke = Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]);
        int slept = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);
        int bed = (woke - slept + 1440) % 1440;
        System.out.printf("%02d:%02d%n", bed / 60, bed % 60);
    }

    // ---------------------------------------------------------------------
    // 26. 448A Rewards
    // Question: A shelf holds 5 cups or 10 medals, never both. Do all rewards
    //           fit on n shelves?
    // Input   : three cup counts, three medal counts, n
    // Output  : YES or NO
    // Sample  : 1 1 1 / 1 1 1 / 4
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p448A(Scanner sc) {
        int cups = Arrays.stream(readInts(sc, 3)).sum();
        int medals = Arrays.stream(readInts(sc, 3)).sum();
        int n = sc.nextInt();
        System.out.println((cups + 4) / 5 + (medals + 9) / 10 <= n ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 27. 450A Jzzhu and Children
    // Question: Children queue for candy, get m each and rejoin if they want
    //           more. Who goes home last?
    // Input   : n m, then n wishes
    // Output  : child number
    // Sample  : 5 2 / 1 3 1 4 2
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p450A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int last = 1;
        int rounds = 0;
        for (int i = 1; i <= n; i++) {
            int need = (sc.nextInt() + m - 1) / m;
            if (need >= rounds) {
                rounds = need;
                last = i;
            }
        }
        System.out.println(last);
    }

    // ---------------------------------------------------------------------
    // 28. 459A Pashmak and Garden
    // Question: Two trees are corners of a square with sides parallel to the
    //           axes. Find the other two corners, or -1.
    // Input   : x1 y1 x2 y2
    // Output  : x3 y3 x4 y4
    // Sample  : 0 0 0 1
    // Result  : 1 0 1 1
    // ---------------------------------------------------------------------
    static void p459A(Scanner sc) {
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        if (x1 == x2) {
            int side = y2 - y1;
            System.out.println((x1 + side) + " " + y1 + " " + (x2 + side) + " " + y2);
        } else if (y1 == y2) {
            int side = x2 - x1;
            System.out.println(x1 + " " + (y1 + side) + " " + x2 + " " + (y2 + side));
        } else if (Math.abs(x1 - x2) == Math.abs(y1 - y2)) {
            System.out.println(x1 + " " + y2 + " " + x2 + " " + y1);
        } else {
            System.out.println(-1);
        }
    }

    // ---------------------------------------------------------------------
    // 29. 463A Caisa and Sugar
    // Question: With s dollars, buy one sugar. The shop gives change under one
    //           dollar as sweets. What is the most sweets, or -1?
    // Input   : n s, then n lines dollars cents
    // Output  : sweets
    // Sample  : 2 10 / 3 90 / 12 0
    // Result  : 10
    // ---------------------------------------------------------------------
    static void p463A(Scanner sc) {
        int n = sc.nextInt();
        int money = sc.nextInt() * 100;
        int best = -1;
        while (n-- > 0) {
            int price = sc.nextInt() * 100 + sc.nextInt();
            if (price <= money) {
                best = Math.max(best, (money - price) % 100);
            }
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 30. 469A I Wanna Be the Guy
    // Question: Two friends can each pass some levels. Together, can they pass
    //           all n?
    // Input   : n, p and p levels, q and q levels
    // Output  : I become the guy. or Oh, my keyboard!
    // Sample  : 4 / 3 1 2 3 / 2 2 4
    // Result  : I become the guy.
    // ---------------------------------------------------------------------
    static void p469A(Scanner sc) {
        int n = sc.nextInt();
        boolean[] passed = new boolean[n + 1];
        for (int player = 0; player < 2; player++) {
            for (int level : readInts(sc, sc.nextInt())) {
                passed[level] = true;
            }
        }
        for (int level = 1; level <= n; level++) {
            if (!passed[level]) {
                System.out.println("Oh, my keyboard!");
                return;
            }
        }
        System.out.println("I become the guy.");
    }

    // ---------------------------------------------------------------------
    // 31. 479A Expression
    // Question: Put +, * and brackets between a, b and c (kept in order) to get
    //           the largest value.
    // Input   : a, b, c
    // Output  : the value
    // Sample  : 1 2 3
    // Result  : 9
    // ---------------------------------------------------------------------
    static void p479A(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int best = Math.max(a + b + c, a * b * c);
        best = Math.max(best, Math.max((a + b) * c, a * (b + c)));
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 32. 485A Factory
    // Question: Each day production adds a mod m to the stock a. Does the stock
    //           ever become divisible by m?
    // Input   : a m
    // Output  : Yes or No
    // Sample  : 1 5
    // Result  : No
    // ---------------------------------------------------------------------
    static void p485A(Scanner sc) {
        int a = sc.nextInt();
        int m = sc.nextInt();
        for (int day = 0; day < m; day++) {
            a = (a + a % m) % m;
        }
        System.out.println(a == 0 ? "Yes" : "No");
    }

    // ---------------------------------------------------------------------
    // 33. 496A Minimum Difficulty
    // Question: Remove one inner hold so that the largest gap between
    //           neighbours is as small as possible.
    // Input   : n, then n increasing heights
    // Output  : the difficulty
    // Sample  : 3 / 1 4 6
    // Result  : 5
    // ---------------------------------------------------------------------
    static void p496A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        int widest = 0;
        int merged = Integer.MAX_VALUE;
        for (int i = 1; i < a.length; i++) {
            widest = Math.max(widest, a[i] - a[i - 1]);
            if (i >= 2) {
                merged = Math.min(merged, a[i] - a[i - 2]);
            }
        }
        System.out.println(Math.max(widest, merged));
    }

    // ---------------------------------------------------------------------
    // 34. 550A Two Substrings
    // Question: Does the string hold "AB" and "BA" without overlapping?
    // Input   : one string
    // Output  : YES or NO
    // Sample  : ABA
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p550A(Scanner sc) {
        String s = sc.next();
        int ab = s.indexOf("AB");
        int ba = s.indexOf("BA");
        boolean found = (ab >= 0 && s.indexOf("BA", ab + 2) >= 0)
                || (ba >= 0 && s.indexOf("AB", ba + 2) >= 0);
        System.out.println(found ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 35. 599A Patrick and Shopping
    // Question: Roads join home to shops (d1, d2) and the shops (d3). Shortest
    //           trip visiting both and returning?
    // Input   : d1 d2 d3
    // Output  : the length
    // Sample  : 10 20 30
    // Result  : 60
    // ---------------------------------------------------------------------
    static void p599A(Scanner sc) {
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long best = Math.min(a + b + c, 2 * (a + b));
        best = Math.min(best, Math.min(2 * (a + c), 2 * (b + c)));
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 36. 610A Pasha and Stick
    // Question: In how many ways can a stick of length n be cut into 4 integer
    //           sides of a rectangle that is not a square?
    // Input   : n
    // Output  : number of ways
    // Sample  : 6
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p610A(Scanner sc) {
        int n = sc.nextInt();
        System.out.println(n % 2 == 1 ? 0 : (n / 2 - 1) / 2);
    }

    // ---------------------------------------------------------------------
    // 37. 616A Comparing Two Long Integers
    // Question: Compare two huge numbers that may have leading zeros.
    // Input   : a, then b
    // Output  : <, > or =
    // Sample  : 9 / 10
    // Result  : <
    // ---------------------------------------------------------------------
    static void p616A(Scanner sc) {
        String a = sc.next().replaceFirst("^0+", "");
        String b = sc.next().replaceFirst("^0+", "");
        int order = a.length() != b.length() ? a.length() - b.length() : a.compareTo(b);
        System.out.println(order < 0 ? "<" : order > 0 ? ">" : "=");
    }

    // ---------------------------------------------------------------------
    // 38. 1154A Restoring Three Numbers
    // Question: Given a+b, a+c, b+c and a+b+c in any order, find a, b, c.
    // Input   : four numbers
    // Output  : a b c
    // Sample  : 3 6 5 4
    // Result  : 3 2 1
    // ---------------------------------------------------------------------
    static void p1154A(Scanner sc) {
        int[] x = readInts(sc, 4);
        Arrays.sort(x);
        System.out.println((x[3] - x[0]) + " " + (x[3] - x[1]) + " " + (x[3] - x[2]));
    }

    // ---------------------------------------------------------------------
    // 39. 1294A Collecting Coins
    // Question: Can n coins be shared so three sisters with a, b, c coins end
    //           up equal?
    // Input   : t, then t lines a b c n
    // Output  : YES or NO
    // Sample  : 2 / 5 3 2 8 / 100 101 102 105
    // Result  : YES / YES
    // ---------------------------------------------------------------------
    static void p1294A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();
            long n = sc.nextLong();
            long max = Math.max(a, Math.max(b, c));
            long left = n - (3 * max - a - b - c);
            System.out.println(left >= 0 && left % 3 == 0 ? "YES" : "NO");
        }
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeforcesPrep5::p265A, CodeforcesPrep5::p272A, CodeforcesPrep5::p275A, CodeforcesPrep5::p276A,
                CodeforcesPrep5::p285A, CodeforcesPrep5::p289B, CodeforcesPrep5::p294A, CodeforcesPrep5::p296A,
                CodeforcesPrep5::p304A, CodeforcesPrep5::p313A, CodeforcesPrep5::p320A, CodeforcesPrep5::p322A,
                CodeforcesPrep5::p330A, CodeforcesPrep5::p334A, CodeforcesPrep5::p336A, CodeforcesPrep5::p340A,
                CodeforcesPrep5::p342A, CodeforcesPrep5::p343A, CodeforcesPrep5::p349A, CodeforcesPrep5::p352A,
                CodeforcesPrep5::p361A, CodeforcesPrep5::p379A, CodeforcesPrep5::p384A, CodeforcesPrep5::p385A,
                CodeforcesPrep5::p387A, CodeforcesPrep5::p448A, CodeforcesPrep5::p450A, CodeforcesPrep5::p459A,
                CodeforcesPrep5::p463A, CodeforcesPrep5::p469A, CodeforcesPrep5::p479A, CodeforcesPrep5::p485A,
                CodeforcesPrep5::p496A, CodeforcesPrep5::p550A, CodeforcesPrep5::p599A, CodeforcesPrep5::p610A,
                CodeforcesPrep5::p616A, CodeforcesPrep5::p1154A, CodeforcesPrep5::p1294A);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
