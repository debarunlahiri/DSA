package codeforces;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * CODEFORCES PRACTICE - part 4.
 *
 * Each method is named after its contest id (p6A = problem 6A). The questions
 * are written in our own words. In a sample, "/" means a new line.
 *
 * HOW TO USE
 *   javac codeforces/CodeforcesPrep4.java          (from the project folder)
 *   java codeforces.CodeforcesPrep4
 *   (type the problem number 1..40, then the input)
 */
public class CodeforcesPrep4 {

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ---------------------------------------------------------------------
    // 01. 69A Young Physicist
    // Question: Is a body in balance, meaning all force vectors add to zero?
    // Input   : n, then n lines x y z
    // Output  : YES or NO
    // Sample  : 3 / 4 1 7 / -2 4 -1 / 1 -5 -3
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p69A(Scanner sc) {
        int n = sc.nextInt();
        int x = 0;
        int y = 0;
        int z = 0;
        while (n-- > 0) {
            x += sc.nextInt();
            y += sc.nextInt();
            z += sc.nextInt();
        }
        System.out.println(x == 0 && y == 0 && z == 0 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 02. 6A Triangle
    // Question: From 4 stick lengths, can 3 make a triangle (TRIANGLE), else a
    //           flat one (SEGMENT), else neither (IMPOSSIBLE)?
    // Input   : four lengths
    // Output  : one of the three words
    // Sample  : 4 2 1 3
    // Result  : TRIANGLE
    // ---------------------------------------------------------------------
    static void p6A(Scanner sc) {
        int[] s = readInts(sc, 4);
        Arrays.sort(s);
        if (s[0] + s[1] > s[2] || s[1] + s[2] > s[3]) {
            System.out.println("TRIANGLE");
        } else if (s[0] + s[1] == s[2] || s[1] + s[2] == s[3]) {
            System.out.println("SEGMENT");
        } else {
            System.out.println("IMPOSSIBLE");
        }
    }

    // ---------------------------------------------------------------------
    // 03. 2A Winner
    // Question: Scores change round by round. The winner has the highest final
    //           total; on a tie, whoever reached that total first.
    // Input   : n, then n lines name score
    // Output  : the winner
    // Sample  : 3 / mike 3 / andrew 5 / mike 2
    // Result  : andrew
    // ---------------------------------------------------------------------
    static void p2A(Scanner sc) {
        int n = sc.nextInt();
        String[] names = new String[n];
        int[] scores = new int[n];
        Map<String, Integer> total = new HashMap<>();
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
            scores[i] = sc.nextInt();
            total.merge(names[i], scores[i], Integer::sum);
        }
        int max = total.values().stream().mapToInt(Integer::intValue).max().getAsInt();
        Map<String, Integer> running = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int now = running.merge(names[i], scores[i], Integer::sum);
            if (now >= max && total.get(names[i]) == max) {
                System.out.println(names[i]);
                return;
            }
        }
    }

    // ---------------------------------------------------------------------
    // 04. 11A Increasing Sequence
    // Question: In one move add d to one element. Fewest moves to make the
    //           sequence strictly increasing?
    // Input   : n d, then n numbers
    // Output  : number of moves
    // Sample  : 4 2 / 1 3 3 2
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p11A(Scanner sc) {
        int n = sc.nextInt();
        int d = sc.nextInt();
        int previous = sc.nextInt();
        long moves = 0;
        for (int i = 1; i < n; i++) {
            int value = sc.nextInt();
            if (value <= previous) {
                int times = (previous - value) / d + 1;
                moves += times;
                value += times * d;
            }
            previous = value;
        }
        System.out.println(moves);
    }

