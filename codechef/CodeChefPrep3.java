package codechef;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODECHEF PRACTICE - part 3.
 *
 * Each method is named after its CodeChef problem code. The questions are written
 * in our own words. In a sample, "/" means a new line.
 *
 * HOW TO USE
 *   javac codechef/CodeChefPrep3.java          (from the project folder)
 *   java codechef.CodeChefPrep3
 *   (type the problem number 1..17, then the input)
 */
public class CodeChefPrep3 {

    static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ---------------------------------------------------------------------
    // 01. TEST - Life, the Universe, and Everything
    // Question: Echo the input numbers, but stop before printing 42.
    // Input   : numbers, one per line
    // Output  : every number before the first 42
    // Sample  : 1 / 2 / 88 / 42 / 99
    // Result  : 1 / 2 / 88
    // ---------------------------------------------------------------------
    static void test(Scanner sc) {
        int n = sc.nextInt();
        while (n != 42) {
            System.out.println(n);
            n = sc.nextInt();
        }
    }

    // ---------------------------------------------------------------------
    // 02. CIELRCPT - Ciel and Receipt
    // Question: Menus cost 1, 2, 4, ... 2048. What is the fewest menus whose
    //           prices add up to exactly p?
    // Input   : t, then t values p
    // Output  : one count per test
    // Sample  : 4 / 10 / 256 / 255 / 4096
    // Result  : 2 / 1 / 8 / 2
    // ---------------------------------------------------------------------
    static void cielrcpt(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int price = sc.nextInt();
            System.out.println(price / 2048 + Integer.bitCount(price % 2048));
        }
    }

    // ---------------------------------------------------------------------
    // 03. CHEFDIL - Chef and Dolls (bits)
    // Question: In a 0/1 string you may remove a '1' and flip its neighbours.
    //           Can you remove every character?
    // Input   : t, then t strings
    // Output  : WIN or LOSE
    // Sample  : 3 / 1 / 010 / 1111
    // Result  : WIN / WIN / LOSE
    // Idea    : Possible exactly when the number of ones is odd.
    // ---------------------------------------------------------------------
    static void chefdil(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long ones = sc.next().chars().filter(c -> c == '1').count();
            System.out.println(ones % 2 == 1 ? "WIN" : "LOSE");
        }
    }

    // ---------------------------------------------------------------------
    // 04. SALARY - Salaries
    // Question: In one move every worker except one gets 1 more. How many moves
    //           make all salaries equal?
    // Input   : t, then per test: n, salaries
    // Output  : number of moves
    // Sample  : 1 / 3 / 1 2 3
    // Result  : 3
    // Idea    : Same as lowering one worker by 1, so sum - n * min.
    // ---------------------------------------------------------------------
    static void salary(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long sum = 0;
            long min = Long.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                long value = sc.nextLong();
                sum += value;
                min = Math.min(min, value);
            }
            System.out.println(sum - min * n);
        }
    }

    // ---------------------------------------------------------------------
    // 05. AMR15A - Mahasena
    // Question: A soldier is lucky with an even number of weapons. The army is
    //           ready if lucky soldiers outnumber the others.
    // Input   : n, then n weapon counts
    // Output  : READY FOR BATTLE or NOT READY
    // Sample  : 4 / 11 12 13 14
    // Result  : NOT READY
    // ---------------------------------------------------------------------
    static void amr15a(Scanner sc) {
        int n = sc.nextInt();
        int balance = 0;
        while (n-- > 0) {
            balance += sc.nextInt() % 2 == 0 ? 1 : -1;
        }
        System.out.println(balance > 0 ? "READY FOR BATTLE" : "NOT READY");
    }

    // ---------------------------------------------------------------------
    // 06. HOLES - Holes in the Text
    // Question: Count the holes in capital letters. B has two; A, D, O, P, Q and
    //           R have one; the rest have none.
    // Input   : t, then t words
    // Output  : holes per word
    // Sample  : 2 / CODECHEF / DRINKEATCODE
    // Result  : 2 / 5
    // ---------------------------------------------------------------------
    static void holes(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int count = 0;
            for (char c : sc.next().toCharArray()) {
                if (c == 'B') {
                    count += 2;
                } else if ("ADOPQR".indexOf(c) >= 0) {
                    count++;
                }
            }
            System.out.println(count);
        }
    }

    // ---------------------------------------------------------------------
    // 07. LCH15JAB - Balanced Word
    // Question: Is there a letter whose count equals the total count of all the
    //           other letters?
    // Input   : t, then t strings of capital letters
    // Output  : YES or NO
    // Sample  : 2 / ACAB / AABC
    // Result  : YES / YES
    // ---------------------------------------------------------------------
    static void lch15jab(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            boolean found = s.chars().distinct()
                    .anyMatch(letter -> 2 * s.chars().filter(c -> c == letter).count() == s.length());
            System.out.println(found ? "YES" : "NO");
        }
    }

    // ---------------------------------------------------------------------
    // 08. CHEFSTR1 - Chef and String Skips
    // Question: A guitarist plays numbered strings in order. Moving from string a
    //           to b skips the strings strictly between them. Count all skips.
    // Input   : t, then per test: n, n string numbers
    // Output  : total skipped
    // Sample  : 1 / 6 / 1 6 11 6 10 11
    // Result  : 15
    // ---------------------------------------------------------------------
    static void chefstr1(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long previous = sc.nextLong();
            long skipped = 0;
            for (int i = 1; i < n; i++) {
                long next = sc.nextLong();
                skipped += Math.abs(next - previous) - 1;
                previous = next;
            }
            System.out.println(skipped);
        }
    }

    // ---------------------------------------------------------------------
    // 09. MISSP - Chef and Dolls
    // Question: Every doll type was bought in pairs, but one doll got lost. Which
    //           type appears an odd number of times?
    // Input   : t, then per test: n, n type numbers
    // Output  : the unpaired type
    // Sample  : 1 / 3 / 1 2 1
    // Result  : 2
    // Idea    : XOR cancels equal pairs.
    // ---------------------------------------------------------------------
    static void missp(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int odd = 0;
            while (n-- > 0) {
                odd ^= sc.nextInt();
            }
            System.out.println(odd);
        }
    }

    // ---------------------------------------------------------------------
    // 10. RESQ - Room Arrangement
    // Question: n students sit in a full rectangle. Find the smallest possible
    //           difference between its two sides.
    // Input   : t, then t values n
    // Output  : the difference
    // Sample  : 3 / 4 / 8 / 20
    // Result  : 0 / 2 / 1
    // ---------------------------------------------------------------------
    static void resq(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long side = (long) Math.sqrt(n);
            while (n % side != 0) {
                side--;
            }
            System.out.println(n / side - side);
        }
    }

    // ---------------------------------------------------------------------
    // 11. TRISQ - Squares in a Triangle
    // Question: How many 2x2 squares, sides parallel to the legs, fit in a right
    //           isosceles triangle with base b?
    // Input   : t, then t values b
    // Output  : number of squares
    // Sample  : 3 / 1 / 4 / 8
    // Result  : 0 / 1 / 6
    // ---------------------------------------------------------------------
    static void trisq(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long k = Math.max(0, (sc.nextLong() - 2) / 2);
            System.out.println(k * (k + 1) / 2);
        }
    }

    // ---------------------------------------------------------------------
    // 12. SNCKYEAR - Snackdown Years
    // Question: Snackdown was held in 2010, 2015, 2016, 2017 and 2019. Was it
    //           held in year n?
    // Input   : t, then t years
    // Output  : HOSTED or NOT HOSTED
    // Sample  : 2 / 2019 / 2018
    // Result  : HOSTED / NOT HOSTED
    // ---------------------------------------------------------------------
    static void snckyear(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int year = sc.nextInt();
            boolean hosted = year == 2010 || (year >= 2015 && year <= 2017) || year == 2019;
            System.out.println(hosted ? "HOSTED" : "NOT HOSTED");
        }
    }

    // ---------------------------------------------------------------------
    // 13. KOL15A - Lift the Stone
    // Question: Add up every digit that appears in a string of letters and digits.
    // Input   : t, then t strings
    // Output  : the digit sum
    // Sample  : 1 / ab1231da
    // Result  : 7
    // ---------------------------------------------------------------------
    static void kol15a(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(sc.next().chars()
                    .filter(Character::isDigit).map(c -> c - '0').sum());
        }
    }

    // ---------------------------------------------------------------------
    // 14. PCJ18A - Chef and Pepperoni
    // Question: Is any element of the array at least x?
    // Input   : t, then per test: n x, n values
    // Output  : YES or NO
    // Sample  : 1 / 5 100 / 11 22 33 44 55
    // Result  : NO
    // ---------------------------------------------------------------------
    static void pcj18a(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            boolean found = false;
            for (int i = 0; i < n; i++) {
                found |= sc.nextInt() >= x;
            }
            System.out.println(found ? "YES" : "NO");
        }
    }

    // ---------------------------------------------------------------------
    // 15. MSNSADM1 - Football
    // Question: A player earns 20 points per goal and loses 10 per foul, but
    //           never goes below 0. What is the best score in the team?
    // Input   : t, then per test: n, n goal counts, n foul counts
    // Output  : the highest score
    // Sample  : 1 / 3 / 40 30 50 / 2 4 20
    // Result  : 800
    // ---------------------------------------------------------------------
    static void msnsadm1(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] goals = new int[n];
            for (int i = 0; i < n; i++) {
                goals[i] = sc.nextInt();
            }
            int best = 0;
            for (int i = 0; i < n; i++) {
                best = Math.max(best, 20 * goals[i] - 10 * sc.nextInt());
            }
            System.out.println(best);
        }
    }

    // ---------------------------------------------------------------------
    // 16. MARCHA1 - Marcha and Money
    // Question: Can exactly m be paid using some of the n notes, each used at
    //           most once?
    // Input   : t, then per test: n m, n note values
    // Output  : Yes or No
    // Sample  : 2 / 3 3 / 1 1 1 / 2 5 / 2 4
    // Result  : Yes / No
    // Idea    : Try every subset (n is at most 20).
    // Time    : O(n * 2^n)
    // ---------------------------------------------------------------------
    static void marcha1(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            long[] notes = new long[n];
            for (int i = 0; i < n; i++) {
                notes[i] = sc.nextLong();
            }
            boolean found = false;
            for (int mask = 0; mask < (1 << n) && !found; mask++) {
                long sum = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        sum += notes[i];
                    }
                }
                found = sum == m;
            }
            System.out.println(found ? "Yes" : "No");
        }
    }

    // ---------------------------------------------------------------------
    // 17. POTATOES - Farmer and Potatoes
    // Question: A farmer has x and y potatoes in two fields. What is the fewest
    //           extra potatoes (at least 1) that make the total prime?
    // Input   : t, then t lines x y
    // Output  : potatoes to add
    // Sample  : 2 / 1 3 / 3 2
    // Result  : 1 / 2
    // ---------------------------------------------------------------------
    static void potatoes(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int total = sc.nextInt() + sc.nextInt();
            int next = total + 1;
            while (!isPrime(next)) {
                next++;
            }
            System.out.println(next - total);
        }
    }

    static boolean isPrime(int n) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return n >= 2;
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeChefPrep3::test, CodeChefPrep3::cielrcpt, CodeChefPrep3::chefdil, CodeChefPrep3::salary,
                CodeChefPrep3::amr15a, CodeChefPrep3::holes, CodeChefPrep3::lch15jab, CodeChefPrep3::chefstr1,
                CodeChefPrep3::missp, CodeChefPrep3::resq, CodeChefPrep3::trisq, CodeChefPrep3::snckyear,
                CodeChefPrep3::kol15a, CodeChefPrep3::pcj18a, CodeChefPrep3::msnsadm1, CodeChefPrep3::marcha1,
                CodeChefPrep3::potatoes);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
