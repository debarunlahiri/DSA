package codechef;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODECHEF PRACTICE - well known beginner and easy-medium problems.
 *
 * Each problem has its CodeChef code (for example FLOW001), so you can search it
 * on codechef.com, read the full statement and submit your own answer. The text
 * here is only a short summary in simple words.
 *
 * HOW TO USE
 *   javac codechef/CodeChefPrep.java          (from the project folder)
 *   java codechef.CodeChefPrep
 *   (type the problem number H01..H24 as 1..24, then the sample input)
 *
 * SUBMITTING ON CODECHEF
 *   Copy the body of one method into main() of a class named Main, and remove
 *   the problem-number line. Copy the memo map and coinValue() too for H22.
 *
 * SECTIONS
 *   H01-H10   Basics: input, output, digits, conditions
 *   H11-H16   Maths: factorials, square roots, primes
 *   H17-H21   Arrays and strings
 *   H22-H24   Recursion, dynamic programming and large input
 */
public class CodeChefPrep {

    // =====================================================================
    // BASICS
    // =====================================================================

    // ---------------------------------------------------------------------
    // H01. START01 - Number Mirror
    // Question: Print the number you are given.
    // Input : n                            Sample: 123
    // Output: n                            -> 123
    // ---------------------------------------------------------------------
    static void numberMirror(Scanner sc) {
        System.out.println(sc.nextLong());
    }

