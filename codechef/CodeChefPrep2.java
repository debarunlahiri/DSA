package codechef;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODECHEF PRACTICE - part 2 (continues CodeChefPrep.java).
 *
 * Each method is named after its CodeChef problem code. The comment gives the
 * question, input, output and a sample.
 * In a sample, "/" means a new line.
 *
 * HOW TO USE
 *   javac codechef/CodeChefPrep2.java          (from the project folder)
 *   java codechef.CodeChefPrep2
 *   (type the problem number 1..30, then the input)
 */
public class CodeChefPrep2 {

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // =====================================================================
    // BASICS
    // =====================================================================

    // ---------------------------------------------------------------------
    // 01. FLOW002
    // Question: For each pair of integers A and B, find the remainder when A is divided by
    //           B.
    // Input   : t, then t lines A B
    // Output  : one remainder per test
    // Sample  : 2 / 1 2 / 100 200
    // Result  : 1 / 100
    // ---------------------------------------------------------------------
    static void flow002(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.nextInt() % sc.nextInt());
        }
    }

    // ---------------------------------------------------------------------
    // 02. FLOW005
    // Question: Using notes of 1, 2, 5, 10, 50 and 100, what is the fewest number of notes
    //           that make the amount n?
    // Input   : t, then t amounts
    // Output  : one count per test
    // Sample  : 2 / 1200 / 242
    // Result  : 12 / 7
    // ---------------------------------------------------------------------
    static void flow005(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int money = sc.nextInt();
            int notes = 0;
            for (int note : new int[]{100, 50, 10, 5, 2, 1}) {
                notes += money / note;
                money %= note;
            }
            System.out.println(notes);
        }
    }

    // ---------------------------------------------------------------------
    // 03. FLOW009
    // Question: An item order has a quantity and a price per item. If the quantity is more
    //           than 1000 there is a 10% discount. Find the total cost.
    // Input   : t, then t lines quantity price
    // Output  : total with 6 decimals
    // Sample  : 1 / 100 120
    // Result  : 12000.000000
    // ---------------------------------------------------------------------
    static void flow009(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int quantity = sc.nextInt();
            double total = (double) quantity * sc.nextInt();
            if (quantity > 1000) {
                total *= 0.9;
            }
            System.out.printf("%.6f%n", total);
        }
    }

    // ---------------------------------------------------------------------
    // 04. FLOW011
    // Question: HRA and DA depend on basic salary: below 1500, HRA is 10% and DA 90%;
    //           otherwise HRA is 500 and DA 98%. Find the gross salary.
    // Input   : t, then t basic salaries
    // Output  : gross salary with 2 decimals
    // Sample  : 1 / 1203
    // Result  : 2406.00
    // ---------------------------------------------------------------------
    static void flow011(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            double basic = sc.nextInt();
            double gross = basic < 1500 ? basic * 2 : basic + 500 + basic * 0.98;
            System.out.printf("%.2f%n", gross);
        }
    }

    // ---------------------------------------------------------------------
    // 05. FLOW014
    // Question: Steel is graded on three tests: hardness above 50, carbon below 0.7,
    //           tensile strength above 5600. All three is 10; 1 and 2 is 9; 2 and 3 is 8; 1
    //           and 3 is 7; only one is 6; none is 5.
    // Input   : t, then t lines hardness carbon tensile
    // Output  : one grade per test
    // Sample  : 1 / 53 0.6 5602
    // Result  : 10
    // ---------------------------------------------------------------------
    static void flow014(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            boolean hard = sc.nextDouble() > 50;
            boolean carbon = sc.nextDouble() < 0.7;
            boolean tensile = sc.nextDouble() > 5600;
            int grade;
            if (hard && carbon && tensile) {
                grade = 10;
            } else if (hard && carbon) {
                grade = 9;
            } else if (carbon && tensile) {
                grade = 8;
            } else if (hard && tensile) {
                grade = 7;
            } else if (hard || carbon || tensile) {
                grade = 6;
            } else {
                grade = 5;
            }
            System.out.println(grade);
        }
    }

    // ---------------------------------------------------------------------
    // 06. FLOW016
    // Question: Find the greatest common divisor and least common multiple of A and B.
    // Input   : t, then t lines A B
    // Output  : GCD and LCM
    // Sample  : 1 / 120 140
    // Result  : 20 840
    // ---------------------------------------------------------------------
    static void flow016(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long g = gcd(a, b);
            System.out.println(g + " " + a / g * b);
        }
    }

    // ---------------------------------------------------------------------
    // 07. FLOW017
    // Question: Given three different integers, print the second largest.
    // Input   : t, then t lines of three numbers
    // Output  : one number per test
    // Sample  : 1 / 120 11 400
    // Result  : 120
    // ---------------------------------------------------------------------
    static void flow017(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int[] three = readInts(sc, 3);
            Arrays.sort(three);
            System.out.println(three[1]);
        }
    }

    // ---------------------------------------------------------------------
    // 08. DECINC
    // Question: If n is divisible by 4, increase it by 1, otherwise decrease it by 1.
    // Input   : one integer n
    // Output  : the new value
    // Sample  : 5
    // Result  : 4
    // ---------------------------------------------------------------------
    static void decinc(Scanner sc) {
        int n = sc.nextInt();
        System.out.println(n % 4 == 0 ? n + 1 : n - 1);
    }

    // ---------------------------------------------------------------------
    // 09. REMISS
    // Question: Two guards noted A and B late arrivals of the cook, possibly overlapping.
    //           Find the fewest and most days the cook could have been late.
    // Input   : t, then t lines A B
    // Output  : minimum and maximum
    // Sample  : 1 / 8 8
    // Result  : 8 16
    // ---------------------------------------------------------------------
    static void remiss(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(Math.max(a, b) + " " + (a + b));
        }
    }

    // ---------------------------------------------------------------------
    // 10. CIELAB
    // Question: Compute A - B but give an answer that is wrong in exactly one digit, with
    //           the same number of digits.
    // Input   : A B (A > B)
    // Output  : any such wrong answer
    // Sample  : 5858 1234
    // Result  : 4625
    // ---------------------------------------------------------------------
    static void cielab(Scanner sc) {
        int difference = sc.nextInt() - sc.nextInt();
        System.out.println(difference % 10 == 9 ? difference - 1 : difference + 1);
    }

    // ---------------------------------------------------------------------
    // 11. MUFFINS3
    // Question: A chef packs n muffins into packages of equal size; the leftovers are
    //           yours. Which package size leaves you the most muffins?
    // Input   : t, then t values n
    // Output  : one size per test
    // Sample  : 2 / 2 / 5
    // Result  : 2 / 3
    // ---------------------------------------------------------------------
    static void muffins3(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.nextInt() / 2 + 1);
        }
    }

    // =====================================================================
    // STRINGS
    // =====================================================================

    // ---------------------------------------------------------------------
    // 12. STONES
    // Question: The first string lists jewel types and the second your stones. How many of
    //           your stones are jewels?
    // Input   : t, then per test: jewels, stones
    // Output  : one count per test
    // Sample  : 1 / abc / abcdef
    // Result  : 3
    // ---------------------------------------------------------------------
    static void stones(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String jewels = sc.next();
            String stones = sc.next();
            System.out.println(stones.chars().filter(c -> jewels.indexOf(c) >= 0).count());
        }
    }

    // ---------------------------------------------------------------------
    // 13. CHEFSTUD
    // Question: A string of <, > and * is transformed by reversing the direction of each
    //           arrow. Count the places where "<>" appears afterwards.
    // Input   : t, then t strings
    // Output  : one count per test
    // Sample  : 1 / >><<
    // Result  : 1
    // ---------------------------------------------------------------------
    static void chefstud(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int count = 0;
            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i - 1) == '>' && s.charAt(i) == '<') {
                    count++;
                }
            }
            System.out.println(count);
        }
    }

    // ---------------------------------------------------------------------
    // 14. HEADBOB
    // Question: A person is INDIAN if their gestures contain I, NOT INDIAN if they contain
    //           Y, and NOT SURE if only N.
    // Input   : t, then per test: n, gesture string
    // Output  : one verdict per test
    // Sample  : 1 / 2 / NI
    // Result  : INDIAN
    // ---------------------------------------------------------------------
    static void headbob(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            sc.nextInt();
            String gestures = sc.next();
            if (gestures.contains("I")) {
                System.out.println("INDIAN");
            } else if (gestures.contains("Y")) {
                System.out.println("NOT INDIAN");
            } else {
                System.out.println("NOT SURE");
            }
        }
    }

    // ---------------------------------------------------------------------
    // 15. ONP
    // Question: Convert a fully bracketed expression with lowercase operands and + - * / ^
    //           into postfix (Reverse Polish) form.
    // Input   : t, then t expressions
    // Output  : one postfix string per test
    // Sample  : 1 / (a+(b*c))
    // Result  : abc*+
    // ---------------------------------------------------------------------
    static void onp(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            StringBuilder out = new StringBuilder();
            Deque<Character> stack = new ArrayDeque<>();
            for (char c : sc.next().toCharArray()) {
                if (Character.isLetter(c)) {
                    out.append(c);
                } else if (c == ')') {
                    while (stack.peek() != '(') {
                        out.append(stack.pop());
                    }
                    stack.pop();
                } else {
                    stack.push(c);                      // every operation is bracketed
                }
            }
            while (!stack.isEmpty()) {
                out.append(stack.pop());
            }
            System.out.println(out);
        }
    }

    // =====================================================================
    // ARRAYS, GREEDY AND SORTING
    // =====================================================================

    // ---------------------------------------------------------------------
    // 16. HORSES
    // Question: From n horses with given skills, pick two for a race so that their skill
    //           difference is as small as possible.
    // Input   : t, then per test: n, skills
    // Output  : one difference per test
    // Sample  : 1 / 5 / 4 9 1 32 13
    // Result  : 3
    // ---------------------------------------------------------------------
    static void horses(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] s = readInts(sc, n);
            Arrays.sort(s);
            int best = Integer.MAX_VALUE;
            for (int i = 1; i < n; i++) {
                best = Math.min(best, s[i] - s[i - 1]);
            }
            System.out.println(best);
        }
    }

    // ---------------------------------------------------------------------
    // 17. SMPAIR
    // Question: Find the smallest possible sum of two different elements of the sequence.
    // Input   : t, then per test: n, sequence
    // Output  : one sum per test
    // Sample  : 1 / 4 / 5 1 3 4
    // Result  : 4
    // ---------------------------------------------------------------------
    static void smpair(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = readInts(sc, n);
            Arrays.sort(a);
            System.out.println(a[0] + a[1]);
        }
    }

    // ---------------------------------------------------------------------
    // 18. MAXDIFF
    // Question: Split n item weights into two groups with exactly K items in one, so the
    //           difference of total weights is largest.
    // Input   : t, then per test: n K, weights
    // Output  : one difference per test
    // Sample  : 1 / 5 2 / 8 4 5 2 10
    // Result  : 17
    // ---------------------------------------------------------------------
    static void maxdiff(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] w = readInts(sc, n);
            Arrays.sort(w);
            long total = 0;
            long light = 0;
            for (int i = 0; i < n; i++) {
                total += w[i];
                if (i < Math.min(k, n - k)) {
                    light += w[i];
                }
            }
            System.out.println(total - 2 * light);
        }
    }

    // ---------------------------------------------------------------------
    // 19. ZCO14003
    // Question: Each of n buyers pays at most their budget. You choose one price for your
    //           app; everyone who can afford it buys. Find the largest revenue.
    // Input   : n, then n budgets
    // Output  : the revenue
    // Sample  : 4 / 30 20 53 14
    // Result  : 60
    // ---------------------------------------------------------------------
    static void zco14003(Scanner sc) {
        int n = sc.nextInt();
        int[] budget = readInts(sc, n);
        Arrays.sort(budget);
        long best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, (long) budget[i] * (n - i));
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 20. JOHNY
    // Question: Songs have distinct lengths. Given the position k of Uncle Johny's song,
    //           find its position after sorting by length.
    // Input   : t, then per test: n, lengths, k
    // Output  : one position per test
    // Sample  : 1 / 4 / 1 3 4 2 / 2
    // Result  : 3
    // ---------------------------------------------------------------------
    static void johny(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] songs = readInts(sc, n);
            int johnys = songs[sc.nextInt() - 1];
            int position = 1;
            for (int length : songs) {
                if (length < johnys) {
                    position++;
                }
            }
            System.out.println(position);
        }
    }

    // ---------------------------------------------------------------------
    // 21. ANUUND
    // Question: Reorder the array so that a1 <= a2 >= a3 <= a4 >= ... Any valid order is
    //           accepted.
    // Input   : t, then per test: n, array
    // Output  : the reordered array
    // Sample  : 1 / 3 / 3 2 1
    // Result  : 1 3 2
    // ---------------------------------------------------------------------
    static void anuund(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = readInts(sc, n);
            Arrays.sort(a);
            for (int i = 1; i + 1 < n; i += 2) {
                int swap = a[i];
                a[i] = a[i + 1];
                a[i + 1] = swap;
            }
            StringBuilder out = new StringBuilder();
            for (int value : a) {
                out.append(value).append(' ');
            }
            System.out.println(out.toString().trim());
        }
    }

    // ---------------------------------------------------------------------
    // 22. KTTABLE
    // Question: Student i may use the kitchen from time A[i-1] to A[i] and needs B[i]
    //           minutes. How many can finish?
    // Input   : t, then per test: n, A, B
    // Output  : one count per test
    // Sample  : 1 / 3 / 1 10 15 / 1 10 3
    // Result  : 2
    // ---------------------------------------------------------------------
    static void kttable(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] end = readInts(sc, n);
            int[] need = readInts(sc, n);
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (need[i] <= end[i] - (i == 0 ? 0 : end[i - 1])) {
                    count++;
                }
            }
            System.out.println(count);
        }
    }

    // ---------------------------------------------------------------------
    // 23. RAINBOWA
    // Question: A rainbow array reads the same both ways and climbs 1, 2, ..., 7 to the
    //           middle, stepping by at most one value. Check the array.
    // Input   : t, then per test: n, array
    // Output  : yes or no
    // Sample  : 1 / 13 / 1 2 3 4 5 6 7 6 5 4 3 2 1
    // Result  : yes
    // ---------------------------------------------------------------------
    static void rainbowa(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = readInts(sc, n);
            boolean good = a[0] == 1 && a[n / 2] == 7;
            for (int i = 0; i < n && good; i++) {
                good = a[i] == a[n - 1 - i];
            }
            for (int i = 1; i <= n / 2 && good; i++) {
                good = a[i] == a[i - 1] || a[i] == a[i - 1] + 1;
            }
            System.out.println(good ? "yes" : "no");
        }
    }

    // ---------------------------------------------------------------------
    // 24. CSUM
    // Question: Find two positions whose values add up to the target X, or print -1.
    // Input   : t, then per test: n X, n values
    // Output  : the two positions (from 1) or -1
    // Sample  : 1 / 4 9 / 2 7 11 15
    // Result  : 1 2
    // ---------------------------------------------------------------------
    static void csum(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long target = sc.nextLong();
            Map<Long, Integer> seen = new HashMap<>();
            String answer = "-1";
            for (int i = 1; i <= n; i++) {
                long value = sc.nextLong();
                Integer other = seen.get(target - value);
                if (other != null) {
                    answer = other + " " + i;
                }
                seen.put(value, i);
            }
            System.out.println(answer);
        }
    }

    // =====================================================================
    // MATHS AND SIMULATION
    // =====================================================================

    // ---------------------------------------------------------------------
    // 25. RECIPE
    // Question: Reduce the ingredient amounts of a recipe as far as possible while keeping
    //           every amount a whole number with the same ratios.
    // Input   : t, then per test on one line: n and n amounts
    // Output  : the reduced amounts
    // Sample  : 2 / 2 4 4 / 3 2 3 4
    // Result  : 1 1 / 2 3 4
    // ---------------------------------------------------------------------
    static void recipe(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = readInts(sc, n);
            long g = 0;
            for (int value : a) {
                g = gcd(g, value);
            }
            StringBuilder out = new StringBuilder();
            for (int value : a) {
                out.append(value / g).append(' ');
            }
            System.out.println(out.toString().trim());
        }
    }

    // ---------------------------------------------------------------------
    // 26. CONFLIP
    // Question: n coins all start as heads (1) or tails (2). In round i the first i coins
    //           are flipped. After n rounds, how many coins show the asked side (1 heads, 2
    //           tails)?
    // Input   : t, then per test: g, and g lines I N Q
    // Output  : one count per game
    // Sample  : 1 / 2 / 1 5 1 / 1 5 2
    // Result  : 2 / 3
    // ---------------------------------------------------------------------
    static void conflip(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int games = sc.nextInt();
            while (games-- > 0) {
                int start = sc.nextInt();
                long n = sc.nextLong();
                int asked = sc.nextInt();
                System.out.println(start == asked ? n / 2 : n - n / 2);
            }
        }
    }

    // ---------------------------------------------------------------------
    // 27. NUKES
    // Question: A particles are fed into K chambers. A chamber holds at most N; one more
    //           destroys all in it and passes one particle to the next chamber. Show the
    //           final counts.
    // Input   : A N K
    // Output  : K counts
    // Sample  : 3 1 3
    // Result  : 1 1 0
    // ---------------------------------------------------------------------
    static void nukes(Scanner sc) {
        long a = sc.nextLong();
        long base = sc.nextLong() + 1;
        int k = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < k; i++) {
            out.append(a % base).append(' ');
            a /= base;
        }
        System.out.println(out.toString().trim());
    }

    // ---------------------------------------------------------------------
    // 28. CRDGAME
    // Question: In each round Chef and Morty show a card and the larger digit sum gets a
    //           point (both on a tie). Print the winner (0 Chef, 1 Morty, 2 draw) and their
    //           points.
    // Input   : t, then per test: n, n lines A B
    // Output  : winner and points
    // Sample  : 1 / 3 / 10 4 / 8 12 / 7 6
    // Result  : 0 2
    // ---------------------------------------------------------------------
    static void crdgame(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int chef = 0;
            int morty = 0;
            while (n-- > 0) {
                int a = sc.next().chars().map(c -> c - '0').sum();
                int b = sc.next().chars().map(c -> c - '0').sum();
                if (a >= b) {
                    chef++;
                }
                if (b >= a) {
                    morty++;
                }
            }
            int winner = chef > morty ? 0 : morty > chef ? 1 : 2;
            System.out.println(winner + " " + Math.max(chef, morty));
        }
    }

    // ---------------------------------------------------------------------
    // 29. PERMUT2
    // Question: A permutation is ambiguous if it equals its inverse. Check each one.
    // Input   : several tests: n then the permutation; ends with 0
    // Output  : ambiguous or not ambiguous
    // Sample  : 4 / 2 1 4 3 / 0
    // Result  : ambiguous
    // ---------------------------------------------------------------------
    static void permut2(Scanner sc) {
        int n = sc.nextInt();
        while (n != 0) {
            int[] p = readInts(sc, n);
            boolean same = true;
            for (int i = 0; i < n; i++) {
                if (p[p[i] - 1] != i + 1) {
                    same = false;
                }
            }
            System.out.println(same ? "ambiguous" : "not ambiguous");
            n = sc.nextInt();
        }
    }

    // ---------------------------------------------------------------------
    // 30. PPSUM
    // Question: sum(n) is 1 + 2 + ... + n. Apply it d times, starting at n.
    // Input   : t, then t lines d n
    // Output  : one result per test
    // Sample  : 2 / 1 4 / 2 4
    // Result  : 10 / 55
    // ---------------------------------------------------------------------
    static void ppsum(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int d = sc.nextInt();
            long n = sc.nextLong();
            while (d-- > 0) {
                n = n * (n + 1) / 2;
            }
            System.out.println(n);
        }
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeChefPrep2::flow002, CodeChefPrep2::flow005, CodeChefPrep2::flow009, CodeChefPrep2::flow011,
                CodeChefPrep2::flow014, CodeChefPrep2::flow016, CodeChefPrep2::flow017, CodeChefPrep2::decinc,
                CodeChefPrep2::remiss, CodeChefPrep2::cielab, CodeChefPrep2::muffins3, CodeChefPrep2::stones,
                CodeChefPrep2::chefstud, CodeChefPrep2::headbob, CodeChefPrep2::onp, CodeChefPrep2::horses,
                CodeChefPrep2::smpair, CodeChefPrep2::maxdiff, CodeChefPrep2::zco14003, CodeChefPrep2::johny,
                CodeChefPrep2::anuund, CodeChefPrep2::kttable, CodeChefPrep2::rainbowa, CodeChefPrep2::csum,
                CodeChefPrep2::recipe, CodeChefPrep2::conflip, CodeChefPrep2::nukes, CodeChefPrep2::crdgame,
                CodeChefPrep2::permut2, CodeChefPrep2::ppsum);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
