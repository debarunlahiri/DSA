package codeforces;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODEFORCES PRACTICE - part 3.
 *
 * Each method is named after its contest id (p9A = problem 9A). The questions
 * are written in our own words. In a sample, "/" means a new line.
 *
 * HOW TO USE
 *   javac codeforces/CodeforcesPrep3.java          (from the project folder)
 *   java codeforces.CodeforcesPrep3
 *   (type the problem number 1..34, then the input)
 */
public class CodeforcesPrep3 {

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    // ---------------------------------------------------------------------
    // 01. 9A Die Roll
    // Question: Two players rolled y and w. A third rolls a die and wins if the
    //           result is at least both. Print the chance as a reduced fraction.
    // Input   : y w
    // Output  : fraction A/B
    // Sample  : 4 2
    // Result  : 1/2
    // ---------------------------------------------------------------------
    static void p9A(Scanner sc) {
        int wins = 7 - Math.max(sc.nextInt(), sc.nextInt());
        String[] answer = {"0/1", "1/6", "1/3", "1/2", "2/3", "5/6", "1/1"};
        System.out.println(answer[wins]);
    }

    // ---------------------------------------------------------------------
    // 02. 32B Borze
    // Question: Decode Borze code: "." is 0, "-." is 1 and "--" is 2.
    // Input   : one Borze string
    // Output  : the ternary number
    // Sample  : .-.--
    // Result  : 012
    // ---------------------------------------------------------------------
    static void p32B(Scanner sc) {
        String code = sc.next();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < code.length(); i++) {
            if (code.charAt(i) == '.') {
                out.append('0');
            } else {
                out.append(code.charAt(++i) == '.' ? '1' : '2');
            }
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 03. 43A Football
    // Question: Each line names the team that scored a goal. Who won? There is
    //           no draw.
    // Input   : n, then n team names
    // Output  : the winning team
    // Sample  : 5 / A / ABA / ABA / A / A
    // Result  : A
    // ---------------------------------------------------------------------
    static void p43A(Scanner sc) {
        int n = sc.nextInt();
        String[] goals = new String[n];
        for (int i = 0; i < n; i++) {
            goals[i] = sc.next();
        }
        Arrays.sort(goals);                             // winner fills the middle
        System.out.println(goals[n / 2]);
    }

    // ---------------------------------------------------------------------
    // 04. 80A Panoramix's Prediction
    // Question: Is m the very next prime after the prime n (both up to 50)?
    // Input   : n m
    // Output  : YES or NO
    // Sample  : 3 5
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p80A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int next = n + 1;
        while (!isPrime(next)) {
            next++;
        }
        System.out.println(next == m ? "YES" : "NO");
    }