    // ---------------------------------------------------------------------
    // H02. FLOW001 - Add Two Numbers
    // Input : t, then t lines "a b"        Sample: 2 / 1 2 / 100 200
    // Output: each sum                     -> 3 / 300
    // Time  : O(t)
    // ---------------------------------------------------------------------
    static void addTwoNumbers(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.nextLong() + sc.nextLong());
        }
    }

    // ---------------------------------------------------------------------
    // H03. FLOW004 - First and Last Digit
    // Question: Add the first and the last digit of n.
    // Input : t, then t numbers            Sample: 2 / 1234 / 124894
    // Output: each sum                     -> 5 / 5
    // Time  : O(number of digits)
    // ---------------------------------------------------------------------
    static void firstAndLastDigit(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String n = sc.next();
            System.out.println((n.charAt(0) - '0') + (n.charAt(n.length() - 1) - '0'));
        }
    }

    // ---------------------------------------------------------------------
    // H04. FLOW006 - Sum of Digits
    // Input : t, then t numbers            Sample: 2 / 12345 / 31203
    // Output: each digit sum               -> 15 / 9
    // Time  : O(number of digits)
    // ---------------------------------------------------------------------
    static void sumOfDigits(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            System.out.println(sum);
        }
    }

    // ---------------------------------------------------------------------
    // H05. FLOW007 - Reverse The Number
    // Input : t, then t numbers            Sample: 2 / 12345 / 2300
    // Output: reversed (no leading zeros)  -> 54321 / 32
    // Time  : O(number of digits)
    // ---------------------------------------------------------------------
    static void reverseNumber(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int reversed = 0;
            while (n > 0) {
                reversed = reversed * 10 + n % 10;
                n /= 10;
            }
            System.out.println(reversed);
        }
    }

    // ---------------------------------------------------------------------
    // H06. HS08TEST - ATM
    // Question: Withdraw x from balance y. It works only if x is a multiple
    //           of 5 and y covers x plus a 0.50 charge. Print the new balance.
    // Input : x y                          Sample: 30 120.00
    // Output: balance, 2 decimals          -> 89.50
    // ---------------------------------------------------------------------
    static void atm(Scanner sc) {
        int x = sc.nextInt();
        double y = sc.nextDouble();
        if (x % 5 == 0 && x + 0.50 <= y) {
            y -= x + 0.50;
        }
        System.out.printf("%.2f%n", y);
    }

    // ---------------------------------------------------------------------
    // H07. FLOW010 - ID and Ship
    // Question: Map a letter to a ship class (either case).
    // Input : t, then t letters            Sample: 3 / B / c / D
    // Output: -> BattleShip / Cruiser / Destroyer
    // ---------------------------------------------------------------------
    static void idAndShip(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            char id = Character.toUpperCase(sc.next().charAt(0));
            switch (id) {
                case 'B' -> System.out.println("BattleShip");
                case 'C' -> System.out.println("Cruiser");
                case 'D' -> System.out.println("Destroyer");
                default -> System.out.println("Frigate");
            }
        }
    }

    // ---------------------------------------------------------------------
    // H08. FLOW013 - Valid Triangles
    // Question: Are these three angles a triangle?
    // Input : t, then t lines "a b c"      Sample: 2 / 40 40 100 / 45 45 45
    // Output: -> YES / NO
    // Idea  : The angles of a triangle add to 180.
    // ---------------------------------------------------------------------
    static void validTriangle(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int sum = sc.nextInt() + sc.nextInt() + sc.nextInt();
            System.out.println(sum == 180 ? "YES" : "NO");
        }
    }

    // ---------------------------------------------------------------------
    // H09. CHOPRT - Chef and Operators
    // Question: Print <, > or = for two numbers.
    // Input : t, then t lines "a b"        Sample: 3 / 10 20 / 20 10 / 10 10
    // Output: -> < / > / =
    // ---------------------------------------------------------------------
    static void chefAndOperators(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            System.out.println(a < b ? "<" : a > b ? ">" : "=");
        }
    }

    // ---------------------------------------------------------------------
    // H10. LUCKFOUR - Lucky Four
    // Question: Count the digit 4 in each number.
    // Input : t, then t numbers            Sample: 3 / 447474 / 228 / 6664
    // Output: -> 4 / 0 / 1
    // Time  : O(number of digits)
    // ---------------------------------------------------------------------
    static void luckyFour(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.next().chars().filter(c -> c == '4').count());
        }
    }

    // =====================================================================
    // MATHS
    // =====================================================================

    // ---------------------------------------------------------------------
    // H11. FLOW018 - Small Factorial
    // Input : t, then t numbers (<= 20)    Sample: 3 / 3 / 4 / 5
    // Output: -> 6 / 24 / 120
    // Idea  : 20! still fits in a long.
    // ---------------------------------------------------------------------
    static void smallFactorial(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            System.out.println(result);
        }
    }

    // ---------------------------------------------------------------------
    // H12. FCTRL2 - Big Factorial
    // Input : t, then t numbers (<= 100)   Sample: 2 / 5 / 25
    // Output: -> 120 / 15511210043330985984000000
    // Idea  : Too big for long, so use BigInteger.
    // ---------------------------------------------------------------------
    static void bigFactorial(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            BigInteger result = BigInteger.ONE;
            for (int i = 2; i <= n; i++) {
                result = result.multiply(BigInteger.valueOf(i));
            }
            System.out.println(result);
        }
    }

    // ---------------------------------------------------------------------
    // H13. FCTRL - Trailing Zeros of a Factorial
    // Question: How many zeros are at the end of n! ?
    // Input : t, then t numbers            Sample: 3 / 3 / 60 / 100
    // Output: -> 0 / 14 / 24
    // Idea  : Each zero needs a factor 5. Count n/5 + n/25 + n/125 + ...
    // Time  : O(log n)
    // ---------------------------------------------------------------------
    static void trailingZeros(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long zeros = 0;
            while (n > 0) {
                n /= 5;
                zeros += n;
            }
            System.out.println(zeros);
        }
    }

    // ---------------------------------------------------------------------
    // H14. FSQRT - Finding Square Roots
    // Question: Print the whole-number part of the square root.
    // Input : t, then t numbers            Sample: 3 / 10 / 5 / 10000
    // Output: -> 3 / 2 / 100
    // ---------------------------------------------------------------------
    static void squareRoot(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println((int) Math.sqrt(sc.nextInt()));
        }
    }

    // ---------------------------------------------------------------------
    // H15. PRB01 - Primality Test
    // Input : t, then t numbers            Sample: 3 / 23 / 4 / 1
    // Output: yes or no                    -> yes / no / no
    // Idea  : Try divisors up to the square root.
    // Time  : O(sqrt n)
    // ---------------------------------------------------------------------
    static void primalityTest(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            boolean prime = n >= 2;
            for (long i = 2; i * i <= n && prime; i++) {
                prime = n % i != 0;
            }
            System.out.println(prime ? "yes" : "no");
        }
    }

    // ---------------------------------------------------------------------
    // H16. PALL01 - Palindrome Number
    // Question: If the number is a palindrome print "wins", else "loses".
    // Input : t, then t numbers            Sample: 3 / 131 / 908 / 7
    // Output: -> wins / loses / wins
    // ---------------------------------------------------------------------
    static void palindromeNumber(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String n = sc.next();
            boolean same = new StringBuilder(n).reverse().toString().equals(n);
            System.out.println(same ? "wins" : "loses");
        }
    }

    // =====================================================================
    // ARRAYS AND STRINGS
    // =====================================================================

    // ---------------------------------------------------------------------
    // H17. CARVANS - Carvans
    // Question: Cars on a one-lane road cannot pass. How many drive at their
    //           own maximum speed?
    // Input : t, then n and n speeds       Sample: 1 / 3 / 8 3 6
    // Output: -> 2
    // Idea  : A car is free if it is not faster than every car ahead of it.
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void carvans(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int slowest = Integer.MAX_VALUE;
            int free = 0;
            for (int i = 0; i < n; i++) {
                int speed = sc.nextInt();
                if (speed <= slowest) {
                    free++;
                    slowest = speed;
                }
            }
            System.out.println(free);
        }
    }

    // ---------------------------------------------------------------------
    // H18. TLG - The Lead Game
    // Question: After each round the total scores are compared. Who had the
    //           largest lead, and how big was it?
    // Input : n, then n lines "p1 p2"
    //         Sample: 5 / 140 82 / 89 134 / 90 110 / 112 106 / 88 90
    // Output: winner and lead              -> 1 58
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void leadGame(Scanner sc) {
        int n = sc.nextInt();
        int total = 0;                          // player 1 total minus player 2 total
        int winner = 1;
        int lead = 0;
        while (n-- > 0) {
            total += sc.nextInt() - sc.nextInt();
            if (Math.abs(total) > lead) {
                lead = Math.abs(total);
                winner = total > 0 ? 1 : 2;
            }
        }
        System.out.println(winner + " " + lead);
    }

    // ---------------------------------------------------------------------
    // H19. STFOOD - Chef and Street Food
    // Question: For each food there are S rival stores, P customers and price V.
    //           Customers split equally between the S + 1 stores. Best profit?
    // Input : t, then n and n lines "S P V"
    //         Sample: 1 / 3 / 4 6 8 / 2 6 6 / 1 4 3
    // Output: -> 12
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void streetFood(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long best = 0;
            while (n-- > 0) {
                long stores = sc.nextLong();
                long people = sc.nextLong();
                long price = sc.nextLong();
                best = Math.max(best, people / (stores + 1) * price);
            }
            System.out.println(best);
        }
    }

    // ---------------------------------------------------------------------
    // H20. LAPIN - Lapindromes
    // Question: Split the string into halves (skip the middle letter if the
    //           length is odd). Do both halves use the same letters the same
    //           number of times?
    // Input : t, then t strings            Sample: 3 / gaga / abcde / rotor
    // Output: -> YES / NO / YES
    // Idea  : Sort both halves and compare.
    // Time  : O(n log n)
    // ---------------------------------------------------------------------
    static void lapindromes(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String text = sc.next();
            int half = text.length() / 2;
            char[] left = text.substring(0, half).toCharArray();
            char[] right = text.substring(text.length() - half).toCharArray();
            Arrays.sort(left);
            Arrays.sort(right);
            System.out.println(Arrays.equals(left, right) ? "YES" : "NO");
        }
    }

    // ---------------------------------------------------------------------
    // H21. TSORT - Turbo Sort
    // Question: Print n numbers in increasing order (n up to 10^6).
    // Input : n, then n numbers            Sample: 5 / 5 3 6 7 1
    // Output: one per line                 -> 1 / 3 / 5 / 6 / 7
    // Idea  : Build the output in a StringBuilder and print once.
    // Time  : O(n log n)
    // ---------------------------------------------------------------------
    static void turboSort(Scanner sc) {
        int n = sc.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        Arrays.sort(numbers);
        StringBuilder out = new StringBuilder();
        for (int number : numbers) {
            out.append(number).append('\n');
        }
        System.out.print(out);
    }

    // =====================================================================
    // RECURSION, DYNAMIC PROGRAMMING AND LARGE INPUT
    // =====================================================================

    static final Map<Long, Long> memo = new HashMap<>();

    static long coinValue(long n) {
        if (n < 12) {
            return n;                           // below 12, exchanging never helps
        }
        Long known = memo.get(n);
        if (known != null) {
            return known;
        }
        long best = Math.max(n, coinValue(n / 2) + coinValue(n / 3) + coinValue(n / 4));
        memo.put(n, best);
        return best;
    }

    // ---------------------------------------------------------------------
    // H22. COINS - Bytelandian Gold Coins
    // Question: A coin n can be sold for n, or changed into coins n/2, n/3 and
    //           n/4 (rounded down). Most money from one coin?
    // Input : numbers until end of input   Sample: 12 / 2
    // Output: -> 13 / 2
    // Idea  : Recursion with memory (memoization) in a HashMap.
    // Note  : Typing by hand? Press Ctrl+D (Ctrl+Z on Windows) to finish.
    // ---------------------------------------------------------------------
    static void goldCoins(Scanner sc) {
        while (sc.hasNextLong()) {
            System.out.println(coinValue(sc.nextLong()));
        }
    }

    // ---------------------------------------------------------------------
    // H23. SUMTRIAN - Sums in a Triangle
    // Question: Go from the top to the bottom of a number triangle, moving down
    //           or down-right. Largest sum?
    // Input : t, then n and the n rows     Sample: 1 / 3 / 1 / 2 1 / 1 2 3
    // Output: -> 5
    // Idea  : DP in one array. Update each row from right to left.
    // Time  : O(n^2)
    // ---------------------------------------------------------------------
    static void triangleSum(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] best = new int[n + 1];        // best[0] stays 0 as a border
            for (int row = 1; row <= n; row++) {
                int[] values = new int[row];
                for (int i = 0; i < row; i++) {
                    values[i] = sc.nextInt();
                }
                for (int i = row; i >= 1; i--) {
                    best[i] = values[i - 1] + Math.max(best[i], best[i - 1]);
                }
            }
            System.out.println(Arrays.stream(best).max().getAsInt());
        }
    }

    // ---------------------------------------------------------------------
    // H24. INTEST - Enormous Input Test
    // Question: Count how many of the n numbers are divisible by k.
    // Input : n k, then n numbers          Sample: 7 3 / 1 51 966369 7 9 999996 11
    // Output: -> 4
    // Time  : O(n)
    // ---------------------------------------------------------------------
    static void enormousInput(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int count = 0;
        while (n-- > 0) {
            if (sc.nextInt() % k == 0) {
                count++;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeChefPrep::numberMirror, CodeChefPrep::addTwoNumbers, CodeChefPrep::firstAndLastDigit,
                CodeChefPrep::sumOfDigits, CodeChefPrep::reverseNumber, CodeChefPrep::atm,
                CodeChefPrep::idAndShip, CodeChefPrep::validTriangle, CodeChefPrep::chefAndOperators,
                CodeChefPrep::luckyFour, CodeChefPrep::smallFactorial, CodeChefPrep::bigFactorial,
                CodeChefPrep::trailingZeros, CodeChefPrep::squareRoot, CodeChefPrep::primalityTest,
                CodeChefPrep::palindromeNumber, CodeChefPrep::carvans, CodeChefPrep::leadGame,
                CodeChefPrep::streetFood, CodeChefPrep::lapindromes, CodeChefPrep::turboSort,
                CodeChefPrep::goldCoins, CodeChefPrep::triangleSum, CodeChefPrep::enormousInput);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
