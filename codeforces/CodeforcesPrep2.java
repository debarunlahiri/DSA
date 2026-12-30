package codeforces;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Consumer;

/**
 * CODEFORCES PRACTICE - part 2 (continues CodeforcesPrep.java).
 *
 * Each method is named after its contest id (p41A = problem 41A). The comment
 * gives the question, input, output and a sample ("/" means a new line).
 *
 * HOW TO USE
 *   javac codeforces/CodeforcesPrep2.java          (from the project folder)
 *   java codeforces.CodeforcesPrep2
 *   (type the problem number 1..57, then the input)
 */
public class CodeforcesPrep2 {

    static int[] readInts(Scanner sc, int n) {
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    // =====================================================================
    // STRINGS
    // =====================================================================

    // ---------------------------------------------------------------------
    // 01. 41A Translation
    // Question: You are given two words. Is the second word exactly the first word written
    //           backwards?
    // Input   : two words s and t, one per line
    // Output  : YES or NO
    // Sample  : code / edoc
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p41A(Scanner sc) {
        String reversed = new StringBuilder(sc.next()).reverse().toString();
        System.out.println(reversed.equals(sc.next()) ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 02. 236A Boy or Girl
    // Question: Count the different letters in a user name. If the count is even print
    //           "CHAT WITH HER!", otherwise "IGNORE HIM!".
    // Input   : one word of lowercase letters
    // Output  : one of the two messages
    // Sample  : wjmzbmr
    // Result  : CHAT WITH HER!
    // ---------------------------------------------------------------------
    static void p236A(Scanner sc) {
        long distinct = sc.next().chars().distinct().count();
        System.out.println(distinct % 2 == 0 ? "CHAT WITH HER!" : "IGNORE HIM!");
    }

    // ---------------------------------------------------------------------
    // 03. 59A Word
    // Question: A word mixes upper and lower case. If it has more upper case letters than
    //           lower case letters, print it all in upper case, otherwise all in lower
    //           case.
    // Input   : one word
    // Output  : the converted word
    // Sample  : HoUse
    // Result  : house
    // ---------------------------------------------------------------------
    static void p59A(Scanner sc) {
        String word = sc.next();
        long upper = word.chars().filter(Character::isUpperCase).count();
        System.out.println(upper * 2 > word.length() ? word.toUpperCase() : word.toLowerCase());
    }

    // ---------------------------------------------------------------------
    // 04. 61A Ultra-Fast Mathematician
    // Question: Given two binary strings of equal length, make a new string with 1 where
    //           the digits differ and 0 where they match.
    // Input   : two binary strings, one per line
    // Output  : the result string
    // Sample  : 1010100 / 0100101
    // Result  : 1110001
    // ---------------------------------------------------------------------
    static void p61A(Scanner sc) {
        String a = sc.next();
        String b = sc.next();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            out.append(a.charAt(i) == b.charAt(i) ? '0' : '1');
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 05. 133A HQ9+
    // Question: In the HQ9+ language only the commands H, Q and 9 print anything. Does the
    //           given program produce output?
    // Input   : one line with the program (no spaces)
    // Output  : YES or NO
    // Sample  : Hi!
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p133A(Scanner sc) {
        System.out.println(sc.next().matches(".*[HQ9].*") ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 06. 131A cAPS lOCK
    // Question: A word was typed with caps lock on if every letter after the first is upper
    //           case. In that case swap the case of every letter, otherwise leave it.
    // Input   : one word
    // Output  : the corrected word
    // Sample  : cAPS
    // Result  : Caps
    // ---------------------------------------------------------------------
    static void p131A(Scanner sc) {
        String word = sc.next();
        if (!word.substring(1).equals(word.substring(1).toUpperCase())) {
            System.out.println(word);
            return;
        }
        StringBuilder out = new StringBuilder();
        for (char c : word.toCharArray()) {
            out.append(Character.isUpperCase(c) ? Character.toLowerCase(c) : Character.toUpperCase(c));
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 07. 705A Hulk
    // Question: Describe Hulk's feelings with n layers: they alternate "I hate" and "I
    //           love", joined by "that" and ending with "it".
    // Input   : one integer n
    // Output  : one sentence
    // Sample  : 2
    // Result  : I hate that I love it
    // ---------------------------------------------------------------------
    static void p705A(Scanner sc) {
        int n = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            out.append(i % 2 == 1 ? "I hate " : "I love ");
            out.append(i == n ? "it" : "that ");
        }
        System.out.println(out);
    }

    // ---------------------------------------------------------------------
    // 08. 520A Pangram
    // Question: Is the string a pangram, meaning it contains all 26 letters in either case?
    // Input   : n, then a string of length n
    // Output  : YES or NO
    // Sample  : 12 / toosmallword
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p520A(Scanner sc) {
        sc.nextInt();
        long letters = sc.next().toLowerCase().chars().distinct().count();
        System.out.println(letters == 26 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 09. 4C Registration System
    // Question: Users register names one by one. A new name gets OK. A taken name gets the
    //           name followed by the smallest free number starting at 1.
    // Input   : n, then n names
    // Output  : one response per name
    // Sample  : 4 / abacaba / acaba / abacaba / acab
    // Result  : OK / OK / abacaba1 / OK
    // ---------------------------------------------------------------------
    static void p4C(Scanner sc) {
        int n = sc.nextInt();
        Map<String, Integer> used = new HashMap<>();
        StringBuilder out = new StringBuilder();
        while (n-- > 0) {
            String name = sc.next();
            int count = used.getOrDefault(name, 0);
            out.append(count == 0 ? "OK" : name + count).append('\n');
            used.put(name, count + 1);
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 10. 1367A Short Substrings
    // Question: String b was made by writing every substring of length 2 of string a, one
    //           after another. Rebuild a.
    // Input   : t, then t strings b
    // Output  : one string a per test
    // Sample  : 1 / abbaac
    // Result  : abac
    // ---------------------------------------------------------------------
    static void p1367A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            String b = sc.next();
            StringBuilder a = new StringBuilder().append(b.charAt(0));
            for (int i = 1; i < b.length(); i += 2) {
                a.append(b.charAt(i));
            }
            System.out.println(a);
        }
    }

    // =====================================================================
    // SIMPLE MATHS AND SIMULATION
    // =====================================================================

    // ---------------------------------------------------------------------
    // 11. 110A Nearly Lucky Number
    // Question: A number is nearly lucky if the count of its digits 4 and 7 is itself 4 or
    //           7. Check the given number.
    // Input   : one integer n (up to 10^18)
    // Output  : YES or NO
    // Sample  : 40047
    // Result  : NO
    // ---------------------------------------------------------------------
    static void p110A(Scanner sc) {
        long lucky = sc.next().chars().filter(c -> c == '4' || c == '7').count();
        System.out.println(lucky == 4 || lucky == 7 ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 12. 546A Soldier and Bananas
    // Question: The i-th banana costs i times k dollars. A soldier has n dollars and wants
    //           w bananas. How much must he borrow?
    // Input   : k n w
    // Output  : amount to borrow (0 if none)
    // Sample  : 3 17 4
    // Result  : 13
    // ---------------------------------------------------------------------
    static void p546A(Scanner sc) {
        long k = sc.nextLong();
        long n = sc.nextLong();
        long w = sc.nextLong();
        System.out.println(Math.max(0, k * w * (w + 1) / 2 - n));
    }

    // ---------------------------------------------------------------------
    // 13. 977A Wrong Subtraction
    // Question: Subtract 1 from n, k times, the wrong way: if the last digit is 0 remove
    //           it, otherwise decrease the number by one.
    // Input   : n k
    // Output  : the final number
    // Sample  : 512 4
    // Result  : 50
    // ---------------------------------------------------------------------
    static void p977A(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        while (k-- > 0) {
            n = n % 10 == 0 ? n / 10 : n - 1;
        }
        System.out.println(n);
    }

    // ---------------------------------------------------------------------
    // 14. 271A Beautiful Year
    // Question: Find the smallest year after y whose four digits are all different.
    // Input   : one year y
    // Output  : the next such year
    // Sample  : 1987
    // Result  : 2013
    // ---------------------------------------------------------------------
    static void p271A(Scanner sc) {
        int year = sc.nextInt();
        do {
            year++;
        } while (String.valueOf(year).chars().distinct().count() != 4);
        System.out.println(year);
    }

    // ---------------------------------------------------------------------
    // 15. 318A Even Odds
    // Question: Write the numbers 1..n with all odd numbers first, then all even numbers.
    //           What is at position k?
    // Input   : n k
    // Output  : the number at position k
    // Sample  : 10 3
    // Result  : 5
    // ---------------------------------------------------------------------
    static void p318A(Scanner sc) {
        long n = sc.nextLong();
        long k = sc.nextLong();
        long odds = (n + 1) / 2;
        System.out.println(k <= odds ? 2 * k - 1 : 2 * (k - odds));
    }

    // ---------------------------------------------------------------------
    // 16. 486A Calculating Function
    // Question: f(n) = -1 + 2 - 3 + 4 - ... with n terms. Compute f(n).
    // Input   : one integer n (up to 10^15)
    // Output  : f(n)
    // Sample  : 5
    // Result  : -3
    // ---------------------------------------------------------------------
    static void p486A(Scanner sc) {
        long n = sc.nextLong();
        System.out.println(n % 2 == 0 ? n / 2 : -(n + 1) / 2);
    }

    // ---------------------------------------------------------------------
    // 17. 476A Dreamoon and Stairs
    // Question: You climb n stairs taking 1 or 2 steps per move. Find the fewest moves that
    //           is a multiple of m, or -1.
    // Input   : n m
    // Output  : number of moves
    // Sample  : 10 2
    // Result  : 6
    // ---------------------------------------------------------------------
    static void p476A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int moves = ((n + 1) / 2 + m - 1) / m * m;
        System.out.println(moves <= n ? moves : -1);
    }

    // ---------------------------------------------------------------------
    // 18. 148A Insomnia Cure
    // Question: Every k-th, l-th, m-th and n-th dragon out of d gets hurt. How many dragons
    //           get hurt?
    // Input   : k, l, m, n, d (one per line)
    // Output  : the count
    // Sample  : 1 / 2 / 3 / 4 / 12
    // Result  : 12
    // ---------------------------------------------------------------------
    static void p148A(Scanner sc) {
        int[] k = readInts(sc, 4);
        int d = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= d; i++) {
            if (i % k[0] == 0 || i % k[1] == 0 || i % k[2] == 0 || i % k[3] == 0) {
                count++;
            }
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 19. 228A Horseshoes
    // Question: You own 4 horseshoes with given colours and want 4 different colours. How
    //           many must you buy?
    // Input   : four colour numbers
    // Output  : the count
    // Sample  : 1 7 3 3
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p228A(Scanner sc) {
        Set<Integer> colours = new HashSet<>();
        for (int i = 0; i < 4; i++) {
            colours.add(sc.nextInt());
        }
        System.out.println(4 - colours.size());
    }

    // ---------------------------------------------------------------------
    // 20. 200B Drinks
    // Question: A cocktail mixes equal parts of n drinks with given juice percentages. What
    //           is the juice percentage of the cocktail?
    // Input   : n, then n percentages
    // Output  : the average
    // Sample  : 3 / 50 50 100
    // Result  : 66.666666666667
    // ---------------------------------------------------------------------
    static void p200B(Scanner sc) {
        int n = sc.nextInt();
        double total = 0;
        for (int i = 0; i < n; i++) {
            total += sc.nextInt();
        }
        System.out.printf("%.12f%n", total / n);
    }

    // ---------------------------------------------------------------------
    // 21. 732A Buy a Shovel
    // Question: A shovel costs k burles. You have unlimited 10-burle coins and one coin of
    //           value r. What is the fewest shovels you can buy without needing change?
    // Input   : k r
    // Output  : number of shovels
    // Sample  : 117 3
    // Result  : 9
    // ---------------------------------------------------------------------
    static void p732A(Scanner sc) {
        int price = sc.nextInt();
        int r = sc.nextInt();
        int count = 1;
        while (price * count % 10 != 0 && price * count % 10 != r) {
            count++;
        }
        System.out.println(count);
    }

    // ---------------------------------------------------------------------
    // 22. 996A Hit the Lottery
    // Question: Pay out n dollars using bills of 1, 5, 10, 20 and 100. What is the fewest
    //           number of bills?
    // Input   : one integer n
    // Output  : number of bills
    // Sample  : 125
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p996A(Scanner sc) {
        int money = sc.nextInt();
        int bills = 0;
        for (int note : new int[]{100, 20, 10, 5, 1}) {
            bills += money / note;
            money %= note;
        }
        System.out.println(bills);
    }

    // ---------------------------------------------------------------------
    // 23. 472A Design Tutorial
    // Question: Write n (at least 12) as the sum of two composite numbers.
    // Input   : one integer n
    // Output  : two composite numbers (any valid pair)
    // Sample  : 12
    // Result  : 4 8
    // ---------------------------------------------------------------------
    static void p472A(Scanner sc) {
        int n = sc.nextInt();
        int first = n % 2 == 0 ? 4 : 9;
        System.out.println(first + " " + (n - first));
    }

    // ---------------------------------------------------------------------
    // 24. 1335A Candies and Two Sisters
    // Question: Split n candies between two sisters so both get a whole number, more than
    //           zero, and the first gets strictly more. How many ways?
    // Input   : t, then t values n
    // Output  : one count per test
    // Sample  : 2 / 7 / 1
    // Result  : 3 / 0
    // ---------------------------------------------------------------------
    static void p1335A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println((sc.nextLong() - 1) / 2);
        }
    }

    // ---------------------------------------------------------------------
    // 25. 1374A Required Remainder
    // Question: Given x, y and n, find the largest k from 0 to n with k mod x equal to y.
    // Input   : t, then t lines x y n
    // Output  : one k per test
    // Sample  : 1 / 7 5 12345
    // Result  : 12339
    // ---------------------------------------------------------------------
    static void p1374A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long n = sc.nextLong();
            System.out.println((n - y) / x * x + y);
        }
    }

    // ---------------------------------------------------------------------
    // 26. 1343B Balanced Array
    // Question: Build n distinct positive numbers where the first half are even, the second
    //           half odd and both halves have the same sum, or say it is impossible.
    // Input   : t, then t even values n
    // Output  : NO, or YES and the array
    // Sample  : 2 / 2 / 4
    // Result  : NO / YES / 2 4 1 5
    // ---------------------------------------------------------------------
    static void p1343B(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            if (n % 4 != 0) {
                System.out.println("NO");
                continue;
            }
            StringBuilder out = new StringBuilder();
            for (int i = 1; i <= n / 2; i++) {
                out.append(2 * i).append(' ');
            }
            for (int i = 1; i < n / 2; i++) {
                out.append(2 * i - 1).append(' ');
            }
            out.append(n - 1 + n / 2);                  // last odd fixes the sum
            System.out.println("YES");
            System.out.println(out);
        }
    }

    // =====================================================================
    // ARRAYS, GREEDY AND SORTING
    // =====================================================================

    // ---------------------------------------------------------------------
    // 27. 266B Queue at the School
    // Question: In a queue of boys (B) and girls (G), every second each boy standing just
    //           before a girl swaps with her. Show the queue after t seconds.
    // Input   : n t, then the queue string
    // Output  : the final queue
    // Sample  : 5 1 / BGGBG
    // Result  : GBGGB
    // ---------------------------------------------------------------------
    static void p266B(Scanner sc) {
        sc.nextInt();
        int t = sc.nextInt();
        String queue = sc.next();
        while (t-- > 0) {
            queue = queue.replace("BG", "GB");
        }
        System.out.println(queue);
    }

    // ---------------------------------------------------------------------
    // 28. 734A Anton and Danik
    // Question: Anton (A) and Danik (D) played n games. Who won more?
    // Input   : n, then a string of A and D
    // Output  : Anton, Danik or Friendship
    // Sample  : 6 / ADAAAA
    // Result  : Anton
    // ---------------------------------------------------------------------
    static void p734A(Scanner sc) {
        int n = sc.nextInt();
        long anton = sc.next().chars().filter(c -> c == 'A').count();
        long danik = n - anton;
        System.out.println(anton > danik ? "Anton" : danik > anton ? "Danik" : "Friendship");
    }

    // ---------------------------------------------------------------------
    // 29. 677A Vanya and Fence
    // Question: Friends walk past a fence of height h. A friend taller than h must bend and
    //           takes width 2, others take 1. What road width is needed for all in one row?
    // Input   : n h, then n heights
    // Output  : the total width
    // Sample  : 3 7 / 4 5 14
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p677A(Scanner sc) {
        int n = sc.nextInt();
        int h = sc.nextInt();
        int width = 0;
        for (int i = 0; i < n; i++) {
            width += sc.nextInt() > h ? 2 : 1;
        }
        System.out.println(width);
    }

    // ---------------------------------------------------------------------
    // 30. 467A George and Accommodation
    // Question: For each room you know how many people live there and its capacity. In how
    //           many rooms can two friends move in together?
    // Input   : n, then n lines p q
    // Output  : number of rooms
    // Sample  : 3 / 1 10 / 0 10 / 10 10
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p467A(Scanner sc) {
        int n = sc.nextInt();
        int rooms = 0;
        while (n-- > 0) {
            int people = sc.nextInt();
            int capacity = sc.nextInt();
            if (capacity - people >= 2) {
                rooms++;
            }
        }
        System.out.println(rooms);
    }

    // ---------------------------------------------------------------------
    // 31. 344A Magnets
    // Question: Magnets are placed in a line, each written as 10 or 01. Equal neighbours in
    //           orientation join into one group. How many groups are there?
    // Input   : n, then n strings
    // Output  : number of groups
    // Sample  : 3 / 10 / 10 / 01
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p344A(Scanner sc) {
        int n = sc.nextInt();
        String previous = "";
        int groups = 0;
        while (n-- > 0) {
            String magnet = sc.next();
            if (!magnet.equals(previous)) {
                groups++;
            }
            previous = magnet;
        }
        System.out.println(groups);
    }

    // ---------------------------------------------------------------------
    // 32. 25A IQ Test
    // Question: Among n numbers exactly one differs from the others in parity. Find its
    //           position (starting at 1).
    // Input   : n, then n numbers
    // Output  : the position
    // Sample  : 5 / 2 4 7 8 10
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p25A(Scanner sc) {
        int n = sc.nextInt();
        int[] numbers = readInts(sc, n);
        int evens = 0;
        for (int i = 0; i < 3; i++) {
            if (numbers[i] % 2 == 0) {
                evens++;
            }
        }
        int common = evens >= 2 ? 0 : 1;
        for (int i = 0; i < n; i++) {
            if (numbers[i] % 2 != common) {
                System.out.println(i + 1);
                return;
            }
        }
    }

    // ---------------------------------------------------------------------
    // 33. 1030A In Search of an Easy Problem
    // Question: n people rate a problem 0 (easy) or 1 (hard). The problem is hard if anyone
    //           says 1.
    // Input   : n, then n values
    // Output  : EASY or HARD
    // Sample  : 3 / 0 0 1
    // Result  : HARD
    // ---------------------------------------------------------------------
    static void p1030A(Scanner sc) {
        int n = sc.nextInt();
        int hard = 0;
        while (n-- > 0) {
            hard |= sc.nextInt();
        }
        System.out.println(hard == 1 ? "HARD" : "EASY");
    }

    // ---------------------------------------------------------------------
    // 34. 144A Arrival of the General
    // Question: Soldiers stand in a line and only neighbours may swap. Fewest swaps so that
    //           a tallest is first and a shortest is last?
    // Input   : n, then n heights
    // Output  : number of swaps
    // Sample  : 4 / 33 44 11 22
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p144A(Scanner sc) {
        int n = sc.nextInt();
        int[] heights = readInts(sc, n);
        int max = 0;
        int min = 0;
        for (int i = 0; i < n; i++) {
            if (heights[i] > heights[max]) {
                max = i;                                // first maximum
            }
            if (heights[i] <= heights[min]) {
                min = i;                                // last minimum
            }
        }
        System.out.println(max + (n - 1 - min) - (max > min ? 1 : 0));
    }

    // ---------------------------------------------------------------------
    // 35. 136A Presents
    // Question: The i-th number p says friend i gave a present to friend p. For each
    //           friend, print who gave them their present.
    // Input   : n, then n numbers p
    // Output  : n numbers
    // Sample  : 4 / 2 3 4 1
    // Result  : 4 1 2 3
    // ---------------------------------------------------------------------
    static void p136A(Scanner sc) {
        int n = sc.nextInt();
        int[] giver = new int[n];
        for (int i = 1; i <= n; i++) {
            giver[sc.nextInt() - 1] = i;
        }
        StringBuilder out = new StringBuilder();
        for (int g : giver) {
            out.append(g).append(' ');
        }
        System.out.println(out.toString().trim());
    }

    // ---------------------------------------------------------------------
    // 36. 268A Games
    // Question: Each team has a home and a guest colour. When a host's home colour equals
    //           the visitor's guest colour, the host changes kit. Each team hosts every
    //           other. How often does this happen?
    // Input   : n, then n lines h a
    // Output  : the count
    // Sample  : 3 / 1 2 / 2 4 / 3 4
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p268A(Scanner sc) {
        int n = sc.nextInt();
        int[] home = new int[n];
        int[] away = new int[n];
        for (int i = 0; i < n; i++) {
            home[i] = sc.nextInt();
            away[i] = sc.nextInt();
        }
        int clashes = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (home[i] == away[j]) {
                    clashes++;
                }
            }
        }
        System.out.println(clashes);
    }

    // ---------------------------------------------------------------------
    // 37. 1399A Remove Smallest
    // Question: You may repeatedly pick two elements that differ by at most 1 and remove
    //           the smaller. Can the array be reduced to one element?
    // Input   : t, then each test: n and n numbers
    // Output  : YES or NO per test
    // Sample  : 1 / 3 / 1 2 2
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p1399A(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = readInts(sc, n);
            Arrays.sort(a);
            String answer = "YES";
            for (int i = 1; i < n; i++) {
                if (a[i] - a[i - 1] > 1) {
                    answer = "NO";
                }
            }
            System.out.println(answer);
        }
    }

    // ---------------------------------------------------------------------
    // 38. 1353B Two Arrays And Swaps
    // Question: Arrays a and b have n elements. You may swap a[i] with b[j] at most k
    //           times. Find the largest possible sum of a.
    // Input   : t, then each test: n k, array a, array b
    // Output  : one sum per test
    // Sample  : 1 / 2 1 / 1 2 / 3 4
    // Result  : 6
    // ---------------------------------------------------------------------
    static void p1353B(Scanner sc) {
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = readInts(sc, n);
            int[] b = readInts(sc, n);
            Arrays.sort(a);
            Arrays.sort(b);
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if (i < k && b[n - 1 - i] > a[i]) {
                    a[i] = b[n - 1 - i];
                }
                sum += a[i];
            }
            System.out.println(sum);
        }
    }

    // ---------------------------------------------------------------------
    // 39. 158B Taxi
    // Question: Groups of 1 to 4 children go on a trip. A group must stay in one car of 4
    //           seats. What is the fewest taxis?
    // Input   : n, then n group sizes
    // Output  : number of taxis
    // Sample  : 5 / 1 2 4 3 3
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p158B(Scanner sc) {
        int n = sc.nextInt();
        int[] count = new int[5];
        while (n-- > 0) {
            count[sc.nextInt()]++;
        }
        int ones = Math.max(0, count[1] - count[3]);    // a 1 rides with each 3
        System.out.println(count[4] + count[3] + (2 * count[2] + ones + 3) / 4);
    }

    // ---------------------------------------------------------------------
    // 40. 230A Dragons
    // Question: You have strength s and must fight n dragons in any order. You win only if
    //           s is strictly greater than the dragon's strength, then gain its bonus. Can
    //           you beat all?
    // Input   : s n, then n lines strength bonus
    // Output  : YES or NO
    // Sample  : 2 2 / 1 99 / 100 0
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p230A(Scanner sc) {
        long strength = sc.nextLong();
        int n = sc.nextInt();
        int[][] dragons = new int[n][2];
        for (int i = 0; i < n; i++) {
            dragons[i][0] = sc.nextInt();
            dragons[i][1] = sc.nextInt();
        }
        Arrays.sort(dragons, (a, b) -> Integer.compare(a[0], b[0]));
        for (int[] dragon : dragons) {
            if (strength <= dragon[0]) {
                System.out.println("NO");
                return;
            }
            strength += dragon[1];
        }
        System.out.println("YES");
    }

    // ---------------------------------------------------------------------
    // 41. 381A Sereja and Dima
    // Question: Cards lie in a row. Two players alternate, each taking the larger of the
    //           two end cards. Print both final scores.
    // Input   : n, then n distinct values
    // Output  : score of player 1 and player 2
    // Sample  : 4 / 4 1 2 10
    // Result  : 12 5
    // ---------------------------------------------------------------------
    static void p381A(Scanner sc) {
        int n = sc.nextInt();
        int[] cards = readInts(sc, n);
        int[] score = new int[2];
        int left = 0;
        int right = n - 1;
        for (int turn = 0; left <= right; turn ^= 1) {
            score[turn] += cards[left] > cards[right] ? cards[left++] : cards[right--];
        }
        System.out.println(score[0] + " " + score[1]);
    }

    // ---------------------------------------------------------------------
    // 42. 337A Puzzles
    // Question: From m puzzles with given piece counts choose n so that the largest minus
    //           smallest is as small as possible.
    // Input   : n m, then m sizes
    // Output  : the smallest difference
    // Sample  : 4 6 / 10 12 10 7 5 22
    // Result  : 5
    // ---------------------------------------------------------------------
    static void p337A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] sizes = readInts(sc, m);
        Arrays.sort(sizes);
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + n <= m; i++) {
            best = Math.min(best, sizes[i + n - 1] - sizes[i]);
        }
        System.out.println(best);
    }

    // ---------------------------------------------------------------------
    // 43. 427A Police Recruits
    // Question: Events arrive in order: a positive number hires that many officers, -1 is a
    //           crime. A crime with no free officer goes untreated. Count untreated crimes.
    // Input   : n, then n events
    // Output  : the count
    // Sample  : 3 / -1 1 -1
    // Result  : 1
    // ---------------------------------------------------------------------
    static void p427A(Scanner sc) {
        int n = sc.nextInt();
        int free = 0;
        int untreated = 0;
        while (n-- > 0) {
            int event = sc.nextInt();
            if (event > 0) {
                free += event;
            } else if (free > 0) {
                free--;
            } else {
                untreated++;
            }
        }
        System.out.println(untreated);
    }

    // ---------------------------------------------------------------------
    // 44. 327A Flipping Game
    // Question: In a 0/1 array you must flip exactly one segment (0 becomes 1 and 1 becomes
    //           0). What is the most ones you can have?
    // Input   : n, then n bits
    // Output  : the maximum count
    // Sample  : 5 / 1 0 0 1 0
    // Result  : 4
    // ---------------------------------------------------------------------
    static void p327A(Scanner sc) {
        int n = sc.nextInt();
        int ones = 0;
        int current = 0;
        int best = -1;
        for (int i = 0; i < n; i++) {
            int bit = sc.nextInt();
            ones += bit;
            int gain = bit == 0 ? 1 : -1;
            current = Math.max(gain, current + gain);
            best = Math.max(best, current);
        }
        System.out.println(ones + best);
    }

    // =====================================================================
    // PREFIX SUMS AND BINARY SEARCH
    // =====================================================================

    // ---------------------------------------------------------------------
    // 45. 368B Sereja and Suffixes
    // Question: For each query position l, count the distinct values in the array from l to
    //           the end.
    // Input   : n m, then n numbers, then m positions
    // Output  : one count per query
    // Sample  : 4 2 / 1 2 1 2 / 1 / 4
    // Result  : 2 / 1
    // ---------------------------------------------------------------------
    static void p368B(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = readInts(sc, n);
        int[] distinct = new int[n];
        Set<Integer> seen = new HashSet<>();
        for (int i = n - 1; i >= 0; i--) {
            seen.add(a[i]);
            distinct[i] = seen.size();
        }
        StringBuilder out = new StringBuilder();
        while (m-- > 0) {
            out.append(distinct[sc.nextInt() - 1]).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 46. 313B Ilya and Queries
    // Question: For a string of . and #, each query asks how many positions i in [l, r-1]
    //           have the same character at i and i+1.
    // Input   : the string, m, then m lines l r
    // Output  : one count per query
    // Sample  : ..##. / 1 / 1 5
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p313B(Scanner sc) {
        String s = sc.next();
        int[] prefix = new int[s.length()];
        for (int i = 1; i < s.length(); i++) {
            prefix[i] = prefix[i - 1] + (s.charAt(i) == s.charAt(i - 1) ? 1 : 0);
        }
        int m = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (m-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            out.append(prefix[r - 1] - prefix[l - 1]).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 47. 433B Kuriyama Mirai's Stones
    // Question: Answer m queries: type 1 asks the sum of values from l to r, type 2 asks
    //           the same after sorting all values.
    // Input   : n, the values, m, then m lines type l r
    // Output  : one sum per query
    // Sample  : 3 / 6 4 2 / 2 / 1 1 2 / 2 1 2
    // Result  : 10 / 6
    // ---------------------------------------------------------------------
    static void p433B(Scanner sc) {
        int n = sc.nextInt();
        int[] a = readInts(sc, n);
        int[] sorted = a.clone();
        Arrays.sort(sorted);
        long[] plain = new long[n + 1];
        long[] ordered = new long[n + 1];
        for (int i = 0; i < n; i++) {
            plain[i + 1] = plain[i] + a[i];
            ordered[i + 1] = ordered[i] + sorted[i];
        }
        int m = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (m-- > 0) {
            long[] prefix = sc.nextInt() == 1 ? plain : ordered;
            int l = sc.nextInt();
            int r = sc.nextInt();
            out.append(prefix[r] - prefix[l - 1]).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 48. 474B Worms
    // Question: Worms lie in piles and are numbered consecutively pile by pile. For each
    //           given number, find its pile.
    // Input   : n, pile sizes, m, then m worm numbers
    // Output  : one pile number per query
    // Sample  : 3 / 2 7 3 / 2 / 2 10
    // Result  : 1 / 3
    // ---------------------------------------------------------------------
    static void p474B(Scanner sc) {
        int n = sc.nextInt();
        int[] end = readInts(sc, n);
        for (int i = 1; i < n; i++) {
            end[i] += end[i - 1];
        }
        int m = sc.nextInt();
        StringBuilder out = new StringBuilder();
        while (m-- > 0) {
            int index = Arrays.binarySearch(end, sc.nextInt());
            out.append((index >= 0 ? index : -index - 1) + 1).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 49. 492B Vanya and Lanterns
    // Question: Lanterns stand on a street of length l. All use the same radius d. Find the
    //           smallest d that lights the whole street.
    // Input   : n l, then n positions
    // Output  : d with decimals
    // Sample  : 2 5 / 2 5
    // Result  : 2.0000000000
    // ---------------------------------------------------------------------
    static void p492B(Scanner sc) {
        int n = sc.nextInt();
        int length = sc.nextInt();
        int[] a = readInts(sc, n);
        Arrays.sort(a);
        double radius = Math.max(a[0], length - a[n - 1]);
        for (int i = 1; i < n; i++) {
            radius = Math.max(radius, (a[i] - a[i - 1]) / 2.0);
        }
        System.out.printf("%.10f%n", radius);
    }

    // =====================================================================
    // CONSTRUCTION, GRAPHS AND DP
    // =====================================================================

    // ---------------------------------------------------------------------
    // 50. 510A Fox and Snake
    // Question: Draw an n x m board with a snake: odd rows are full of #, even rows have
    //           one # at alternating ends (right first).
    // Input   : n m (n is odd)
    // Output  : n lines of the board
    // Sample  : 3 3
    // Result  : ### / ..# / ###
    // ---------------------------------------------------------------------
    static void p510A(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        for (int row = 0; row < n; row++) {
            if (row % 2 == 0) {
                System.out.println("#".repeat(m));
            } else if (row % 4 == 1) {
                System.out.println(".".repeat(m - 1) + "#");
            } else {
                System.out.println("#" + ".".repeat(m - 1));
            }
        }
    }

    // ---------------------------------------------------------------------
    // 51. 489C Given Length and Sum of Digits
    // Question: Find the smallest and largest non-negative integers with exactly m digits
    //           and digit sum s. No leading zeros.
    // Input   : m s
    // Output  : smallest and largest, or -1 -1
    // Sample  : 2 15
    // Result  : 69 96
    // ---------------------------------------------------------------------
    static void p489C(Scanner sc) {
        int m = sc.nextInt();
        int s = sc.nextInt();
        if (s == 0) {
            System.out.println(m == 1 ? "0 0" : "-1 -1");
            return;
        }
        if (s > 9 * m) {
            System.out.println("-1 -1");
            return;
        }
        char[] small = new char[m];
        int rest = s - 1;                               // keep 1 for the first digit
        for (int i = m - 1; i > 0; i--) {
            int digit = Math.min(9, rest);
            small[i] = (char) ('0' + digit);
            rest -= digit;
        }
        small[0] = (char) ('1' + rest);
        StringBuilder large = new StringBuilder();
        int left = s;
        for (int i = 0; i < m; i++) {
            int digit = Math.min(9, left);
            large.append(digit);
            left -= digit;
        }
        System.out.println(new String(small) + " " + large);
    }

    // ---------------------------------------------------------------------
    // 52. 500A New Year Transportation
    // Question: Cells 1..n are on a line. From cell i a portal goes to cell i + a[i], one
    //           way. Starting at cell 1, can you reach cell t?
    // Input   : n t, then n-1 jump values
    // Output  : YES or NO
    // Sample  : 8 4 / 1 2 1 2 1 2 1
    // Result  : YES
    // ---------------------------------------------------------------------
    static void p500A(Scanner sc) {
        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] jump = readInts(sc, n - 1);
        int cell = 1;
        while (cell < target) {
            cell += jump[cell - 1];
        }
        System.out.println(cell == target ? "YES" : "NO");
    }

    // ---------------------------------------------------------------------
    // 53. 580C Kefa and Park
    // Question: A tree has cats on some vertices. Vertex 1 is home and leaves are
    //           restaurants. Count leaves whose path from home never has more than m cats
    //           in a row.
    // Input   : n m, then n flags, then n-1 edges
    // Output  : number of leaves
    // Sample  : 4 1 / 1 1 0 0 / 1 2 / 1 3 / 1 4
    // Result  : 2
    // ---------------------------------------------------------------------
    static void p580C(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] cat = readInts(sc, n);
        List<List<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;
            tree.get(a).add(b);
            tree.get(b).add(a);
        }
        Deque<int[]> stack = new ArrayDeque<>();        // {node, parent, cats in a row}
        stack.push(new int[]{0, -1, cat[0]});
        int leaves = 0;
        while (!stack.isEmpty()) {
            int[] top = stack.pop();
            if (top[2] > m) {
                continue;
            }
            if (top[0] != 0 && tree.get(top[0]).size() == 1) {
                leaves++;
            }
            for (int next : tree.get(top[0])) {
                if (next != top[1]) {
                    stack.push(new int[]{next, top[0], cat[next] == 1 ? top[2] + 1 : 0});
                }
            }
        }
        System.out.println(leaves);
    }

    // ---------------------------------------------------------------------
    // 54. 431C k-Tree
    // Question: In a tree every vertex has k children, joined by edges of weight 1..k.
    //           Count paths from the root with total weight n using at least one edge of
    //           weight d or more (mod 1e9+7).
    // Input   : n k d
    // Output  : the count
    // Sample  : 3 3 2
    // Result  : 3
    // ---------------------------------------------------------------------
    static void p431C(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int d = sc.nextInt();
        long mod = 1_000_000_007L;
        long[][] ways = new long[n + 1][2];             // [sum][used a big edge]
        ways[0][0] = 1;
        for (int sum = 1; sum <= n; sum++) {
            for (int edge = 1; edge <= Math.min(k, sum); edge++) {
                for (int used = 0; used < 2; used++) {
                    int now = used == 1 || edge >= d ? 1 : 0;
                    ways[sum][now] = (ways[sum][now] + ways[sum - edge][used]) % mod;
                }
            }
        }
        System.out.println(ways[n][1]);
    }

    // ---------------------------------------------------------------------
    // 55. 474D Flowers
    // Question: You eat red and white flowers in a line, and white ones only in groups of
    //           exactly k. For each query, count the possible lines with length from a to b
    //           (mod 1e9+7).
    // Input   : t k, then t lines a b
    // Output  : one count per query
    // Sample  : 3 2 / 1 3 / 2 3 / 4 4
    // Result  : 6 / 5 / 5
    // ---------------------------------------------------------------------
    static void p474D(Scanner sc) {
        int t = sc.nextInt();
        int k = sc.nextInt();
        int max = 100_000;
        long mod = 1_000_000_007L;
        long[] ways = new long[max + 1];
        long[] prefix = new long[max + 1];
        ways[0] = 1;
        for (int i = 1; i <= max; i++) {
            ways[i] = (ways[i - 1] + (i >= k ? ways[i - k] : 0)) % mod;
            prefix[i] = (prefix[i - 1] + ways[i]) % mod;
        }
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            out.append((prefix[b] - prefix[a - 1] + mod) % mod).append('\n');
        }
        System.out.print(out);
    }

    // ---------------------------------------------------------------------
    // 56. 467B Fedor and New Game
    // Question: Each army is a bitmask of soldier types. Another player is Fedor's friend
    //           if the two masks differ in at most k bits. Fedor's mask is given last.
    // Input   : n m k, then m+1 masks
    // Output  : number of friends
    // Sample  : 7 3 1 / 8 5 111 17
    // Result  : 0
    // ---------------------------------------------------------------------
    static void p467B(Scanner sc) {
        sc.nextInt();                                   // number of soldier types
        int m = sc.nextInt();
        int k = sc.nextInt();
        int[] armies = readInts(sc, m + 1);             // Fedor is last
        int friends = 0;
        for (int i = 0; i < m; i++) {
            if (Integer.bitCount(armies[i] ^ armies[m]) <= k) {
                friends++;
            }
        }
        System.out.println(friends);
    }

    // ---------------------------------------------------------------------
    // 57. 339B Xenia and Ringroad
    // Question: Houses 1..n form a one-way circle. Starting at house 1, do m tasks in
    //           order, each at a given house. How long does it take?
    // Input   : n m, then m house numbers
    // Output  : total time
    // Sample  : 4 3 / 3 2 3
    // Result  : 6
    // ---------------------------------------------------------------------
    static void p339B(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        int at = 1;
        long time = 0;
        while (m-- > 0) {
            int next = sc.nextInt();
            time += (next - at + n) % n;
            at = next;
        }
        System.out.println(time);
    }

    public static void main(String[] args) {
        List<Consumer<Scanner>> problems = Arrays.asList(
                CodeforcesPrep2::p41A, CodeforcesPrep2::p236A, CodeforcesPrep2::p59A, CodeforcesPrep2::p61A,
                CodeforcesPrep2::p133A, CodeforcesPrep2::p131A, CodeforcesPrep2::p705A, CodeforcesPrep2::p520A,
                CodeforcesPrep2::p4C, CodeforcesPrep2::p1367A, CodeforcesPrep2::p110A, CodeforcesPrep2::p546A,
                CodeforcesPrep2::p977A, CodeforcesPrep2::p271A, CodeforcesPrep2::p318A, CodeforcesPrep2::p486A,
                CodeforcesPrep2::p476A, CodeforcesPrep2::p148A, CodeforcesPrep2::p228A, CodeforcesPrep2::p200B,
                CodeforcesPrep2::p732A, CodeforcesPrep2::p996A, CodeforcesPrep2::p472A, CodeforcesPrep2::p1335A,
                CodeforcesPrep2::p1374A, CodeforcesPrep2::p1343B, CodeforcesPrep2::p266B, CodeforcesPrep2::p734A,
                CodeforcesPrep2::p677A, CodeforcesPrep2::p467A, CodeforcesPrep2::p344A, CodeforcesPrep2::p25A,
                CodeforcesPrep2::p1030A, CodeforcesPrep2::p144A, CodeforcesPrep2::p136A, CodeforcesPrep2::p268A,
                CodeforcesPrep2::p1399A, CodeforcesPrep2::p1353B, CodeforcesPrep2::p158B, CodeforcesPrep2::p230A,
                CodeforcesPrep2::p381A, CodeforcesPrep2::p337A, CodeforcesPrep2::p427A, CodeforcesPrep2::p327A,
                CodeforcesPrep2::p368B, CodeforcesPrep2::p313B, CodeforcesPrep2::p433B, CodeforcesPrep2::p474B,
                CodeforcesPrep2::p492B, CodeforcesPrep2::p510A, CodeforcesPrep2::p489C, CodeforcesPrep2::p500A,
                CodeforcesPrep2::p580C, CodeforcesPrep2::p431C, CodeforcesPrep2::p474D, CodeforcesPrep2::p467B,
                CodeforcesPrep2::p339B);

        Scanner sc = new Scanner(System.in);
        int problem = sc.nextInt();
        if (problem < 1 || problem > problems.size()) {
            System.out.println("Unknown problem number. Use 1 to " + problems.size() + ".");
            return;
        }
        problems.get(problem - 1).accept(sc);
    }
}