    static boolean isPrime(int n) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return n >= 2;
    }

    // ---------------------------------------------------------------------
    // 05. 82A Double Cola
    // Question: Sheldon, Leonard, Penny, Rajesh and Howard queue for cola. Each
    //           drinker rejoins at the end twice. Who drinks can number n?
    // Input   : n
    // Output  : the name
    // Sample  : 6
    // Result  : Sheldon
    // ---------------------------------------------------------------------
    static void p82A(Scanner sc) {
        long n = sc.nextLong() - 1;
        long copies = 1;
        while (n >= 5 * copies) {
            n -= 5 * copies;
            copies *= 2;
        }
        String[] names = {"Sheldon", "Leonard", "Penny", "Rajesh", "Howard"};
        System.out.println(names[(int) (n / copies)]);
    }

    // ---------------------------------------------------------------------
    // 06. 96A Football
    // Question: A string of 0s and 1s shows which team each player is on. Is it
    //           dangerous, meaning 7 or more equal characters in a row?
    // Input   : one string
    // Output  : YES or NO
    // Sample  : 1000000001
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p96A(Scanner sc) {
        String s = sc.next();
        System.out.println(s.contains("0000000") || s.contains("1111111") ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 07. 118A String Task
    // Question: Remove vowels (a, o, y, e, u, i), lower-case the rest and put a
    //           dot before every remaining letter.
    // Input   : one word
    // Output  : the new string
    // Sample  : tour
    // Result  : .t.r
    // ---------------------------------------------------------------------
    static void p118A(Scanner sc) {
        StringBuilder out = new StringBuilder();
        for (char c : sc.next().toLowerCase().toCharArray()) {
            if ("aoyeui".indexOf(c) < 0) {
                out.append('.').append(c);
            }
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 08. 122A Lucky Division
    // Question: Is n divisible by some lucky number (digits only 4 and 7)?
    // Input   : n (up to 1000)
    // Output  : YES or NO
    // Sample  : 47
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p122A(Scanner sc) {
        int n = sc.nextInt();
        String answer = "NO";
        for (int i = 4; i <= n; i++) {
            if (n % i == 0 && String.valueOf(i).matches("[47]+")) {
                answer = "YES";
            }
        }
        System.out.println(answer);
    }

    // ---------------------------------------------------------------------
    // 09. 155A I_love_%username%
    // Question: A result is amazing if it is strictly better than all earlier
    //           ones or strictly worse than all of them. Count amazing results.
    // Input   : n, then n scores
    // Output  : the count
    // Sample  : 5 / 100 50 200 150 200
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p155A(Scanner sc) {
        int n = sc.nextInt();
        int best = sc.nextInt();
        int worst = best;
        int amazing = 0;
        for (int i = 1; i < n; i++) {
            int score = sc.nextInt();
            if (score > best || score < worst) {
                amazing++;
            }
            best = Math.max(best, score);
            worst = Math.min(worst, score);
        }
        System.out.println(amazing);
    }

    // ---------------------------------------------------------------------
    // 10. 208A Dubstep
    // Question: A remix inserted "WUB" around the words of a song. Recover the
    //           original words.
    // Input   : one string
    // Output  : words separated by spaces
    // Sample  : WUBWUBABCWUB
    // Result  : ABC
    // ---------------------------------------------------------------------
    static void p208A(Scanner sc) {
        System.out.println(sc.next().replaceAll("(WUB)+", " ").trim());
    }

    // ---------------------------------------------------------------------
    // 11. 233A Perfect Permutation
    // Question: Build a permutation of 1..n where no element stays in place and
    //           applying it twice gives the identity, or print -1.
    // Input   : n
    // Output  : the permutation
    // Sample  : 4
    // Result  : 2 1 4 3
    // ---------------------------------------------------------------------
    static void p233A(Scanner sc) {
        int n = sc.nextInt();
        if (n % 2 == 1) {
            System.out.println(-1);
            return;
        }
        StringBuilder out = new StringBuilder();
        for (int i = 1; i < n; i += 2) {
            out.append(i + 1).append(' ').append(i).append(' ');
        }
        System.out.println(out.toString().trim());
    }

    // ---------------------------------------------------------------------
    // 12. 270A Fancy Fence
    // Question: Can a regular polygon be built with every angle equal to a?
    // Input   : t, then t angles
    // Output  : YES or NO per angle
    // Sample  : 3 / 30 / 60 / 90
    // Result  : NO / YES / YES
    // ---------------------------------------------------------------------
    static void p270A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int angle = sc.nextInt();
            System.out.println(360 % (180 - angle) == 0 ? "YES" : "NO");
        }
    }

    // ---------------------------------------------------------------------
    // 13. 276C Little Girl and Maximum Sum
    // Question: You may reorder the array before answering range-sum queries.
    //           What is the largest possible total of all answers?
    // Input   : n q, the array, then q lines l r
    // Output  : the total
    // Sample  : 3 3 / 5 3 2 / 1 2 / 2 3 / 1 3
    // Result  : 25
    // Idea    : Give the biggest values to the most used positions.
    // ---------------------------------------------------------------------
    static void p276C(Scanner sc) {
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] a = readInts(sc, n);
        long[] used = new long[n + 1];
        while (q-- > 0) {
            used[sc.nextInt() - 1]++;
            used[sc.nextInt()]--;
        }
        for (int i = 1; i <= n; i++) {
            used[i] += used[i - 1];
        }
        Arrays.sort(used, 0, n);
        Arrays.sort(a);
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += used[i] * a[i];
        }
        System.out.println(total);
    }

    // ---------------------------------------------------------------------
    // 14. 363B Fence
    // Question: Find k planks in a row with the smallest total height. Print the
    //           position of the first one.
    // Input   : n k, then n heights
    // Output  : starting position
    // Sample  : 7 3 / 1 2 6 1 1 7 1
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p363B(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] h = readInts(sc, n);
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += h[i];
        }
        int best = sum;
        int start = 1;
        for (int i = k; i < n; i++) {
            sum += h[i] - h[i - k];
            if (sum < best) {
                best = sum;
                start = i - k + 2;
            }
        }
        System.out.println(start);
    }

    // ---------------------------------------------------------------------
    // 15. 405A Gravity Flip
    // Question: Columns of cubes are shown. Gravity switches to the right. What
    //           are the column heights afterwards?
    // Input   : n, then n heights
    // Output  : new heights
    // Sample  : 4 / 3 2 1 2
    // Result  : 1 2 2 3
    // ---------------------------------------------------------------------
    static void p405A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        Arrays.sort(a);
        StringBuilder out = new StringBuilder();
        for (int value : a) {
            out.append(value).append(' ');
        }
        System.out.println(out.toString().trim());
    }

    // ---------------------------------------------------------------------
    // 16. 432A Choosing Teams
    // Question: Teams have 3 students and each student may take part at most 5
    //           times in total. How many teams can compete k more times?
    // Input   : n k, then n past counts
    // Output  : number of teams
    // Sample  : 5 2 / 0 4 5 1 0
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p432A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int able = 0;
        for (int i = 0; i < n; i++) {
            if (sc.nextInt() + k <= 5) {
                able++;
            }
        }
        System.out.println(able / 3);
    }

    // ---------------------------------------------------------------------
    // 17. 443A Anton and Letters
    // Question: A set of letters is written like {a, b, c}. How many different
    //           letters does it hold?
    // Input   : one line
    // Output  : the count
    // Sample  : {b, a, b, a}
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p443A(Scanner sc) {
        sc.nextLine();                                  // rest of the menu line
        System.out.println(sc.nextLine().chars().filter(Character::isLetter).distinct().count());
    }

    // ---------------------------------------------------------------------
    // 18. 451A Game With Sticks
    // Question: Players take turns removing a crossing point of n and m sticks,
    //           which removes both sticks. Who wins?
    // Input   : n m
    // Output  : Akshat or Malvika
    // Sample  : 2 2
    // Result  : Malvika
    // ---------------------------------------------------------------------
    static void p451A(Scanner sc) {
        int moves = Math.min(sc.nextInt(), sc.nextInt());
        System.out.println(moves % 2 == 1 ? "Akshat" : "Malvika");
    }

    // ---------------------------------------------------------------------
    // 19. 460A Vasya and Socks
    // Question: Vasya has n pairs of socks, wears one a day and gets a new pair
    //           every m-th day. How many days can he wear socks?
    // Input   : n m
    // Output  : number of days
    // Sample  : 9 3
    // Result  : 13
    // ---------------------------------------------------------------------
    static void p460A(Scanner sc) {
        int socks = sc.nextInt();
        int m = sc.nextInt();
        int day = 0;
        while (socks > 0) {
            day++;
            socks--;
            if (day % m == 0) {
                socks++;
            }
        }
        System.out.println(day);
    }

    // ---------------------------------------------------------------------
    // 20. 478A Initial Bet
    // Question: Five players started with the same bet b > 0 and then passed
    //           coins around. Given the final amounts, find b or print -1.
    // Input   : five numbers
    // Output  : b or -1
    // Sample  : 2 5 4 0 4
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p478A(Scanner sc) {
        int sum = Arrays.stream(readInts(sc, 5)).sum();
        System.out.println(sum > 0 && sum % 5 == 0 ? sum / 5 : -1);
    }

    // ---------------------------------------------------------------------
    // 21. 509A Maximum in Table
    // Question: The first row and column of an n x n table are 1. Every other
    //           cell is the sum of the one above and the one to the left. What
    //           is the largest value?
    // Input   : n
    // Output  : the maximum
    // Sample  : 5
    // Result  : 70
    // ---------------------------------------------------------------------
    static void p509A(Scanner sc) {
        int n = sc.nextInt();
        int[] row = new int[n];
        Arrays.fill(row, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                row[j] += row[j - 1];
            }
        }
        System.out.println(row[n - 1]);
    }

    // ---------------------------------------------------------------------
    // 22. 514A Chewbacca and Number
    // Question: You may replace any digit d with 9 - d. Make the number as small
    //           as possible without a leading zero.
    // Input   : x
    // Output  : the smallest number
    // Sample  : 4545
    // Result  : 4444
    // ---------------------------------------------------------------------
    static void p514A(Scanner sc) {
        char[] digits = sc.next().toCharArray();
        for (int i = 0; i < digits.length; i++) {
            int d = digits[i] - '0';
            if (d >= 5 && !(i == 0 && d == 9)) {
                digits[i] = (char) ('0' + 9 - d);
            }
        }
        System.out.println(new String(digits));
    }

    // ---------------------------------------------------------------------
    // 23. 579A Raising Bacteria
    // Question: Bacteria double every night and you may add some any morning.
    //           What is the fewest you must add to see exactly x?
    // Input   : x
    // Output  : the count
    // Sample  : 5
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p579A(Scanner sc) {
        System.out.println(Integer.bitCount(sc.nextInt()));
    }

    // ---------------------------------------------------------------------
    // 24. 581A Vasya the Hipster
    // Question: With a red and b blue socks, how many days can he wear one of
    //           each, and then how many days a matching pair?
    // Input   : a b
    // Output  : two numbers
    // Sample  : 3 1
    // Result  : 1 1
    // ---------------------------------------------------------------------
    static void p581A(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(Math.min(a, b) + " " + Math.abs(a - b) / 2);
    }

    // ---------------------------------------------------------------------
    // 25. 630A Again Twenty Five!
    // Question: What are the last two digits of 5 to the power n (n at least 2)?
    // Input   : n
    // Output  : two digits
    // Sample  : 2
    // Result  : 25
    // ---------------------------------------------------------------------
    static void p630A(Scanner sc) {
        sc.next();
        System.out.println(25);
    }

    // ---------------------------------------------------------------------
    // 26. 758A Holiday Of Equality
    // Question: Give citizens money until all have as much as the richest. What
    //           is the total cost?
    // Input   : n, then n amounts
    // Output  : total
    // Sample  : 5 / 0 1 2 3 4
    // Result  : 10
    // ---------------------------------------------------------------------
    static void p758A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        int max = Arrays.stream(a).max().getAsInt();
        System.out.println(max * a.length - Arrays.stream(a).sum());
    }

    // ---------------------------------------------------------------------
    // 27. 785A Anton and Polyhedrons
    // Question: Count the total faces of the named solids.
    // Input   : n, then n solid names
    // Output  : number of faces
    // Sample  : 4 / Icosahedron / Cube / Tetrahedron / Dodecahedron
    // Result  : 42
    // ---------------------------------------------------------------------
    static void p785A(Scanner sc) {
        int n = sc.nextInt();
        int faces = 0;
        while (n-- > 0) {
            faces += switch (sc.next()) {
                case "Tetrahedron" -> 4;
                case "Cube" -> 6;
                case "Octahedron" -> 8;
                case "Dodecahedron" -> 12;
                default -> 20;
            };
        }
        System.out.println(faces);
    }

    // ---------------------------------------------------------------------
    // 28. 1342A Road To Zero
    // Question: Spend a to change x or y by 1, or b to change both by 1 the same
    //           way. Find the cheapest way to make both zero.
    // Input   : t, then per test: x y, a b
    // Output  : the cost
    // Sample  : 1 / 1 3 / 391 555
    // Result  : 1337
    // ---------------------------------------------------------------------
    static void p1342A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();
            System.out.println(Math.min(x, y) * Math.min(b, 2 * a) + Math.abs(x - y) * a);
        }
    }

    // ---------------------------------------------------------------------
    // 29. 1351A A+B (Trial Problem)
    // Question: Add two integers for each test.
    // Input   : t, then t lines a b
    // Output  : each sum
    // Sample  : 2 / 1 5 / -10 8
    // Result  : 6 / -2
    // ---------------------------------------------------------------------
    static void p1351A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.nextInt() + sc.nextInt());
        }
    }

    // ---------------------------------------------------------------------
    // 30. 1360A Minimal Square
    // Question: Find the smallest square area that holds two a x b rectangles.
    // Input   : t, then t lines a b
    // Output  : the area
    // Sample  : 2 / 3 2 / 4 2
    // Result  : 16 / 16
    // ---------------------------------------------------------------------
    static void p1360A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int side = Math.max(Math.max(a, b), 2 * Math.min(a, b));
            System.out.println(side * side);
        }
    }

    // ---------------------------------------------------------------------
    // 31. 1385A Three Pairwise Maximums
    // Question: Given x, y, z, find a, b, c with x = max(a,b), y = max(a,c) and
    //           z = max(b,c), if possible.
    // Input   : t, then t lines x y z
    // Output  : NO, or YES and a b c (any valid answer)
    // Sample  : 2 / 3 2 3 / 100 50 49
    // Result  : YES / 3 2 2 / NO
    // ---------------------------------------------------------------------
    static void p1385A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int[] v = readInts(sc, 3);
            Arrays.sort(v);
            if (v[1] != v[2]) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
                System.out.println(v[2] + " " + v[0] + " " + v[0]);
            }
        }
    }

    // ---------------------------------------------------------------------
    // 32. 1391A Suborrays
    // Question: Print a permutation of 1..n in which the OR of every subarray is
    //           at least its length.
    // Input   : t, then t values n
    // Output  : one permutation per test
    // Sample  : 1 / 3
    // Result  : 1 2 3
    // ---------------------------------------------------------------------
    static void p1391A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            StringBuilder out = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                out.append(i).append(' ');
            }
            System.out.println(out.toString().trim());
        }
    }

    // ---------------------------------------------------------------------
    // 33. 1409A Yet Another Two Integers Problem
    // Question: In one move add or subtract any value from 1 to 10 to a. Fewest
    //           moves to reach b?
    // Input   : t, then t lines a b
    // Output  : number of moves
    // Sample  : 2 / 5 5 / 13 42
    // Result  : 0 / 3
    // ---------------------------------------------------------------------
    static void p1409A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int difference = Math.abs(sc.nextInt() - sc.nextInt());
            System.out.println((difference + 9) / 10);
        }
    }

    // ---------------------------------------------------------------------
    // 34. 630C Lucky Numbers
    // Question: How many numbers of length 1 to n use only the digits 7 and 8?
    // Input   : n (up to 55)
    // Output  : the count
    // Sample  : 2
    // Result  : 6
    // ---------------------------------------------------------------------
    static void p630C(Scanner sc) {
        System.out.println((1L << (sc.nextInt() + 1)) - 2);
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeforcesPrep3::p9A, CodeforcesPrep3::p32B, CodeforcesPrep3::p43A, CodeforcesPrep3::p80A,
                CodeforcesPrep3::p82A, CodeforcesPrep3::p96A, CodeforcesPrep3::p118A, CodeforcesPrep3::p122A,
                CodeforcesPrep3::p155A, CodeforcesPrep3::p208A, CodeforcesPrep3::p233A, CodeforcesPrep3::p270A,
                CodeforcesPrep3::p276C, CodeforcesPrep3::p363B, CodeforcesPrep3::p405A, CodeforcesPrep3::p432A,
                CodeforcesPrep3::p443A, CodeforcesPrep3::p451A, CodeforcesPrep3::p460A, CodeforcesPrep3::p478A,
                CodeforcesPrep3::p509A, CodeforcesPrep3::p514A, CodeforcesPrep3::p579A, CodeforcesPrep3::p581A,
                CodeforcesPrep3::p630A, CodeforcesPrep3::p758A, CodeforcesPrep3::p785A, CodeforcesPrep3::p1342A,
                CodeforcesPrep3::p1351A, CodeforcesPrep3::p1360A, CodeforcesPrep3::p1385A, CodeforcesPrep3::p1391A,
                CodeforcesPrep3::p1409A, CodeforcesPrep3::p630C);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