    // ---------------------------------------------------------------------
    // 05. 13A Numbers
    // Question: Find the average digit sum of A written in every base from 2 to
    //           A-1, as a reduced fraction.
    // Input   : A
    // Output  : X/Y
    // Sample  : 5
    // Result  : 7/3
    // ---------------------------------------------------------------------
    static void p13A(Scanner sc) {
        int a = sc.nextInt();
        int sum = 0;
        for (int base = 2; base < a; base++) {
            for (int x = a; x > 0; x /= base) {
                sum += x % base;
            }
        }
        int g = gcd(sum, a - 2);
        System.out.println(sum / g + "/" + (a - 2) / g);
    }

    // ---------------------------------------------------------------------
    // 06. 16A Flag
    // Question: A flag is valid if every row has one colour and neighbouring
    //           rows differ.
    // Input   : n m, then n rows of digits
    // Output  : YES or NO
    // Sample  : 3 3 / 000 / 111 / 222
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p16A(Scanner sc) {
        int n = sc.nextInt();
        sc.nextInt();
        String previous = "";
        String answer = "YES";
        while (n-- > 0) {
            String row = sc.next();
            if (row.chars().distinct().count() != 1
                    || (!previous.isEmpty() && previous.charAt(0) == row.charAt(0))) {
                answer = "NO";
            }
            previous = row;
        }
        System.out.println(answer);
    }

    // ---------------------------------------------------------------------
    // 07. 18C Stripe
    // Question: In how many places can a strip be cut so both sides have the
    //           same sum?
    // Input   : n, then n numbers
    // Output  : number of cuts
    // Sample  : 9 / 1 5 -6 7 9 -16 0 -2 2
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p18C(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        long total = Arrays.stream(a).asLongStream().sum();
        long prefix = 0;
        int ways = 0;
        for (int i = 0; i < a.length - 1; i++) {
            prefix += a[i];
            if (2 * prefix == total) {
                ways++;
            }
        }
        System.out.println(ways);
    }

    // ---------------------------------------------------------------------
    // 08. 22A Second Order Statistics
    // Question: Print the smallest value strictly greater than the minimum, or
    //           NO.
    // Input   : n, then n numbers
    // Output  : the value or NO
    // Sample  : 4 / 1 2 2 -4
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p22A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        Arrays.sort(a);
        for (int value : a) {
            if (value > a[0]) {
                System.out.println(value);
                return;
            }
        }
        System.out.println("NO");
    }

    // ---------------------------------------------------------------------
    // 09. 26A Almost Prime
    // Question: Count numbers from 1 to n with exactly two distinct prime
    //           divisors.
    // Input   : n
    // Output  : the count
    // Sample  : 21
    // Result  : 8
    // ---------------------------------------------------------------------
    static void p26A(Scanner sc) {
        int n = sc.nextInt();
        int[] primes = new int[n + 1];
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (primes[i] == 0) {
                for (int j = i; j <= n; j += i) {
                    primes[j]++;
                }
            }
            if (primes[i] == 2) {
                count++;
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 10. 34A Reconnaissance 2
    // Question: Soldiers stand in a circle. Find the two neighbours whose
    //           heights differ the least.
    // Input   : n, then n heights
    // Output  : their positions
    // Sample  : 5 / 10 12 13 15 10
    // Result  : 5 1
    // ---------------------------------------------------------------------
    static void p34A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        int n = a.length;
        int best = 0;
        for (int i = 1; i < n; i++) {
            if (Math.abs(a[i] - a[(i + 1) % n]) < Math.abs(a[best] - a[(best + 1) % n])) {
                best = i;
            }
        }
        System.out.println((best + 1) + " " + ((best + 1) % n + 1));
    }

    // ---------------------------------------------------------------------
    // 11. 37A Towers
    // Question: Bars of equal length form a tower. Find the tallest tower and
    //           the number of towers.
    // Input   : n, then n lengths
    // Output  : height and count
    // Sample  : 3 / 1 2 3
    // Result  : 1 3
    // ---------------------------------------------------------------------
    static void p37A(Scanner sc) {
        int n = sc.nextInt();
        int[] count = new int[1001];
        int tallest = 0;
        int towers = 0;
        while (n-- > 0) {
            int length = sc.nextInt();
            if (count[length] == 0) {
                towers++;
            }
            tallest = Math.max(tallest, ++count[length]);
        }
        System.out.println(tallest + " " + towers);
    }

    // ---------------------------------------------------------------------
    // 12. 38A Army
    // Question: d[i] years are needed to rise from rank i to i+1. How long from
    //           rank a to rank b?
    // Input   : n, then n-1 numbers, then a b
    // Output  : years
    // Sample  : 3 / 5 6 / 1 2
    // Result  : 5
    // ---------------------------------------------------------------------
    static void p38A(Scanner sc) {
        int[] d = readInts(sc, sc.nextInt() - 1);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int years = 0;
        for (int rank = a; rank < b; rank++) {
            years += d[rank - 1];
        }
        System.out.println(years);
    }

    // ---------------------------------------------------------------------
    // 13. 46A Ball Game
    // Question: n children stand in a circle. Child 1 throws 1 step ahead, the
    //           catcher 2 steps, then 3, and so on. List the catchers of n-1
    //           throws.
    // Input   : n
    // Output  : n-1 child numbers
    // Sample  : 10
    // Result  : 2 4 7 1 6 2 9 7 6
    // ---------------------------------------------------------------------
    static void p46A(Scanner sc) {
        int n = sc.nextInt();
        StringBuilder out = new StringBuilder();
        int at = 0;
        for (int step = 1; step < n; step++) {
            at = (at + step) % n;
            out.append(at + 1).append(' ');
        }
        System.out.println(out.toString().trim());
    }

    // ---------------------------------------------------------------------
    // 14. 47A Triangular Numbers
    // Question: Is n a triangular number, k(k+1)/2?
    // Input   : n
    // Output  : YES or NO
    // Sample  : 6
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p47A(Scanner sc) {
        int n = sc.nextInt();
        int sum = 0;
        for (int k = 1; sum < n; k++) {
            sum += k;
        }
        System.out.println(sum == n ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 15. 49A Sleuth
    // Question: Answer YES if the last letter of the question is a vowel
    //           (A, E, I, O, U, Y).
    // Input   : one line ending with ?
    // Output  : YES or NO
    // Sample  : Is it a melon?
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p49A(Scanner sc) {
        sc.nextLine();                                  // rest of the menu line
        String letters = sc.nextLine().replaceAll("[^a-zA-Z]", "").toLowerCase();
        char last = letters.charAt(letters.length() - 1);
        System.out.println("aeiouy".indexOf(last) >= 0 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 16. 53A Autocomplete
    // Question: Print the alphabetically first visited page that starts with s,
    //           or s itself if none does.
    // Input   : s, n, then n page names
    // Output  : one string
    // Sample  : next / 2 / nextpermutation / nextelement
    // Result  : nextelement
    // ---------------------------------------------------------------------
    static void p53A(Scanner sc) {
        String typed = sc.next();
        int n = sc.nextInt();
        String best = null;
        while (n-- > 0) {
            String page = sc.next();
            if (page.startsWith(typed) && (best == null || page.compareTo(best) < 0)) {
                best = page;
            }
        }
        System.out.println(best == null ? typed : best);
    }

    // ---------------------------------------------------------------------
    // 17. 63A Sinking Ship
    // Question: Evacuate rats first, then women and children, then men, and the
    //           captain last. Keep the given order inside a group.
    // Input   : n, then n lines name status
    // Output  : names in evacuation order
    // Sample  : 3 / Jack captain / Alice woman / Teddy rat
    // Result  : Teddy / Alice / Jack
    // ---------------------------------------------------------------------
    static void p63A(Scanner sc) {
        int n = sc.nextInt();
        List<List<String>> groups = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            groups.add(new ArrayList<>());
        }
        while (n-- > 0) {
            String name = sc.next();
            int group = switch (sc.next()) {
                case "rat" -> 0;
                case "woman", "child" -> 1;
                case "man" -> 2;
                default -> 3;
            };
            groups.get(group).add(name);
        }
        groups.forEach(group -> group.forEach(System.out::println));
    }

    // ---------------------------------------------------------------------
    // 18. 66A Petya and Java
    // Question: Name the smallest integer type that can hold n: byte, short,
    //           int, long or BigInteger.
    // Input   : a positive number, up to 100 digits
    // Output  : the type
    // Sample  : 130
    // Result  : short
    // ---------------------------------------------------------------------
    static void p66A(Scanner sc) {
        BigInteger n = new BigInteger(sc.next());
        int bits = n.bitLength();
        System.out.println(bits <= 7 ? "byte" : bits <= 15 ? "short"
                : bits <= 31 ? "int" : bits <= 63 ? "long" : "BigInteger");
    }

    // ---------------------------------------------------------------------
    // 19. 92A Chips
    // Question: Walrus i in a circle takes i chips. Keep going round until
    //           someone cannot. How many chips are left?
    // Input   : n m
    // Output  : remaining chips
    // Sample  : 4 11
    // Result  : 0
    // ---------------------------------------------------------------------
    static void p92A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        m %= n * (n + 1) / 2;
        for (int i = 1; i <= m; i++) {
            m -= i;
        }
        System.out.println(m);
    }

    // ---------------------------------------------------------------------
    // 20. 94A Restoring Password
    // Question: An 80-bit string is 8 blocks of 10 bits, each standing for a
    //           digit. Decode the password.
    // Input   : the 80-bit string, then the codes for digits 0 to 9
    // Output  : 8 digits
    // Sample  : the codes of 1 to 8 joined, then the codes of 0 to 9
    // Result  : 12345678
    // ---------------------------------------------------------------------
    static void p94A(Scanner sc) {
        String secret = sc.next();
        Map<String, Integer> digit = new HashMap<>();
        for (int d = 0; d < 10; d++) {
            digit.put(sc.next(), d);
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < 80; i += 10) {
            out.append(digit.get(secret.substring(i, i + 10)));
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 21. 119A Epic Game
    // Question: Players take gcd(own number, stones left) in turn, Simon first.
    //           Who cannot move and loses? Print the winner: 0 Simon, 1 Antisimon.
    // Input   : a b n
    // Output  : 0 or 1
    // Sample  : 3 5 9
    // Result  : 0
    // ---------------------------------------------------------------------
    static void p119A(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = sc.nextInt();
        int turn = 0;
        while (true) {
            int take = gcd(turn == 0 ? a : b, n);
            if (take > n) {
                break;
            }
            n -= take;
            turn ^= 1;
        }
        System.out.println(1 - turn);
    }

    // ---------------------------------------------------------------------
    // 22. 124A The Number of Positions
    // Question: In a line of n people, how many positions have at least a
    //           people in front and at most b behind?
    // Input   : n a b
    // Output  : the count
    // Sample  : 3 1 1
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p124A(Scanner sc) {
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(n - Math.max(a + 1, n - b) + 1);
    }

    // ---------------------------------------------------------------------
    // 23. 127A Wasted Time
    // Question: A signature is a polyline of n points. Writing 50 mm takes one
    //           second. Find the time for k signatures.
    // Input   : n k, then n points
    // Output  : seconds
    // Sample  : 2 1 / 0 0 / 10 0
    // Result  : 0.200000000
    // ---------------------------------------------------------------------
    static void p127A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();
        double length = 0;
        for (int i = 1; i < n; i++) {
            int nextX = sc.nextInt();
            int nextY = sc.nextInt();
            length += Math.hypot(nextX - x, nextY - y);
            x = nextX;
            y = nextY;
        }
        System.out.printf("%.9f%n", length * k / 50);
    }

    // ---------------------------------------------------------------------
    // 24. 139A Petr and Book
    // Question: Petr reads a set number of pages on each weekday. On which day
    //           does he finish n pages? (Monday is 1.)
    // Input   : n, then 7 page counts
    // Output  : day number
    // Sample  : 100 / 15 20 20 15 10 30 45
    // Result  : 6
    // ---------------------------------------------------------------------
    static void p139A(Scanner sc) {
        int n = sc.nextInt();
        int[] pages = readInts(sc, 7);
        int day = 0;
        while (n > pages[day]) {
            n -= pages[day];
            day = (day + 1) % 7;
        }
        System.out.println(day + 1);
    }

    // ---------------------------------------------------------------------
    // 25. 141A Amusing Joke
    // Question: Can the letters of the third string be exactly the letters of
    //           the first two names?
    // Input   : three strings
    // Output  : YES or NO
    // Sample  : SANTACLAUS / DEDMOROZ / SANTAMOROZDEDCLAUS
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p141A(Scanner sc) {
        char[] names = (sc.next() + sc.next()).toCharArray();
        char[] pile = sc.next().toCharArray();
        Arrays.sort(names);
        Arrays.sort(pile);
        System.out.println(Arrays.equals(names, pile) ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 26. 151A Soft Drinking
    // Question: n friends have k bottles of l ml, c limes cut into d slices and
    //           p grams of salt. A toast needs nl ml, 1 slice and np grams.
    //           How many toasts can each make?
    // Input   : n k l c d p nl np
    // Output  : toasts per friend
    // Sample  : 3 4 5 10 8 100 3 1
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p151A(Scanner sc) {
        int[] v = readInts(sc, 8);
        int drink = v[1] * v[2] / v[6];
        int lime = v[3] * v[4];
        int salt = v[5] / v[7];
        System.out.println(Math.min(drink, Math.min(lime, salt)) / v[0]);
    }

    // ---------------------------------------------------------------------
    // 27. 161A Dress'em in Vests!
    // Question: Soldier with size a accepts a vest from a-x to a+y. Sizes of
    //           both lists are sorted. Match as many as possible.
    // Input   : n m x y, n soldier sizes, m vest sizes
    // Output  : count, then pairs "soldier vest"
    // Sample  : 2 1 0 0 / 1 2 / 2
    // Result  : 1 / 2 1
    // ---------------------------------------------------------------------
    static void p161A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();
        int[] a = readInts(sc, n);
        int[] b = readInts(sc, m);
        StringBuilder pairs = new StringBuilder();
        int count = 0;
        int i = 0;
        int j = 0;
        while (i < n && j < m) {
            if (b[j] < a[i] - x) {
                j++;
            } else if (b[j] > a[i] + y) {
                i++;
            } else {
                pairs.append(i + 1).append(' ').append(j + 1).append('\n');
                count++;
                i++;
                j++;
            }
        }
        System.out.println(count);
        System.out.print(pairs);
    }

    // ---------------------------------------------------------------------
    // 28. 166A Rank List
    // Question: Teams rank by more problems, then less penalty. How many teams
    //           share the place of the team in position k?
    // Input   : n k, then n lines solved penalty
    // Output  : the count
    // Sample  : 5 4 / 3 1 / 3 1 / 5 3 / 3 1 / 3 1
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p166A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] teams = new int[n][];
        for (int i = 0; i < n; i++) {
            teams[i] = readInts(sc, 2);
        }
        Arrays.sort(teams, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        int count = 0;
        for (int[] team : teams) {
            if (Arrays.equals(team, teams[k - 1])) {
                count++;
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 29. 168A Wizards and Demonstration
    // Question: A protest of x wizards needs at least y percent of n people.
    //           How many puppets must be added?
    // Input   : n x y
    // Output  : number of puppets
    // Sample  : 10 1 14
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p168A(Scanner sc) {
        int n = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println(Math.max(0, (n * y + 99) / 100 - x));
    }

    // ---------------------------------------------------------------------
    // 30. 195A Let's Watch Football
    // Question: A video of c seconds needs a kb per second, the net gives b.
    //           How long to wait so playback never stops?
    // Input   : a b c
    // Output  : whole seconds
    // Sample  : 4 1 1
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p195A(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println((a * c - b * c + b - 1) / b);
    }

    // ---------------------------------------------------------------------
    // 31. 199A Hexadecimal's Theorem
    // Question: Write the Fibonacci number n as a sum of three Fibonacci
    //           numbers.
    // Input   : n (a Fibonacci number)
    // Output  : three numbers (any valid answer)
    // Sample  : 3
    // Result  : 0 0 3
    // ---------------------------------------------------------------------
    static void p199A(Scanner sc) {
        System.out.println("0 0 " + sc.nextInt());
    }

    // ---------------------------------------------------------------------
    // 32. 202A LLPS
    // Question: Find the lexicographically largest palindromic subsequence.
    // Input   : one lowercase string
    // Output  : the palindrome
    // Sample  : radar
    // Result  : rr
    // Idea    : Every copy of the largest letter.
    // ---------------------------------------------------------------------
    static void p202A(Scanner sc) {
        String s = sc.next();
        int max = s.chars().max().getAsInt();
        long count = s.chars().filter(c -> c == max).count();
        System.out.println(String.valueOf((char) max).repeat((int) count));
    }

    // ---------------------------------------------------------------------
    // 33. 205A Little Elephant and Rozdil
    // Question: Which town is reached fastest? If several tie, say so.
    // Input   : n, then n travel times
    // Output  : town number or Still Rozdil
    // Sample  : 2 / 7 4
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p205A(Scanner sc) {
        int[] a = readInts(sc, sc.nextInt());
        int best = 0;
        int ties = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[best]) {
                best = i;
                ties = 1;
            } else if (a[i] == a[best]) {
                ties++;
            }
        }
        System.out.println(ties == 1 ? String.valueOf(best + 1) : "Still Rozdil");
    }

    // ---------------------------------------------------------------------
    // 34. 214A System of Equations
    // Question: Count pairs a, b >= 0 with a*a + b = n and a + b*b = m.
    // Input   : n m
    // Output  : the count
    // Sample  : 9 3
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p214A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int count = 0;
        for (int a = 0; a * a <= n; a++) {
            int b = n - a * a;
            if (a + b * b == m) {
                count++;
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 35. 219A k-String
    // Question: Rearrange s into k copies of one string, or print -1.
    // Input   : k, then s
    // Output  : the k-string
    // Sample  : 2 / aazz
    // Result  : azaz
    // ---------------------------------------------------------------------
    static void p219A(Scanner sc) {
        int k = sc.nextInt();
        String s = sc.next();
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        StringBuilder block = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (count[i] % k != 0) {
                System.out.println(-1);
                return;
            }
            block.append(String.valueOf((char) ('a' + i)).repeat(count[i] / k));
        }
        System.out.println(block.toString().repeat(k));
    }

    // ---------------------------------------------------------------------
    // 36. 224A Parallelepiped
    // Question: Three faces of a box have areas ab, bc and ca. Find the total
    //           length of all 12 edges.
    // Input   : three areas
    // Output  : the length
    // Sample  : 4 6 6
    // Result  : 28
    // ---------------------------------------------------------------------
    static void p224A(Scanner sc) {
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        int a = (int) Math.round(Math.sqrt((double) x * z / y));
        int b = x / a;
        int c = z / a;
        System.out.println(4 * (a + b + c));
    }

    // ---------------------------------------------------------------------
    // 37. 227A Where Do I Turn?
    // Question: You drive from A to B. Is C to the LEFT, RIGHT or straight
    //           ahead (TOWARDS)?
    // Input   : points A, B and C
    // Output  : one word
    // Sample  : 0 0 / 0 1 / 1 1
    // Result  : RIGHT
    // Idea    : Sign of the cross product, using long.
    // ---------------------------------------------------------------------
    static void p227A(Scanner sc) {
        long ax = sc.nextLong();
        long ay = sc.nextLong();
        long bx = sc.nextLong();
        long by = sc.nextLong();
        long cx = sc.nextLong();
        long cy = sc.nextLong();
        long cross = (bx - ax) * (cy - by) - (by - ay) * (cx - bx);
        System.out.println(cross > 0 ? "LEFT" : cross < 0 ? "RIGHT" : "TOWARDS");
    }

    // ---------------------------------------------------------------------
    // 38. 237A Free Cash
    // Question: Customers arrive at given times. How many cash desks are needed
    //           so nobody waits?
    // Input   : n, then n lines hour minute (sorted)
    // Output  : number of desks
    // Sample  : 4 / 8 0 / 8 10 / 8 10 / 8 45
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p237A(Scanner sc) {
        int n = sc.nextInt();
        int previous = -1;
        int run = 0;
        int best = 0;
        while (n-- > 0) {
            int time = sc.nextInt() * 60 + sc.nextInt();
            run = time == previous ? run + 1 : 1;
            previous = time;
            best = Math.max(best, run);
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 39. 248A Cupboards
    // Question: Each cupboard has a left and right door, open (1) or closed (0).
    //           Fewest moves so all left doors match and all right doors match?
    // Input   : n, then n lines l r
    // Output  : number of moves
    // Sample  : 5 / 0 1 / 1 0 / 0 1 / 1 1 / 0 1
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p248A(Scanner sc) {
        int n = sc.nextInt();
        int left = 0;
        int right = 0;
        for (int i = 0; i < n; i++) {
            left += sc.nextInt();
            right += sc.nextInt();
        }
        System.out.println(Math.min(left, n - left) + Math.min(right, n - right));
    }

    // ---------------------------------------------------------------------
    // 40. 255A Greg's Workout
    // Question: Exercises cycle chest, biceps, back. Which muscle is trained
    //           the most?
    // Input   : n, then n repetition counts
    // Output  : chest, biceps or back
    // Sample  : 3 / 5 1 10
    // Result  : back
    // ---------------------------------------------------------------------
    static void p255A(Scanner sc) {
        int n = sc.nextInt();
        int[] total = new int[3];
        for (int i = 0; i < n; i++) {
            total[i % 3] += sc.nextInt();
        }
        String[] names = {"chest", "biceps", "back"};
        int best = 0;
        for (int i = 1; i < 3; i++) {
            if (total[i] > total[best]) {
                best = i;
            }
        }
        System.out.println(names[best]);
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeforcesPrep4::p69A, CodeforcesPrep4::p6A, CodeforcesPrep4::p2A, CodeforcesPrep4::p11A,
                CodeforcesPrep4::p13A, CodeforcesPrep4::p16A, CodeforcesPrep4::p18C, CodeforcesPrep4::p22A,
                CodeforcesPrep4::p26A, CodeforcesPrep4::p34A, CodeforcesPrep4::p37A, CodeforcesPrep4::p38A,
                CodeforcesPrep4::p46A, CodeforcesPrep4::p47A, CodeforcesPrep4::p49A, CodeforcesPrep4::p53A,
                CodeforcesPrep4::p63A, CodeforcesPrep4::p66A, CodeforcesPrep4::p92A, CodeforcesPrep4::p94A,
                CodeforcesPrep4::p119A, CodeforcesPrep4::p124A, CodeforcesPrep4::p127A, CodeforcesPrep4::p139A,
                CodeforcesPrep4::p141A, CodeforcesPrep4::p151A, CodeforcesPrep4::p161A, CodeforcesPrep4::p166A,
                CodeforcesPrep4::p168A, CodeforcesPrep4::p195A, CodeforcesPrep4::p199A, CodeforcesPrep4::p202A,
                CodeforcesPrep4::p205A, CodeforcesPrep4::p214A, CodeforcesPrep4::p219A, CodeforcesPrep4::p224A,
                CodeforcesPrep4::p227A, CodeforcesPrep4::p237A, CodeforcesPrep4::p248A, CodeforcesPrep4::p255A);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
