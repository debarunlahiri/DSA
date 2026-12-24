import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * INTERVIEW PREP - WITCH companies (Wipro, Infosys, TCS, Cognizant, HCL), 7 years experience.
 *
 * This file is written to be EASY TO READ and EASY TO EXPLAIN out loud.
 *   - Simple loops, simple names, no clever tricks.
 *   - Every question has: the problem, the idea in plain English, an example,
 *     and "Interviewer may ask" follow-ups with short answers.
 *
 * PART 1 : DSA questions (arrays, strings, math)
 * PART 2 : Java 8 Stream API questions
 *
 * Works on Java 8 or newer.
 * For Java 9 to Java 21 features (records, sealed, pattern switch, virtual threads,
 * sequenced collections, Stream.toList ...) see WitchJava21Prep.java (needs JDK 21).
 */
public class WitchDsaStreamPrep {

    // =====================================================================
    // PART 1 : DSA
    // =====================================================================

    // ---------------------------------------------------------------------
    // Q1. Reverse a String
    // Question: You are given a string. Write a method that returns it reversed, without
    //           using the built-in reverse() of StringBuilder. Handle a null input.
    // Example : "hello" -> "olleh"
    // Idea    : Walk the string from the LAST character to the FIRST and
    //           add each character to a new string.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask:
    //   Why StringBuilder and not "result = result + c"?
    //   -> Strings are immutable. Each + creates a new String object (slow).
    //      StringBuilder changes the same object (fast).
    // ---------------------------------------------------------------------
    static String reverseString(String text) {
        if (text == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    // ---------------------------------------------------------------------
    // Q2. Check Palindrome
    // Question: Given a string, check whether it reads the same from both ends. Ignore
    //           upper/lower case and spaces, and do not build a reversed copy.
    // Example : "madam" -> true, "hello" -> false
    // Idea    : Compare first char with last, second with second-last, and so on.
    //           If any pair is different, it is NOT a palindrome.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "What about 'Madam' or 'A man a plan'?"
    //   -> Convert to lower case and remove spaces first (done below).
    // ---------------------------------------------------------------------
    static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        String clean = text.toLowerCase().replace(" ", "");
        int left = 0;
        int right = clean.length() - 1;
        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                return false;      // found a mismatch
            }
            left++;
            right--;
        }
        return true;
    }

    // ---------------------------------------------------------------------
    // Q3. Check Prime Number
    // Question: Given an integer n, return true if it is a prime number and false
    //           otherwise. It should be efficient for large values, and handle 0, 1 and
    //           negative numbers.
    // Example : 17 -> true, 15 -> false
    // Idea    : A prime is only divisible by 1 and itself.
    //           We try dividing by 2, 3, 4 ... up to the square root of n.
    //           If nothing divides it, it is prime.
    // Why square root? If n = a * b, one of a or b is always <= sqrt(n).
    // Time    : O(sqrt n)   Space : O(1)
    // Interviewer may ask: "Can you skip more divisors?"
    //   -> Check 2 first, then only odd numbers.
    // ---------------------------------------------------------------------
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;          // 0 and 1 are not prime
        }
        for (int i = 2; i <= n / i; i++) {   // same as i * i <= n, without overflow
            if (n % i == 0) {
                return false;      // divisible, so not prime
            }
        }
        return true;
    }

    // ---------------------------------------------------------------------
    // Q4. Fibonacci Series
    // Question: Print the first n terms of the Fibonacci series without using recursion,
    //           using constant extra variables.
    // Example : 5 terms -> 0 1 1 2 3
    // Idea    : Every number = sum of the previous two. Keep two variables.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "Why is recursion slow here?"
    //   -> fib(5) calls fib(4) and fib(3); fib(4) calls fib(3) again...
    //      The same work is repeated again and again (O(2^n)).
    // ---------------------------------------------------------------------
    static List<Long> fibonacci(int count) {
        List<Long> series = new ArrayList<>();
        long previous = 0;
        long current = 1;
        for (int i = 0; i < count; i++) {
            series.add(previous);
            long next = previous + current;
            previous = current;
            current = next;
        }
        return series;
    }

    // ---------------------------------------------------------------------
    // Q5. Factorial
    // Question: Write a method to find the factorial of a non-negative number n using a
    //           loop, and tell where it stops working.
    // Example : 5! = 5 x 4 x 3 x 2 x 1 = 120
    // Idea    : Multiply all numbers from 1 to n.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "What happens for a big n like 25?"
    //   -> long overflows after 20!. Use BigInteger for bigger values.
    // ---------------------------------------------------------------------
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q6. Second Largest Number in an Array
    // Question: Given an unsorted integer array, find the second largest distinct value
    //           in a single pass, without sorting.
    // Example : {10, 5, 8, 20, 15} -> 15
    // Idea    : Keep two boxes: "largest" and "secondLargest". Go through the
    //           array once and update the boxes when you find a bigger number.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "Can you do it by sorting?"
    //   -> Yes, but sorting is O(n log n). One loop is faster.
    // ---------------------------------------------------------------------
    static int secondLargest(int[] numbers) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int number : numbers) {
            if (number > largest) {
                second = largest;      // old largest becomes second
                largest = number;
            } else if (number > second && number != largest) {
                second = number;
            }
        }
        return second;
    }

    // ---------------------------------------------------------------------
    // Q7. Remove Duplicates from an Array
    // Question: An array contains repeated values. Return a new array without duplicates,
    //           keeping the order in which values first appear.
    // Example : {1, 2, 2, 3, 4, 4, 5} -> {1, 2, 3, 4, 5}
    // Idea    : A Set never keeps duplicates. LinkedHashSet also keeps the
    //           original order.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "HashSet vs LinkedHashSet vs TreeSet?"
    //   -> HashSet: no order. LinkedHashSet: insertion order. TreeSet: sorted.
    // ---------------------------------------------------------------------
    static int[] removeDuplicates(int[] numbers) {
        Set<Integer> unique = new java.util.LinkedHashSet<>();
        for (int number : numbers) {
            unique.add(number);
        }
        int[] result = new int[unique.size()];
        int index = 0;
        for (int number : unique) {
            result[index] = number;
            index++;
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q8. Two Sum   (asked very often)
    // Question: Given an array and a target, return the indexes of the two elements that
    //           add up to the target. You cannot use the same element twice. Do better
    //           than O(n
    // Example : {2, 7, 11, 15}, target 9 -> indexes [0, 1] because 2 + 7 = 9
    // Idea    : For each number, the partner we need is (target - number).
    //           Keep a map of numbers we have already seen.
    //           If the partner is in the map, we are done.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "What is the brute force?"
    //   -> Two nested loops checking every pair: O(n^2). The map makes it O(n).
    // ---------------------------------------------------------------------
    static int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> seen = new HashMap<>();   // number -> its index
        for (int i = 0; i < numbers.length; i++) {
            int partner = target - numbers[i];
            if (seen.containsKey(partner)) {
                return new int[]{seen.get(partner), i};
            }
            seen.put(numbers[i], i);
        }
        return new int[]{-1, -1};   // not found
    }

    // ---------------------------------------------------------------------
    // Q9. Check Anagram
    // Question: Given two strings, check whether one can be made by rearranging all the
    //           letters of the other. Ignore case.
    // Example : "listen" and "silent" -> true
    // Idea    : Two words are anagrams if they use the same letters the same
    //           number of times. Sort both and compare.
    // Time    : O(n log n)   Space : O(n)
    // Interviewer may ask: "Can you do better than sorting?"
    //   -> Yes. Count letters in an int[26] array: O(n).
    // ---------------------------------------------------------------------
    static boolean isAnagram(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        char[] a = first.toLowerCase().toCharArray();
        char[] b = second.toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    // ---------------------------------------------------------------------
    // Q10. Count Frequency of Each Character
    // Question: Given a string, count how many times each character occurs and print them
    //           in the order they first appear.
    // Example : "hello" -> {h=1, e=1, l=2, o=1}
    // Idea    : Use a map. If the letter is new put 1, else add 1 to its count.
    // Time    : O(n)   Space : O(k)  (k = number of different letters)
    // Interviewer may ask: "HashMap vs LinkedHashMap vs TreeMap?"
    //   -> HashMap: no order. LinkedHashMap: insertion order. TreeMap: sorted by key.
    // ---------------------------------------------------------------------
    static Map<Character, Integer> charFrequency(String text) {
        Map<Character, Integer> count = new LinkedHashMap<>();
        for (char letter : text.toCharArray()) {
            if (count.containsKey(letter)) {
                count.put(letter, count.get(letter) + 1);
            } else {
                count.put(letter, 1);
            }
        }
        return count;
    }

    // ---------------------------------------------------------------------
    // Q11. Sort an array of 0s, 1s and 2s
    // Question: An array contains only 0s, 1s and 2s. Sort it in place in linear time
    //           without calling any sort method.
    // Example : {2, 0, 1, 2, 0, 1} -> {0, 0, 1, 1, 2, 2}
    // Idea    : Easy way - count how many 0s, 1s, 2s there are, then write
    //           them back in order.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "Can you do it in ONE pass?"
    //   -> Yes, the Dutch National Flag algorithm using three pointers
    //      (low, mid, high). Mention it, explain only if asked.
    // ---------------------------------------------------------------------
    static void sortZeroOneTwo(int[] numbers) {
        int zeros = 0, ones = 0, twos = 0;
        for (int number : numbers) {
            if (number == 0) {
                zeros++;
            } else if (number == 1) {
                ones++;
            } else {
                twos++;
            }
        }
        int index = 0;
        for (int i = 0; i < zeros; i++) {
            numbers[index++] = 0;
        }
        for (int i = 0; i < ones; i++) {
            numbers[index++] = 1;
        }
        for (int i = 0; i < twos; i++) {
            numbers[index++] = 2;
        }
    }

    // ---------------------------------------------------------------------
    // Q12. Find the Missing Number (1 to n)
    // Question: An array holds n - 1 distinct numbers taken from 1 to n. Find the one
    //           missing number using no extra collection.
    // Example : {1, 2, 4, 5}, n = 5 -> 3
    // Idea    : Sum of 1..n is n * (n + 1) / 2. Subtract the sum of the array.
    //           What is left is the missing number.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "What if n is very large?"
    //   -> The sum can overflow int; use long or XOR.
    // ---------------------------------------------------------------------
    static int missingNumber(int[] numbers, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int number : numbers) {
            actualSum += number;
        }
        return expectedSum - actualSum;
    }

    // ---------------------------------------------------------------------
    // Q13. Maximum Subarray Sum (Kadane's Algorithm)
    // Question: Given an array with positive and negative numbers, find the largest sum
    //           of any continuous subarray. It must also work when all numbers are
    //           negative.
    // Example : {-2, 1, -3, 4, -1, 2, 1, -5, 4} -> 6  (subarray 4, -1, 2, 1)
    // Idea    : Walk through the array keeping a running sum.
    //           If the running sum becomes negative, throw it away and start
    //           again from the next number (a negative sum can only hurt).
    //           Remember the best sum seen.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "How to return the subarray itself?"
    //   -> Track the start and end index when the best sum changes.
    // ---------------------------------------------------------------------
    static int maxSubarraySum(int[] numbers) {
        int best = numbers[0];
        int running = 0;
        for (int number : numbers) {
            running = running + number;
            if (running > best) {
                best = running;
            }
            if (running < 0) {
                running = 0;        // start fresh
            }
        }
        return best;
    }

    // ---------------------------------------------------------------------
    // Q14. Valid Parentheses
    // Question: Given a string of brackets (), {} and [], check that every bracket is
    //           closed by the same type and in the correct order.
    // Example : "()[]{}" -> true, "(]" -> false
    // Idea    : Use a stack. Push every opening bracket.
    //           For a closing bracket, the top of the stack must be its pair.
    //           At the end the stack must be empty.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Why a stack?"
    //   -> The LAST opened bracket must be the FIRST one closed (LIFO).
    // ---------------------------------------------------------------------
    static boolean isValidParentheses(String text) {
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                boolean pairMatches = (c == ')' && open == '(')
                        || (c == '}' && open == '{')
                        || (c == ']' && open == '[');
                if (!pairMatches) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    // ---------------------------------------------------------------------
    // Q15. Merge Two Sorted Arrays
    // Question: You have two arrays that are already sorted. Combine them into one sorted
    //           array in O(n + m), without calling sort.
    // Example : {1, 3, 5} + {2, 4, 6} -> {1, 2, 3, 4, 5, 6}
    // Idea    : Put one finger on the start of each array. Take the smaller
    //           value, move that finger. When one array ends, copy the rest.
    // Time    : O(n + m)   Space : O(n + m)
    // Interviewer may ask: "Merge in place when the first array has spare room?"
    //   -> Fill it from the back.
    // ---------------------------------------------------------------------
    static int[] mergeSortedArrays(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        int i = 0, j = 0, k = 0;
        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                result[k++] = first[i++];
            } else {
                result[k++] = second[j++];
            }
        }
        while (i < first.length) {
            result[k++] = first[i++];
        }
        while (j < second.length) {
            result[k++] = second[j++];
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q16. First Non-Repeating Character
    // Question: Find the first character in a string that occurs only once. Return a
    //           marker if there is none.
    // Example : "swiss" -> 'w'
    // Idea    : Count every letter, then find the first letter with count 1.
    // Interviewer may ask: "Complexity?"
    //   -> O(n) time: one pass to count and one to search.
    // ---------------------------------------------------------------------
    static char firstNonRepeating(String text) {
        Map<Character, Integer> count = charFrequency(text);
        for (char letter : text.toCharArray()) {
            if (count.get(letter) == 1) {
                return letter;
            }
        }
        return '-';   // none found
    }

    // ---------------------------------------------------------------------
    // Q17. GCD and LCM
    // Question: Write methods to find the GCD (HCF) and the LCM of two positive integers
    //           efficiently.
    // Example : 12 and 18 -> GCD 6, LCM 36
    // Idea    : Euclid's rule: gcd(a, b) = gcd(b, a % b). Stop when b is 0.
    //           LCM = (a / GCD) * b.
    // Interviewer may ask: "Why divide before multiplying in LCM?"
    //   -> (a / gcd) * b avoids overflow.
    // ---------------------------------------------------------------------
    static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;      // divide first to avoid overflow
    }

    // ---------------------------------------------------------------------
    // Q18. Armstrong Number
    // Question: An Armstrong number equals the sum of its digits, each raised to the
    //           number of digits. Check whether a given number is one.
    // Example : 153 -> 1^3 + 5^3 + 3^3 = 153 -> true
    // Idea    : Take each digit, raise it to the power of the number of digits,
    //           add them all. If the total equals the number, it is Armstrong.
    // Interviewer may ask: "Which other 3-digit ones exist?"
    //   -> 370, 371 and 407.
    // ---------------------------------------------------------------------
    static boolean isArmstrong(int number) {
        int digitCount = String.valueOf(number).length();
        int total = 0;
        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;                       // last digit
            total += (int) Math.pow(digit, digitCount);
            temp = temp / 10;                            // remove last digit
        }
        return total == number;
    }

    // ---------------------------------------------------------------------
    // Q19. Move All Zeros to the End
    // Question: Move all zeros in an array to the end, keeping the other elements in
    //           their original order. Do it in place.
    // Example : {0, 1, 0, 3, 12} -> {1, 3, 12, 0, 0}
    // Idea    : Copy the non-zero numbers to the front, then fill zeros.
    // Interviewer may ask: "Complexity?"
    //   -> O(n) time and O(1) space.
    // ---------------------------------------------------------------------
    static void moveZerosToEnd(int[] numbers) {
        int position = 0;
        for (int number : numbers) {
            if (number != 0) {
                numbers[position] = number;
                position++;
            }
        }
        while (position < numbers.length) {
            numbers[position] = 0;
            position++;
        }
    }

    // ---------------------------------------------------------------------
    // Q20. Reverse Words in a Sentence
    // Question: Given a sentence with possibly extra spaces, reverse the order of the
    //           words but not the letters inside them.
    // Example : "I love Java" -> "Java love I"
    // Idea    : Split into words, then read the words from the back.
    // Interviewer may ask: "How are multiple spaces handled?"
    //   -> trim() and split("\\s+").
    // ---------------------------------------------------------------------
    static String reverseWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        return result.toString();
    }

    // ---------------------------------------------------------------------
    // Q21. Majority Element (appears more than n/2 times)
    // Question: An array has an element that appears more than n/2 times. Find it.
    // Example : {2, 2, 1, 1, 2, 2, 3} -> 2
    // Idea    : Count each number with a map. Return the one whose count is
    //           more than half of the array size.
    // Interviewer may ask: "Can it be done in O(1) space?"
    //   -> Yes, the Boyer-Moore voting algorithm.
    // ---------------------------------------------------------------------
    static int majorityElement(int[] numbers) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int number : numbers) {
            count.put(number, count.getOrDefault(number, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            if (entry.getValue() > numbers.length / 2) {
                return entry.getKey();
            }
        }
        return -1;
    }

    // ---------------------------------------------------------------------
    // Q22. Climbing Stairs (1 or 2 steps at a time) - basic DP
    // Question: You are climbing a staircase of n steps and can take 1 or 2 steps at a
    //           time. How many different ways can you reach the top?
    // Example : 5 stairs -> 8 ways
    // Idea    : Ways to reach stair n = ways to reach (n-1) + ways to reach (n-2).
    //           It is the Fibonacci pattern again.
    // Interviewer may ask: "What if 3 steps are also allowed?"
    //   -> Add the previous three values.
    // ---------------------------------------------------------------------
    static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int waysTwoBack = 1;   // ways for stair 1
        int waysOneBack = 2;   // ways for stair 2
        for (int stair = 3; stair <= n; stair++) {
            int ways = waysOneBack + waysTwoBack;
            waysTwoBack = waysOneBack;
            waysOneBack = ways;
        }
        return waysOneBack;
    }

    // ---------------------------------------------------------------------
    // Q23. Longest Substring Without Repeating Characters (sliding window)
    // Question: Given a string, find the length of the longest substring that contains no
    //           repeated character.
    // Example : "abcabcbb" -> 3 ("abc")
    // Idea    : Keep a "window" of unique letters using a Set.
    //           Move the right end forward. If the new letter is already in the
    //           window, shrink from the left until it is gone.
    // Time    : O(n)   Space : O(k)
    // Interviewer may ask: "Can the left pointer jump?"
    //   -> Yes, store each character's last index in a map.
    // ---------------------------------------------------------------------
    static int longestUniqueSubstring(String text) {
        Set<Character> window = new HashSet<>();
        int left = 0;
        int longest = 0;
        for (int right = 0; right < text.length(); right++) {
            while (window.contains(text.charAt(right))) {
                window.remove(text.charAt(left));
                left++;
            }
            window.add(text.charAt(right));
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }

    // ---------------------------------------------------------------------
    // Q24. Binary Search
    // Question: Given a sorted array, find the index of a target value in O(log n) time.
    //           Return -1 if it is absent.
    // Example : {1, 3, 5, 7, 9}, target 7 -> index 3
    // Idea    : The array MUST be sorted. Look at the middle element.
    //           Target is bigger -> search the right half. Smaller -> left half.
    //           Each step throws away half the array.
    // Time    : O(log n)   Space : O(1)
    // Interviewer may ask: "Why low + (high - low) / 2 and not (low + high) / 2?"
    //   -> low + high can overflow int for very large arrays.
    // ---------------------------------------------------------------------
    static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;       // go right
            } else {
                high = mid - 1;      // go left
            }
        }
        return -1;                   // not found
    }

    // ---------------------------------------------------------------------
    // Q25. Reverse a Number, Sum of Digits, Palindrome Number
    // Question: Without converting to a String: reverse the digits of a number, add up
    //           its digits, and check whether it is a palindrome.
    // Example : 1234 -> reverse 4321, digit sum 10.  121 is a palindrome number.
    // Idea    : number % 10 gives the LAST digit. number / 10 removes it.
    // Interviewer may ask: "What about overflow when reversing?"
    //   -> Use long or check the limit before multiplying by 10.
    // ---------------------------------------------------------------------
    static int reverseNumber(int number) {
        int reversed = 0;
        while (number > 0) {
            int lastDigit = number % 10;
            reversed = reversed * 10 + lastDigit;
            number = number / 10;
        }
        return reversed;
    }

    static int sumOfDigits(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number = number / 10;
        }
        return sum;
    }

    static boolean isPalindromeNumber(int number) {
        return number == reverseNumber(number);
    }

    // ---------------------------------------------------------------------
    // Q26. Count Vowels and Consonants
    // Question: Count how many vowels and how many consonants a sentence has, ignoring
    //           spaces, digits and symbols.
    // Example : "Hello World" -> 3 vowels, 7 consonants
    // Idea    : Look at every letter. If it is in "aeiou" it is a vowel.
    // Interviewer may ask: "How are upper case letters handled?"
    //   -> The text is lower cased first.
    // ---------------------------------------------------------------------
    static int[] countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;
        for (char c : text.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiou".indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return new int[]{vowels, consonants};
    }

    // ---------------------------------------------------------------------
    // Q27. Rotate Array to the Right by k
    // Question: Rotate an array to the right by k positions. k may be larger than the
    //           length of the array.
    // Example : {1,2,3,4,5,6,7}, k = 3 -> {5,6,7,1,2,3,4}
    // Idea    : The element at index i moves to index (i + k) % length.
    //           % also handles k bigger than the array length.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Can it be done in place?"
    //   -> Reverse the whole array, then reverse each of the two parts.
    // ---------------------------------------------------------------------
    static int[] rotateRight(int[] numbers, int k) {
        int n = numbers.length;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[(i + k) % n] = numbers[i];
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q28. Leaders in an Array (bigger than everything on its right)
    // Question: An element is a leader if it is greater than every element to its right.
    //           Return all leaders in their original order.
    // Example : {16, 17, 4, 3, 5, 2} -> [17, 5, 2]
    // Idea    : Walk from the RIGHT. Remember the biggest number seen so far.
    //           A number bigger than that is a leader.
    // Interviewer may ask: "Is the last element a leader?"
    //   -> Yes, nothing is to its right.
    // ---------------------------------------------------------------------
    static List<Integer> leaders(int[] numbers) {
        List<Integer> result = new ArrayList<>();
        int biggestOnRight = Integer.MIN_VALUE;
        for (int i = numbers.length - 1; i >= 0; i--) {
            if (numbers[i] > biggestOnRight) {
                result.add(numbers[i]);
                biggestOnRight = numbers[i];
            }
        }
        Collections.reverse(result);     // we collected from the right, so flip back
        return result;
    }

    // ---------------------------------------------------------------------
    // Q29. Reverse a Linked List (asked in almost every Java interview)
    // Question: Given the head of a singly linked list, reverse the list in place and
    //           return the new head. Do not create new nodes.
    // Example : 1 -> 2 -> 3 -> null   becomes   3 -> 2 -> 1 -> null
    // Idea    : Walk the list. For each node, point its "next" backwards to the
    //           previous node. Keep three variables: previous, current, nextNode.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "Recursive version?"
    //   -> Possible, but it uses O(n) stack space.
    // ---------------------------------------------------------------------
    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    static Node reverseLinkedList(Node head) {
        Node previous = null;
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;   // 1. remember the rest of the list
            current.next = previous;        // 2. turn the arrow backwards
            previous = current;             // 3. move previous forward
            current = nextNode;             // 4. move current forward
        }
        return previous;                    // previous is the new head
    }

    static String listToString(Node head) {
        StringBuilder text = new StringBuilder();
        for (Node n = head; n != null; n = n.next) {
            text.append(n.value).append(n.next != null ? " -> " : "");
        }
        return text.toString();
    }

    // ---------------------------------------------------------------------
    // Q30. Bubble Sort
    // Question: Implement bubble sort for an integer array, and stop early if the array
    //           is already sorted.
    // Example : {5, 2, 9, 1} -> {1, 2, 5, 9}
    // Idea    : Repeatedly compare neighbours and swap if they are in the wrong
    //           order. The biggest value "bubbles" to the end each round.
    //           If a full round has no swap, the array is already sorted - stop.
    // Time    : O(n^2) worst, O(n) best   Space : O(1)
    // Interviewer may ask: "Which sort does Arrays.sort use?"
    //   -> Dual-pivot Quicksort for primitives, TimSort (merge-based) for objects.
    // ---------------------------------------------------------------------
    static void bubbleSort(int[] numbers) {
        for (int round = 0; round < numbers.length - 1; round++) {
            boolean swapped = false;
            for (int i = 0; i < numbers.length - 1 - round; i++) {
                if (numbers[i] > numbers[i + 1]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // ---------------------------------------------------------------------
    // Q31. Common Elements of Two Arrays
    // Question: Given two arrays, return the values present in both. Each common value
    //           must appear only once.
    // Example : {1,2,3,4} and {3,4,5,6} -> [3, 4]
    // Idea    : Put the first array in a Set. Check each element of the second.
    // Time    : O(n + m)   Space : O(n)
    // Interviewer may ask: "What if both arrays are sorted?"
    //   -> Use two pointers with no extra set.
    // ---------------------------------------------------------------------
    static List<Integer> commonElements(int[] first, int[] second) {
        Set<Integer> firstSet = new HashSet<>();
        for (int number : first) {
            firstSet.add(number);
        }
        Set<Integer> common = new LinkedHashSet<>();
        for (int number : second) {
            if (firstSet.contains(number)) {
                common.add(number);
            }
        }
        return new ArrayList<>(common);
    }

    // ---------------------------------------------------------------------
    // Q32. Find Duplicates in an Array
    // Question: Find every value that appears more than once in an array. Report each one
    //           only once.
    // Example : {4, 3, 2, 4, 3, 5} -> [4, 3]
    // Idea    : Remember what you have seen. If you see it again, it is a duplicate.
    //           Set.add() returns false when the value is already present.
    // Interviewer may ask: "How does Set.add help?"
    //   -> It returns false when the value is already there.
    // ---------------------------------------------------------------------
    static List<Integer> findDuplicates(int[] numbers) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int number : numbers) {
            if (!seen.add(number)) {
                duplicates.add(number);
            }
        }
        return new ArrayList<>(duplicates);
    }

    // ---------------------------------------------------------------------
    // Q33. Compress a String
    // Question: Compress a string by writing each character followed by the number of
    //           times it repeats in a row.
    // Example : "aaabbc" -> "a3b2c1"
    // Idea    : Count how many times the same letter repeats in a row.
    //           When the letter changes, write the letter and its count.
    // Interviewer may ask: "What if the result is longer than the input?"
    //   -> Return the original string instead.
    // ---------------------------------------------------------------------
    static String compressString(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= text.length(); i++) {
            if (i < text.length() && text.charAt(i) == text.charAt(i - 1)) {
                count++;
            } else {
                result.append(text.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return result.toString();
    }

    // ---------------------------------------------------------------------
    // Q34. Longest Common Prefix
    // Question: Given an array of words, find the longest starting part that all of them
    //           share. Return "" if there is none.
    // Example : 2).
    // Example : {"flower", "flow", "flight"} -> "fl"
    // Idea    : Take the first word as the prefix. While another word does not
    //           start with it, cut the last letter off the prefix.
    // Interviewer may ask: "Another way?"
    //   -> Compare column by column and stop at the first mismatch.
    // ---------------------------------------------------------------------
    static String longestCommonPrefix(String[] words) {
        if (words == null || words.length == 0) {
            return "";
        }
        String prefix = words[0];
        for (String word : words) {
            while (!word.startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }

    // ---------------------------------------------------------------------
    // Q35. LRU Cache (7 years experience favourite - "design a cache")
    // Question: Design a cache with a fixed capacity. When it is full, adding a new entry
    //           must remove the one that was used least recently. get and put should be
    //           O(1).
    // Example : capacity 2: put 1, put 2, get 1, put 3 -> key 2 is removed
    // LRU = Least Recently Used. When the cache is full, remove the item that
    // was used the longest time ago.
    // Idea    : LinkedHashMap can keep items in ACCESS order (third constructor
    //           argument = true). removeEldestEntry is called after every put;
    //           returning true removes the oldest item.
    // Time    : O(1) for get and put
    // Interviewer may ask: "How would you build it without LinkedHashMap?"
    //   -> HashMap + doubly linked list. The map gives O(1) lookup, the list
    //      gives O(1) move-to-front and remove-last.
    // ---------------------------------------------------------------------
    static class LruCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        LruCache(int capacity) {
            super(capacity, 0.75f, true);   // true = order by last access
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;       // too many items -> drop the oldest
        }
    }

    // ---------------------------------------------------------------------
    // Q36. Group Anagrams
    // Question: Given a list of words, group together those that are made of exactly the
    //           same letters.
    // Example : {"eat","tea","tan","ate","nat","bat"} -> [[eat,tea,ate],[tan,nat],[bat]]
    // Idea    : Words that are anagrams become the SAME word when their letters
    //           are sorted ("eat" -> "aet"). Use the sorted word as a map key.
    // Time    : O(n * k log k)  (k = word length)
    // Interviewer may ask: "Complexity?"
    //   -> O(n x k log k) for n words of length k.
    // ---------------------------------------------------------------------
    static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    // ---------------------------------------------------------------------
    // Q37. Print a Pyramid Pattern (TCS / Wipro love pattern questions)
    // Question: Print a centred pyramid of stars with the given number of rows. TCS and
    //           Wipro often ask pattern questions.
    // Example : rows = 3 -> 1, 3 and 5 stars
    //        *
    //       ***
    //      *****
    // Idea    : For row i: (rows - i) spaces, then (2 * i - 1) stars.
    // Interviewer may ask: "How would you print it upside down?"
    //   -> Run the row loop from rows down to 1.
    // ---------------------------------------------------------------------
    static void printPyramid(int rows) {
        for (int i = 1; i <= rows; i++) {
            StringBuilder line = new StringBuilder();
            for (int space = 0; space < rows - i; space++) {
                line.append(" ");
            }
            for (int star = 0; star < 2 * i - 1; star++) {
                line.append("*");
            }
            System.out.println(line);
        }
    }

    // ---------------------------------------------------------------------
    // Q38. Swap Two Numbers Without a Third Variable
    // Question: Swap the values of two integer variables without using a third variable.
    // Example : a = 5, b = 9 -> a = 9, b = 5
    // Idea    : a = a + b; b = a - b; a = a - b.
    // Interviewer may ask: "Any risk?"
    //   -> a + b can overflow, but Java wraps around so the result is still right. XOR
    //      also works.
    // ---------------------------------------------------------------------
    static int[] swapWithoutTemp(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;
        return new int[]{a, b};
    }

    // ---------------------------------------------------------------------
    // Q39. Check if Two Strings Are Rotations of Each Other
    // Question: Check whether the second string can be obtained by rotating the first
    //           one.
    // Example : "abcd" and "cdab" -> true
    // Idea    : If you write the first string twice ("abcdabcd"), every rotation
    //           of it is hiding inside.
    // Interviewer may ask: "Why check the lengths?"
    //   -> Otherwise any substring would be accepted.
    // ---------------------------------------------------------------------
    static boolean isRotation(String first, String second) {
        return first.length() == second.length() && (first + first).contains(second);
    }

    // ---------------------------------------------------------------------
    // Q40. Transpose a Matrix
    // Question: Given an m x n matrix, return its transpose, an n x m matrix where rows
    //           become columns.
    // Example : {{1,2,3},{4,5,6}} -> {{1,4},{2,5},{3,6}}
    // Idea    : Row and column swap places: result[col][row] = matrix[row][col].
    // Interviewer may ask: "Can it be done in place?"
    //   -> Only for a square matrix, by swapping across the diagonal.
    // ---------------------------------------------------------------------
    static int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result[c][r] = matrix[r][c];
            }
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q41. Best Time to Buy and Sell Stock
    // Question: You are given daily stock prices. You may buy once and sell once on a
    //           later day. Return the maximum profit, or 0 if no profit is possible.
    // Example : {7, 1, 5, 3, 6, 4} -> 5  (buy at 1, sell at 6)
    // Idea    : Remember the cheapest price so far. For each day, check the profit
    //           if we sell today, and keep the best one.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "What if you can trade many times?"
    //   -> Add every upward step between days.
    // ---------------------------------------------------------------------
    static int maxProfit(int[] prices) {
        int cheapest = Integer.MAX_VALUE;
        int best = 0;
        for (int price : prices) {
            cheapest = Math.min(cheapest, price);     // best day to have bought
            best = Math.max(best, price - cheapest);  // profit if sold today
        }
        return best;
    }

    // ---------------------------------------------------------------------
    // Q42. Product of Array Except Self
    // Question: For every position in an array, return the product of all the other
    //           elements. You may not use division.
    // Example : {1, 2, 3, 4} -> {24, 12, 8, 6}
    // Idea    : answer = (product of everything on the left) x (everything on the right).
    //           First pass fills the left part, second pass multiplies the right part.
    // Time    : O(n)   Space : O(1) extra (not counting the result)
    // Interviewer may ask: "Why no division?"
    //   -> A zero in the array would break it.
    // ---------------------------------------------------------------------
    static int[] productExceptSelf(int[] numbers) {
        int[] result = new int[numbers.length];
        int leftProduct = 1;
        for (int i = 0; i < numbers.length; i++) {
            result[i] = leftProduct;
            leftProduct *= numbers[i];
        }
        int rightProduct = 1;
        for (int i = numbers.length - 1; i >= 0; i--) {
            result[i] *= rightProduct;
            rightProduct *= numbers[i];
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q43. Longest Consecutive Sequence
    // Question: Given an unsorted array, find the length of the longest run of
    //           consecutive integers. Aim for O(n).
    // Example : {100, 4, 200, 1, 3, 2} -> 4  (1, 2, 3, 4)
    // Idea    : Put all numbers in a Set. Start counting only at the beginning of a
    //           run (when number - 1 is not in the set).
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Why is it O(n) with a loop inside a loop?"
    //   -> The inner loop only runs from the start of a run.
    // ---------------------------------------------------------------------
    static int longestConsecutive(int[] numbers) {
        Set<Integer> set = new HashSet<>();
        for (int number : numbers) {
            set.add(number);
        }
        int longest = 0;
        for (int number : set) {
            if (!set.contains(number - 1)) {          // start of a run
                int length = 1;
                while (set.contains(number + length)) {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    // ---------------------------------------------------------------------
    // Q44. Merge Overlapping Intervals
    // Question: You are given intervals such as meeting times. Merge all those that
    //           overlap and return the result.
    // Example : [1,3] [2,6] [8,10] [15,18] -> [1,6] [8,10] [15,18]
    // Idea    : Sort by start. If the next interval starts before the current one
    //           ends, stretch the current one. Otherwise begin a new one.
    // Time    : O(n log n)   Space : O(n)
    // Interviewer may ask: "Do touching intervals merge?"
    //   -> Here yes, because <= is used.
    // ---------------------------------------------------------------------
    static int[][] mergeIntervals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt((int[] i) -> i[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : sorted) {
            int[] last = merged.isEmpty() ? null : merged.get(merged.size() - 1);
            if (last != null && interval[0] <= last[1]) {
                last[1] = Math.max(last[1], interval[1]);      // overlap
            } else {
                merged.add(new int[]{interval[0], interval[1]});
            }
        }
        return merged.toArray(new int[0][]);
    }

    // ---------------------------------------------------------------------
    // Q45. Trapping Rain Water
    // Question: Given bar heights, calculate how many units of rain water are trapped
    //           between the bars.
    // Example : {0,1,0,2,1,0,1,3,2,1,2,1} -> 6
    // Idea    : Water above a bar = smaller of (tallest left, tallest right) - height.
    //           Two pointers: always move the side whose tallest wall is lower.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "Simpler version?"
    //   -> Precompute left and right maximum arrays using O(n) space.
    // ---------------------------------------------------------------------
    static int trapRainWater(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0, water = 0;
        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                water += leftMax - height[left++];
            } else {
                water += rightMax - height[right--];
            }
        }
        return water;
    }

    // ---------------------------------------------------------------------
    // Q46. Top K Frequent Elements
    // Question: Return the k values that occur most frequently in an array.
    // Example : {1,1,1,2,2,3}, k = 2 -> [1, 2]
    // Idea    : Count with a map, sort the keys by count (high to low), take k.
    // Time    : O(n log n)   Space : O(n)
    // Interviewer may ask: "Faster than sorting?"
    //   -> A heap gives O(n log k), bucket sort O(n).
    // ---------------------------------------------------------------------
    static List<Integer> topKFrequent(int[] numbers, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int number : numbers) {
            count.merge(number, 1, Integer::sum);     // add 1 to the count
        }
        List<Integer> keys = new ArrayList<>(count.keySet());
        keys.sort((a, b) -> count.get(b) - count.get(a));
        return new ArrayList<>(keys.subList(0, Math.min(k, keys.size())));
    }

    // ---------------------------------------------------------------------
    // Q47. Kth Largest Element
    // Question: Find the kth largest element in an unsorted array without fully sorting
    //           it.
    // Example : {3,2,1,5,6,4}, k = 2 -> 5
    // Idea    : Keep a min-heap of only k numbers. The smallest of those k (the top)
    //           is the kth largest.
    // Time    : O(n log k)   Space : O(k)
    // Interviewer may ask: "Another option?"
    //   -> Quickselect, O(n) on average.
    // ---------------------------------------------------------------------
    static int kthLargest(int[] numbers, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int number : numbers) {
            heap.add(number);
            if (heap.size() > k) {
                heap.poll();                          // drop the smallest
            }
        }
        return heap.peek();
    }

    // ---------------------------------------------------------------------
    // Q48. Detect a Cycle in a Linked List
    // Question: Given the head of a linked list, detect whether it contains a loop, using
    //           no extra memory.
    // Example : 1 -> 2 -> 3 -> back to 2  =>  true
    // Idea    : Slow moves 1 step, fast moves 2 steps. In a loop they must meet.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "How to find where the loop starts?"
    //   -> Move one pointer to head, then step both by one until they meet.
    // ---------------------------------------------------------------------
    static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // ---------------------------------------------------------------------
    // Q49. Middle of a Linked List
    // Question: Return the middle node of a linked list without counting its length
    //           first.
    // Example : 1 -> 2 -> 3 -> 4 -> 5 -> 3
    // Idea    : When the fast pointer reaches the end, the slow one is in the middle.
    //           For an even length this returns the second middle node.
    // Time    : O(n)   Space : O(1)
    // Interviewer may ask: "To get the first middle for even length?"
    //   -> Loop while fast.next and fast.next.next are not null.
    // ---------------------------------------------------------------------
    static Node middleNode(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // ---------------------------------------------------------------------
    // Q50. Merge Two Sorted Linked Lists
    // Question: Given two sorted linked lists, merge them into one sorted list by
    //           re-linking the existing nodes.
    // Example : 1->3->5 and 2->4->6  =>  1->2->3->4->5->6
    // Idea    : A dummy node starts the result. Keep attaching the smaller node.
    // Time    : O(n + m)   Space : O(1)
    // Interviewer may ask: "What if one list is empty?"
    //   -> The other one is returned as it is.
    // ---------------------------------------------------------------------
    static Node mergeLists(Node first, Node second) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = (first != null) ? first : second;  // attach what is left
        return dummy.next;
    }

    // Small helper: builds a linked list from the given numbers.
    static Node buildList(int... values) {
        Node dummy = new Node(0);
        Node tail = dummy;
        for (int value : values) {
            tail.next = new Node(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    // ---------------------------------------------------------------------
    // Q51. Queue Using Two Stacks
    // Question: Implement a first-in first-out queue using only stack operations.
    // Example : add 1, 2, 3 then remove -> 1
    // Idea    : New items go to 'in'. To remove, pour 'in' into 'out' (this flips the
    //           order), but only when 'out' is empty.
    // Time    : O(1) on average for add and remove
    // Interviewer may ask: "Why amortised O(1)?"
    //   -> Each item moves between the stacks only once.
    // ---------------------------------------------------------------------
    static class StackQueue {
        private final Deque<Integer> in = new ArrayDeque<>();
        private final Deque<Integer> out = new ArrayDeque<>();

        void add(int value) {
            in.push(value);
        }

        int remove() {                    // throws NoSuchElementException if empty
            if (out.isEmpty()) {
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
            return out.pop();
        }
    }

    // ---------------------------------------------------------------------
    // Q52. Next Greater Element
    // Question: For each element, find the first element to its right that is larger than
    //           it. Use -1 if there is none.
    // Example : {4, 5, 2, 25} -> {5, 25, 25, -1}
    // Idea    : Keep a stack of positions still waiting for a bigger number.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Why is it O(n)?"
    //   -> Each index is pushed and popped at most once.
    // ---------------------------------------------------------------------
    static int[] nextGreater(int[] numbers) {
        int[] result = new int[numbers.length];
        Arrays.fill(result, -1);
        Deque<Integer> waiting = new ArrayDeque<>();   // indexes
        for (int i = 0; i < numbers.length; i++) {
            while (!waiting.isEmpty() && numbers[waiting.peek()] < numbers[i]) {
                result[waiting.pop()] = numbers[i];
            }
            waiting.push(i);
        }
        return result;
    }

    // ---------------------------------------------------------------------
    // Q53. Binary Tree Traversals (Inorder and Level Order)
    // Question: Given a binary tree, return its inorder traversal, and also its values
    //           level by level.
    // Example : root 50, children 30 and 70 -> level order [[50], [30, 70]]
    // Idea    : Inorder = left, root, right (recursion). For a binary search tree this
    //           gives sorted output. Level order uses a queue (BFS).
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Preorder and postorder?"
    //   -> Visit the root before or after both children.
    // ---------------------------------------------------------------------
    static class TreeNode {
        int value;
        TreeNode left;
        TreeNode right;

        TreeNode(int value) {
            this.value = value;
        }
    }

    // Adds a value to a binary search tree and returns the root.
    static TreeNode insert(TreeNode root, int value) {
        if (root == null) {
            return new TreeNode(value);
        }
        if (value < root.value) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }

    static void inorder(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        inorder(root.left, result);
        result.add(root.value);
        inorder(root.right, result);
    }

    static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            for (int i = queue.size(); i > 0; i--) {   // only this level's nodes
                TreeNode node = queue.poll();
                level.add(node.value);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }

    // ---------------------------------------------------------------------
    // Q54. Height of a Tree and Validate a BST
    // Question: Find the height of a binary tree, and verify whether it satisfies the
    //           binary search tree rule for every node.
    // Example : root 50, children 30 and 70 -> height 2, valid BST
    // Idea    : Height = 1 + the taller of the two sides.
    //           In a BST every node must lie inside a (min, max) range.
    // Time    : O(n)   Space : O(height)
    // Interviewer may ask: "Why is comparing only with the parent wrong?"
    //   -> A deeper node can break a rule set by an ancestor.
    // ---------------------------------------------------------------------
    static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // Call with min = Long.MIN_VALUE and max = Long.MAX_VALUE.
    static boolean isBst(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.value <= min || node.value >= max) {
            return false;
        }
        return isBst(node.left, min, node.value) && isBst(node.right, node.value, max);
    }

    // ---------------------------------------------------------------------
    // Q55. Search in a Rotated Sorted Array
    // Question: A sorted array of distinct numbers was rotated at an unknown point. Find
    //           the index of a target in O(log n).
    // Example : {4,5,6,7,0,1,2}, target 0 -> index 4
    // Idea    : In binary search, one half is always properly sorted. Check whether
    //           the target lies in that half; if not, go to the other half.
    // Time    : O(log n)   Space : O(1)
    // Interviewer may ask: "With duplicates?"
    //   -> The worst case becomes O(n).
    // ---------------------------------------------------------------------
    static int searchRotated(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (numbers[mid] == target) {
                return mid;
            }
            if (numbers[low] <= numbers[mid]) {                    // left half sorted
                if (target >= numbers[low] && target < numbers[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {                                               // right half sorted
                if (target > numbers[mid] && target <= numbers[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    // ---------------------------------------------------------------------
    // Q56. Count Subarrays With Sum K
    // Question: Count the continuous subarrays whose elements add up to exactly k. The
    //           array may contain negative numbers.
    // Example : {1, 1, 1}, k = 2 -> 2
    // Idea    : If (runningSum - k) was seen before, the part in between adds to k.
    //           Keep a map of running sum -> how many times it happened.
    // Time    : O(n)   Space : O(n)
    // Interviewer may ask: "Why not a sliding window?"
    //   -> It fails with negative numbers.
    // ---------------------------------------------------------------------
    static int countSubarraysWithSum(int[] numbers, int k) {
        Map<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);                              // the empty prefix
        int sum = 0;
        int count = 0;
        for (int number : numbers) {
            sum += number;
            count += seen.getOrDefault(sum - k, 0);
            seen.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    // ---------------------------------------------------------------------
    // Q57. Coin Change (Dynamic Programming)
    // Question: Given coin values with unlimited supply, find the minimum number of coins
    //           that make a given amount, or -1.
    // Example : coins {1, 2, 5}, amount 11 -> 3  (5 + 5 + 1)
    // Idea    : best[a] = 1 + the smallest best[a - coin] over all coins.
    // Interviewer may ask: "Why not always take the biggest coin?"
    //   -> Coins {1,3,4}, amount 6: greedy gives 4+1+1 (3 coins), answer is 3+3 (2).
    // Time    : O(amount x coins)   Space : O(amount)
    // ---------------------------------------------------------------------
    static int coinChange(int[] coins, int amount) {
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);               // means "not possible yet"
        best[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    best[a] = Math.min(best[a], best[a - coin] + 1);
                }
            }
        }
        return best[amount] > amount ? -1 : best[amount];
    }

    // ---------------------------------------------------------------------
    // Q58. Thread-Safe Singleton
    // Question: Implement a singleton class that stays a single object even when many
    //           threads ask for it at once.
    // Example : two calls to getInstance() return the same object
    // Idea    : A static inner class is loaded only when first used, and the JVM
    //           loads a class safely. So it is lazy and thread-safe without locks.
    // Interviewer may ask: "Other ways?"
    //   -> enum singleton, or double-checked locking with a volatile field.
    // ---------------------------------------------------------------------
    static class Singleton {
        private Singleton() {
        }

        private static class Holder {
            static final Singleton INSTANCE = new Singleton();
        }

        static Singleton getInstance() {
            return Holder.INSTANCE;
        }
    }

    // ---------------------------------------------------------------------
    // Q59. Producer and Consumer
    // Question: Two threads share data: one produces items and the other consumes them.
    //           Implement this safely.
    // Example : count = 5 -> consumer total is 15
    // Idea    : Use a BlockingQueue. put() waits when the queue is full and take()
    //           waits when it is empty, so no wait/notify code is needed.
    // Interviewer may ask: "Without BlockingQueue?"
    //   -> synchronized with wait() and notifyAll() inside a while loop.
    // ---------------------------------------------------------------------
    static int producerConsumer(int count) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= count; i++) {
                    queue.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        producer.start();
        int sum = 0;
        try {
            for (int i = 0; i < count; i++) {
                sum += queue.take();                 // this thread is the consumer
            }
            producer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return sum;
    }

    // ---------------------------------------------------------------------
    // Q60. Print Odd and Even Numbers Using Two Threads
    // Question: Using two threads, one printing odd and one printing even numbers, print
    //           1 to n in the correct order.
    // Example : n = 6 -> 1 2 3 4 5 6
    // Idea    : Two semaphores act as turns. Each thread waits for its turn, prints,
    //           then gives the turn to the other thread.
    // Interviewer may ask: "Without semaphores?"
    //   -> Use a shared lock with wait() and notify().
    // ---------------------------------------------------------------------
    static String printOddEven(int n) {
        StringBuilder output = new StringBuilder();
        Semaphore oddTurn = new Semaphore(1);        // odd goes first
        Semaphore evenTurn = new Semaphore(0);
        Thread odd = new Thread(() -> printTurns(1, n, oddTurn, evenTurn, output));
        Thread even = new Thread(() -> printTurns(2, n, evenTurn, oddTurn, output));
        odd.start();
        even.start();
        try {
            odd.join();
            even.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return output.toString().trim();
    }

    private static void printTurns(int start, int n, Semaphore mine, Semaphore other,
                                   StringBuilder output) {
        for (int number = start; number <= n; number += 2) {
            mine.acquireUninterruptibly();           // wait for my turn
            output.append(number).append(' ');
            other.release();                         // hand over the turn
        }
    }

    // ---------------------------------------------------------------------
    // Q61. Can Place Flowers
    // Question: You have a flowerbed where 1 means planted and 0 means empty. No two
    //           flowers may be adjacent. Return whether n new flowers can be planted.
    // Example : {1,0,0,0,1}, n = 1 -> true,  n = 2 -> false
    // Idea    : Plant in every empty spot whose left and right are also empty.
    //           Planting as early as possible never reduces the total.
    // Time    : O(n)   Space : O(n) (we copy, so the input is not changed)
    // Interviewer may ask: "What about the first and last spot?"
    //   -> There is no neighbour outside the bed, so treat it as empty.
    // ---------------------------------------------------------------------
    static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int[] bed = flowerbed.clone();
        int planted = 0;
        for (int i = 0; i < bed.length; i++) {
            boolean leftEmpty = (i == 0) || bed[i - 1] == 0;
            boolean rightEmpty = (i == bed.length - 1) || bed[i + 1] == 0;
            if (bed[i] == 0 && leftEmpty && rightEmpty) {
                bed[i] = 1;                          // plant here
                planted++;
            }
        }
        return planted >= n;
    }

    // ---------------------------------------------------------------------
    // Q62. Cheapest Flight With At Most K Stops
    // Question: There are several cities connected by one-way flights with prices. Find
    //           the cheapest fare from source to destination using at most k stops, or
    //           -1.
    // Example : 0->1 (100), 1->2 (100), 0->2 (500)
    //           from 0 to 2: k = 1 -> 200,  k = 0 -> 500
    // Idea    : Bellman-Ford. At most k stops means at most k + 1 flights, so
    //           improve the prices k + 1 times. Each round reads last round's
    //           copy, so one round can add only one flight.
    // Time    : O(k x flights)   Space : O(cities)
    // Interviewer may ask: "Why not plain Dijkstra?"
    //   -> It keeps only the cheapest way to a city, which may use too many stops.
    // ---------------------------------------------------------------------
    static int cheapestFlight(int cities, int[][] flights, int source, int destination, int k) {
        int[] cost = new int[cities];
        Arrays.fill(cost, Integer.MAX_VALUE);        // MAX_VALUE = not reached yet
        cost[source] = 0;
        for (int round = 0; round <= k; round++) {
            int[] next = cost.clone();
            for (int[] flight : flights) {
                int from = flight[0], to = flight[1], price = flight[2];
                if (cost[from] != Integer.MAX_VALUE) {
                    next[to] = Math.min(next[to], cost[from] + price);
                }
            }
            cost = next;
        }
        return cost[destination] == Integer.MAX_VALUE ? -1 : cost[destination];
    }

    // =====================================================================
    // PART 2 : STREAM API (Java 8)
    // =====================================================================
    //
    // WHAT IS A STREAM? (say this in the interview)
    //   A stream is a pipeline to process data from a collection:
    //       source  ->  intermediate steps  ->  terminal step
    //       list        filter, map, sorted     collect, count, forEach
    //   - Intermediate steps are LAZY: nothing runs until the terminal step.
    //   - A stream can be used only ONCE.
    //   - A stream does NOT change the original list.
    //
    // Most used methods:
    //   filter(x -> condition)   keep only matching items
    //   map(x -> something)      change each item into something else
    //   sorted()                 sort
    //   distinct()               remove duplicates
    //   limit(n) / skip(n)       take first n / skip first n
    //   collect(...)             put the result into a List / Set / Map
    //   count(), sum(), max()    give a single result
    //
    // Employee class used in the examples below.
    // ---------------------------------------------------------------------

    static class Employee {
        private final String name;
        private final String department;
        private final double salary;
        private final int age;

        Employee(String name, String department, double salary, int age) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.age = age;
        }

        String getName() { return name; }
        String getDepartment() { return department; }
        double getSalary() { return salary; }
        int getAge() { return age; }

        @Override
        public String toString() {
            return name + "(" + department + ", " + salary + ")";
        }
    }

    static void streamExamples() {
        List<Employee> employees = Arrays.asList(
                new Employee("Amit", "IT", 90000, 32),
                new Employee("Neha", "IT", 120000, 38),
                new Employee("Ravi", "HR", 50000, 29),
                new Employee("Sara", "HR", 65000, 35),
                new Employee("John", "Finance", 80000, 41),
                new Employee("Priya", "Finance", 80000, 27));

        List<Integer> numbers = Arrays.asList(5, 3, 8, 3, 9, 1, 5, 7, 2, 8);

        // S1. Names of employees with salary above 75000
        //     Question: You have a list of employees. Return the names of those whose
        //               salary is above 75,000.
        //     Example : Result: [Amit, Neha, John, Priya]
        //     filter = keep matching, map = take only the name.
        //     Interviewer may ask: "Does filter or map come first?"
        //       -> filter, because after map the salary is gone.
        List<String> richNames = employees.stream()
                .filter(e -> e.getSalary() > 75000)
                .map(e -> e.getName())
                .collect(Collectors.toList());
        print("S1  salary > 75000", richNames);

        // S2. Square of every number, then sum
        //     Question: Given a list of integers, square each number and return the total
        //               of the squares.
        //     Example : [1,2,3] -> 14
        //     Interviewer: "What is the difference between map and forEach?"
        //     map returns a new stream; forEach is a final step that returns nothing.
        int sumOfSquares = numbers.stream()
                .map(n -> n * n)
                .mapToInt(n -> n)
                .sum();
        print("S2  sum of squares", sumOfSquares);

        // S3. Only even numbers, sorted, no duplicates
        //     Question: From a list with repeated values, return only the even numbers,
        //               each once, in ascending order.
        //     Example : [8,2,8,5] -> [2,8]
        //     Interviewer may ask: "Why distinct before sorted?"
        //       -> Fewer items need sorting.
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        print("S3  even, distinct, sorted", evens);

        // S4. Maximum, minimum, count, average
        //     Question: Find the largest value, smallest value, number of elements and
        //               average of a list of integers.
        //     Example : [2,4,6] -> max 6, min 2, count 3, avg 4.0
        //     Interviewer may ask: "All in one pass?"
        //       -> summaryStatistics().
        print("S4  max", numbers.stream().max(Integer::compare).get());
        print("S4  min", numbers.stream().min(Integer::compare).get());
        print("S4  count", numbers.stream().count());
        print("S4  average", numbers.stream().mapToInt(n -> n).average().getAsDouble());

        // S5. Group employees by department
        //     Question: Group all employees by the department they work in.
        //     Example : {IT=[...], HR=[...], Finance=[...]}
        //     groupingBy gives a Map<department, list of employees>.
        //     Interviewer may ask: "SQL equivalent?"
        //       -> GROUP BY department.
        Map<String, List<Employee>> byDepartment = employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment()));
        print("S5  group by department", byDepartment);

        // S6. Count of employees in each department
        //     Question: Count how many employees work in each department.
        //     Example : {Finance=2, HR=2, IT=2}
        //     Interviewer may ask: "Why Long values?"
        //       -> counting() returns Long.
        Map<String, Long> countByDepartment = employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.counting()));
        print("S6  count per department", countByDepartment);

        // S7. Average salary of each department
        //     Question: Find the average salary paid in each department.
        //     Example : IT: (90000 + 120000) / 2 = 105000
        //     Interviewer may ask: "What is the second argument of groupingBy?"
        //       -> The downstream collector.
        Map<String, Double> avgSalary = employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(),
                        Collectors.averagingDouble(e -> e.getSalary())));
        print("S7  average salary", avgSalary);

        // S8. Highest salary in the company (very common)
        //     Question: Find the employee who earns the highest salary in the company.
        //     Example : Result: Neha
        //     Interviewer may ask: "Why Optional?"
        //       -> The stream could be empty.
        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(e -> e.getSalary()))
                .get();
        print("S8  highest paid", highest);

        // S9. SECOND highest salary (very common)
        //     Question: Find the second highest salary. A salary shared by two people
        //               counts only once.
        //     Example : 120000, 90000, ... -> 90000
        //     Steps: take salaries -> remove duplicates -> sort high to low
        //            -> skip the first -> take the next one.
        //     Interviewer may ask: "Why distinct()?"
        //       -> A repeated top salary would be returned again.
        double secondHighest = employees.stream()
                .map(e -> e.getSalary())
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        print("S9  second highest salary", secondHighest);

        // S10. Sort employees by salary, high to low
        //     Question: Sort all employees by salary from highest to lowest.
        //     Example : Neha comes first, Ravi last
        //     Interviewer may ask: "Why write (Employee e)?"
        //       -> Java cannot infer the type before reversed().
        List<Employee> sortedBySalary = employees.stream()
                .sorted(Comparator.comparingDouble((Employee e) -> e.getSalary()).reversed())
                .collect(Collectors.toList());
        print("S10 sorted by salary desc", sortedBySalary);

        // S11. Split into two groups: age above 30 and not above 30
        //     Question: Split employees into two groups: older than 30, and 30 or
        //               younger.
        //     Example : {true=[...], false=[...]}
        //      partitioningBy always gives exactly two groups: true and false.
        //     Interviewer may ask: "groupingBy vs partitioningBy?"
        //       -> partitioningBy always has both keys.
        Map<Boolean, List<Employee>> partition = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getAge() > 30));
        print("S11 age > 30", partition.get(true));
        print("S11 age <= 30", partition.get(false));

        // S12. Join names into one string
        //     Question: Produce one string with all employee names separated by commas.
        //     Example : "Amit, Neha, Ravi"
        //     Interviewer may ask: "Why not + in a loop?"
        //       -> It creates a new String each time.
        String allNames = employees.stream()
                .map(e -> e.getName())
                .collect(Collectors.joining(", "));
        print("S12 joined names", allNames);

        // S13. Find duplicate numbers in a list
        //     Question: Find all numbers that occur more than once in a list, listing
        //               each only once.
        //     Example : [5,3,5,3,9] -> [3,5]
        //      Count each number; keep those that appear more than once.
        //     Interviewer may ask: "Another way?"
        //       -> Set.add() returning false, but avoid it in parallel.
        Map<Integer, Long> numberCount = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        List<Integer> duplicates = numberCount.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
        print("S13 duplicates", duplicates);

        // S14. Character frequency of a string
        //     Question: Count the occurrences of every character in a word, keeping
        //               first-seen order.
        //     Example : "aab" -> {a=2, b=1}
        //      chars() gives int codes; mapToObj changes them back to Character.
        //     Interviewer may ask: "What does chars() return?"
        //       -> An IntStream, so cast to char.
        Map<Character, Long> letterCount = "programming".chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        print("S14 letter count", letterCount);

        // S15. First non-repeating character using streams
        //     Question: Find the first character that occurs exactly once in a string.
        //     Example : "programming" -> p
        //     Interviewer may ask: "Why LinkedHashMap?"
        //       -> It keeps the order of first appearance.
        Character firstUnique = letterCount.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> entry.getKey())
                .findFirst()
                .get();
        print("S15 first non-repeating", firstUnique);

        // S16. Flatten a list of lists into one list
        //     Question: Convert a list of lists into a single flat list.
        //     Example : [[1,2],[3]] -> [1,2,3]
        //      map would give a stream of lists. flatMap opens each list.
        //     Interviewer may ask: "map vs flatMap?"
        //       -> map is one to one, flatMap one to many.
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5));
        List<Integer> flat = listOfLists.stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());
        print("S16 flatMap", flat);

        // S17. Check conditions on all items
        //     Question: Check whether any employee earns over 100,000, whether all earn
        //               over 40,000, and that none is under 20.
        //     Example : All three are true
        //     Interviewer may ask: "Do they read the whole stream?"
        //       -> No, they short-circuit.
        print("S17 anyMatch salary > 100000", employees.stream().anyMatch(e -> e.getSalary() > 100000));
        print("S17 allMatch salary > 40000", employees.stream().allMatch(e -> e.getSalary() > 40000));
        print("S17 noneMatch age < 20", employees.stream().noneMatch(e -> e.getAge() < 20));

        // S18. Convert list to map (name -> salary)
        //     Question: Convert a list of employees into a map of name to salary.
        //     Example : {Amit=90000.0, ...}
        //      If two keys are the same, toMap throws IllegalStateException
        //      unless you give a "merge" rule as a third argument.
        //     Interviewer may ask: "Duplicate names?"
        //       -> IllegalStateException unless a merge function is given.
        Map<String, Double> nameToSalary = employees.stream()
                .collect(Collectors.toMap(e -> e.getName(), e -> e.getSalary()));
        print("S18 name -> salary", nameToSalary);

        // S19. Top 3 highest paid employees
        //     Question: Return the three highest paid employees, highest first.
        //     Example : [Neha, Amit, ...]
        //     Interviewer may ask: "Fewer than three?"
        //       -> limit() returns what exists.
        List<Employee> top3 = employees.stream()
                .sorted(Comparator.comparingDouble((Employee e) -> e.getSalary()).reversed())
                .limit(3)
                .collect(Collectors.toList());
        print("S19 top 3", top3);

        // S20. Palindrome, factorial, prime using streams
        //     Question: Using Java 8 features, check a palindrome, compute a factorial
        //               and test a number for being prime.
        //     Example : madam -> true, 5! = 120, 29 -> true
        //     Interviewer may ask: "What is the reduce identity for multiply?"
        //       -> 1.
        String word = "madam";
        boolean isPal = word.equals(new StringBuilder(word).reverse().toString());
        print("S20 palindrome(madam)", isPal);

        int factorial5 = IntStream.rangeClosed(1, 5).reduce(1, (a, b) -> a * b);
        print("S20 factorial(5)", factorial5);

        int candidate = 29;
        boolean prime = candidate > 1
                && IntStream.rangeClosed(2, (int) Math.sqrt(candidate)).noneMatch(i -> candidate % i == 0);
        print("S20 isPrime(29)", prime);

        // S21. Word count in a sentence
        //     Question: Given a sentence, count how many times each word appears.
        //     Example : "a b a" -> {a=2, b=1}
        //     Interviewer may ask: "Ignore case?"
        //       -> Lower case the sentence first.
        String sentence = "java is fun and java is powerful";
        Map<String, Long> wordCount = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        print("S21 word count", wordCount);

        // S22. Highest paid employee in EACH department
        //     Question: For each department, find its highest paid employee.
        //     Example : IT -> Neha
        //      maxBy gives an Optional because a group could be empty in theory.
        //     Interviewer may ask: "Can Optional be avoided?"
        //       -> toMap with BinaryOperator.maxBy.
        Map<String, Optional<Employee>> topPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        topPerDepartment.forEach((dept, emp) -> print("S22 top in " + dept, emp.get().getName()));

        // S23. Nth highest salary (here N = 3). Same idea as S9, but skip(N - 1).
        //     Question: Write a pipeline that gives the Nth highest salary, for example
        //               the 3rd.
        //     Example : N = 3 -> 80000
        //     Interviewer may ask: "N too large?"
        //       -> findFirst() is empty and get() throws.
        int rank = 3;
        double nthSalary = employees.stream()
                .map(e -> e.getSalary())
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(rank - 1)
                .findFirst()
                .get();
        print("S23 3rd highest salary", nthSalary);

        // S24. Total salary of each department
        //     Question: Find the total salary paid in each department.
        //     Example : IT: 90000 + 120000 = 210000
        //     Interviewer may ask: "Other collector?"
        //       -> toMap with Double::sum.
        Map<String, Double> totalPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)));
        print("S24 total salary per dept", totalPerDepartment);

        // S25. Sort by department (A-Z), and inside a department by salary (high to low)
        //     Question: Sort employees by department name, and within a department by
        //               salary from high to low.
        //     Example : Finance, then HR, then IT
        //     Interviewer may ask: "Why not reversed() at the end?"
        //       -> It would also reverse the departments.
        List<Employee> twoLevelSort = employees.stream()
                .sorted(Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Employee::getSalary, Comparator.reverseOrder()))
                .collect(Collectors.toList());
        print("S25 dept asc, salary desc", twoLevelSort);

        // S26. Min, max, sum, average, count in ONE call
        //     Question: Get the minimum, maximum, sum, average and count of a list of
        //               numbers in one operation.
        //     Example : [1,2,3] -> min 1, max 3, sum 6
        //     Interviewer may ask: "Empty stream?"
        //       -> min is Integer.MAX_VALUE.
        IntSummaryStatistics stats = numbers.stream().mapToInt(n -> n).summaryStatistics();
        print("S26 statistics", stats);

        // S27. Names of employees in each department
        //     Question: List the employee names under each department.
        //     Example : {HR=[Ravi, Sara], ...}
        //      mapping = "after grouping, change each employee into just the name".
        //     Interviewer may ask: "What does mapping() do?"
        //       -> Transforms items before collecting.
        Map<String, List<String>> namesPerDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList())));
        print("S27 names per dept", namesPerDepartment);

        // S28. String list practice
        //     Question: Given a list of fruit names: list them without repeats sorted by
        //               length, upper case them, and find the longest.
        //     Example : longest of apple, banana, date -> banana
        //     Interviewer may ask: "Sort rule for equal length?"
        //       -> thenComparing natural order.
        List<String> fruits = Arrays.asList("banana", "apple", "cherry", "apple", "date");
        print("S28 unique, short first", fruits.stream()
                .distinct()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList()));
        print("S28 upper case", fruits.stream().map(String::toUpperCase).collect(Collectors.toList()));
        print("S28 longest fruit", fruits.stream().max(Comparator.comparingInt(String::length)).get());

        // S29. Numbers that start with digit 1 (convert to String first)
        //     Question: Find the numbers in a list whose first digit is 1.
        //     Example : [10,15,8] -> [10,15]
        //     Interviewer may ask: "Why map to String?"
        //       -> To use startsWith().
        List<Integer> mixed = Arrays.asList(10, 15, 8, 49, 25, 98, 32);
        print("S29 start with 1", mixed.stream()
                .map(String::valueOf)
                .filter(s -> s.startsWith("1"))
                .collect(Collectors.toList()));

        // S30. Reverse every word in a sentence (keep word order)
        //     Question: Reverse the letters of each word in a sentence while keeping the
        //               word order.
        //     Example : "java is" -> "avaj si"
        //     Interviewer may ask: "Reverse the word order instead?"
        //       -> Collect to a list and call Collections.reverse.
        print("S30 reverse each word", Arrays.stream(sentence.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" ")));

        // S31. Generate a sequence: 1, 2, 4, 8 ... (iterate needs limit, or it runs forever)
        //     Question: Generate the first 8 powers of two using a stream.
        //     Example : 1, 2, 4 ... 128
        //     Interviewer may ask: "Without limit()?"
        //       -> The stream never ends.
        print("S31 powers of 2", Stream.iterate(1, x -> x * 2).limit(8).collect(Collectors.toList()));

        // S32. Total of all salaries, and a parallel sum
        //     Question: Add up all salaries, and calculate the sum of 1 to 1000 using a
        //               parallel stream.
        //     Example : Sum of 1..1000 = 500500
        //      mapToDouble avoids boxing, so it is faster than map + reduce.
        //     Interviewer may ask: "When to avoid parallel?"
        //       -> Small data, blocking calls or shared state.
        print("S32 total salary", employees.stream().mapToDouble(Employee::getSalary).sum());
        print("S32 parallel sum 1..1000", IntStream.rangeClosed(1, 1000).parallel().sum());

        // S33. peek() is only for debugging - it shows the pipeline is LAZY and runs
        //     Question: Demonstrate that streams are lazy and process one element through
        //               all steps at a time.
        //     Example : Output alternates between the two peek messages
        //      one element at a time through all steps.
        //     Interviewer may ask: "What triggers execution?"
        //       -> The terminal operation.
        List<Integer> lazyDemo = Arrays.asList(1, 2, 3, 4);
        lazyDemo.stream()
                .peek(x -> System.out.println("S33 before filter: " + x))
                .filter(x -> x % 2 == 0)
                .peek(x -> System.out.println("S33 after filter : " + x))
                .collect(Collectors.toList());

        // S34. Youngest and oldest employee
        //     Question: Find the youngest and the oldest employee.
        //     Example : Priya and John
        //     Interviewer may ask: "Which method compares ages?"
        //       -> Comparator.comparingInt.
        print("S34 youngest", employees.stream().min(Comparator.comparingInt(Employee::getAge)).get().getName());
        print("S34 oldest", employees.stream().max(Comparator.comparingInt(Employee::getAge)).get().getName());

        // S35. Department with the highest average salary
        //     Question: Which department has the highest average salary?
        //     Example : Result: IT
        //     First build department -> average, then take the biggest entry.
        //     Interviewer may ask: "How many passes?"
        //       -> One to build the map, one over its entries.
        String bestPaidDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
        print("S35 best paid department", bestPaidDepartment);

        // S36. Give a 10% raise without changing the originals
        //     Question: Show each employee's salary after a 10 percent raise without
        //               modifying the Employee objects.
        //     Example : Amit=99000
        //     A good stream does not modify the source, so we only build new text.
        //     Interviewer may ask: "Why not a setter in forEach?"
        //       -> It changes the source data.
        print("S36 after raise", employees.stream()
                .map(e -> e.getName() + "=" + Math.round(e.getSalary() * 1.10))
                .collect(Collectors.toList()));

        // S37. Group into a sorted map
        //     Question: Group employee names by salary, with the salaries in ascending
        //               order.
        //     Example : {50000.0=[Ravi], ...}
        //     TreeMap::new keeps the keys sorted.
        //     Interviewer may ask: "Why TreeMap::new?"
        //       -> It keeps keys sorted.
        print("S37 names by salary", employees.stream()
                .collect(Collectors.groupingBy(Employee::getSalary, TreeMap::new,
                        Collectors.mapping(Employee::getName, Collectors.toList()))));

        // S38. First repeated character
        //     Question: Find the first character in a string that is seen for a second
        //               time.
        //     Example : "programming" -> r
        //     add() returns false for a repeat. This uses outside state, so it
        //     must NOT be run as a parallel stream.
        //     Interviewer may ask: "Safe in parallel?"
        //       -> No, it relies on outside state.
        Set<Character> seenLetters = new HashSet<>();
        print("S38 first repeated", "programming".chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !seenLetters.add(c))
                .findFirst()
                .get());

        // S39. Group anagrams with streams
        //     Question: Group words that are anagrams of each other using streams.
        //     Example : eat, tea, ate form one group
        //     Interviewer may ask: "What is the key?"
        //       -> The sorted letters.
        print("S39 anagrams", Stream.of("eat", "tea", "tan", "ate", "nat", "bat")
                .collect(Collectors.groupingBy(w -> w.chars().sorted()
                                .mapToObj(c -> String.valueOf((char) c))
                                .collect(Collectors.joining()),
                        LinkedHashMap::new, Collectors.toList()))
                .values());

        // S40. Merge two lists
        //     Question: Merge two lists, remove duplicates and sort the result.
        //     Example : [5,1,3] + [4,3] -> [1,3,4,5]
        //     Interviewer may ask: "Does concat remove duplicates?"
        //       -> No, distinct() does.
        print("S40 merged", Stream.concat(Stream.of(5, 1, 3), Stream.of(4, 3, 2))
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // S41. Sum of digits
        //     Question: Add up the digits of a number using a stream.
        //     Example : 987 -> 24
        //     Each char is '0'..'9', so subtracting '0' gives the digit.
        //     Interviewer may ask: "Why subtract '0'?"
        //       -> To turn a character code into its digit.
        print("S41 sum of digits", String.valueOf(987654).chars().map(c -> c - '0').sum());

        // S42. Fibonacci with a stream
        //     Question: Generate the first 10 Fibonacci numbers using Stream.iterate.
        //     Example : 0 1 1 2 3 ... 34
        //     Carry a pair {current, next} and keep only the first value.
        //     Interviewer may ask: "Why a two element array?"
        //       -> To carry the current and next values.
        print("S42 fibonacci", Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(10)
                .map(f -> f[0])
                .collect(Collectors.toList()));

        // S43. Word count that keeps the word order
        //     Question: Count the words of a sentence and keep the order in which they
        //               first appear.
        //     Example : "b a b" -> {b=2, a=1}
        //     toMap needs a merge rule for repeated keys, and a map type.
        //     Interviewer may ask: "What are the toMap arguments?"
        //       -> Key, value, merge rule, map type.
        print("S43 ordered word count", Arrays.stream(sentence.split(" "))
                .collect(Collectors.toMap(Function.identity(), w -> 1, Integer::sum, LinkedHashMap::new)));

        // S44. Second highest paid in each department
        //     Question: Find the second highest salary inside each department.
        //     Example : HR -> 50000
        //     collectingAndThen = group first, then process each group's list.
        //     Finance is empty here: both people there earn the same salary.
        //     Interviewer may ask: "What if both salaries are equal?"
        //       -> The result is empty.
        print("S44 second highest per dept", employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.toList(), list -> list.stream()
                                .map(Employee::getSalary)
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip(1)
                                .findFirst()))));

        // S45. Departments that have a senior employee
        //     Question: List the departments that have at least one employee older than
        //               35.
        //     Example : Result: [IT, Finance]
        //     Interviewer may ask: "Why distinct()?"
        //       -> A department could appear twice.
        print("S45 has someone over 35", employees.stream()
                .filter(e -> e.getAge() > 35)
                .map(Employee::getDepartment)
                .distinct()
                .collect(Collectors.toList()));
    }

    // =====================================================================
    // PART 3 : Theory questions interviewers ask along with the code
    // =====================================================================
    //
    // Q: Collection vs Stream?
    // A: Collection STORES data. Stream PROCESSES data and stores nothing.
    //
    // Q: map vs flatMap?
    // A: map changes one item into one item. flatMap changes one item into many
    //    items and joins them into a single stream.
    //
    // Q: Intermediate vs terminal operations?
    // A: Intermediate (filter, map, sorted) return another stream and are lazy.
    //    Terminal (collect, count, forEach) give the result and start the work.
    //
    // Q: groupingBy vs partitioningBy?
    // A: groupingBy can make many groups. partitioningBy makes exactly two
    //    (true and false).
    //
    // Q: Can you reuse a stream?
    // A: No. After a terminal operation it is closed. Reuse throws
    //    IllegalStateException. Create a new stream from the list.
    //
    // Q: What is parallelStream()?
    // A: Splits the work across CPU cores. Good for big, independent
    //    calculations. Not good for small lists or code that changes shared data.
    //
    // Q: findFirst vs findAny?
    // A: Same result in a normal stream. findAny can be faster in a parallel
    //    stream because it does not care about order.
    //
    // Q: What is Optional?
    // A: A box that may or may not hold a value. It avoids NullPointerException.
    //    Use orElse(), ifPresent(), map() instead of calling get() blindly.
    //
    // Q: How does HashMap work inside?
    // A: hashCode() picks a bucket, equals() finds the key in that bucket. Since
    //    Java 8 a very crowded bucket turns from a linked list into a tree.
    //
    // Q: Why must equals() and hashCode() be overridden together?
    // A: Equal objects must give the same hashCode, or HashMap and HashSet will
    //    look in the wrong bucket and treat them as different.
    //
    // Q: ArrayList vs LinkedList?
    // A: ArrayList gives fast access by index. LinkedList is cheap to add or
    //    remove at the ends but slow to reach the middle.
    //
    // Q: HashMap vs ConcurrentHashMap?
    // A: HashMap is not thread-safe. ConcurrentHashMap is, and locks only a small
    //    part of the table while writing.
    //
    // Q: What does volatile do?
    // A: Makes a change by one thread visible to others. It does NOT make
    //    count++ safe; use AtomicInteger or synchronized for that.
    //
    // Q: What is a functional interface?
    // A: An interface with exactly one abstract method, so a lambda can be used.
    //    Examples: Predicate, Function, Consumer, Supplier.

    // =====================================================================
    // RUNNER - prints the answer for every question
    // =====================================================================

    private static void print(String label, Object value) {
        System.out.println(label + " => " + value);
    }

    public static void main(String[] args) {
        System.out.println("========== PART 1 : DSA ==========");
        print("Q1  reverse(hello)", reverseString("hello"));                       // olleh
        print("Q2  palindrome(racecar)", isPalindrome("racecar"));                 // true
        print("Q3  isPrime(17)", isPrime(17));                                     // true
        print("Q4  fibonacci(10)", fibonacci(10));                                 // 0 1 1 2 3 5 8 13 21 34
        print("Q5  factorial(5)", factorial(5));                                   // 120
        print("Q6  secondLargest", secondLargest(new int[]{10, 5, 8, 20, 15}));    // 15
        print("Q7  removeDuplicates", Arrays.toString(removeDuplicates(new int[]{1, 2, 2, 3, 4, 4, 5})));
        print("Q8  twoSum", Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));  // [0, 1]
        print("Q9  anagram(listen, silent)", isAnagram("listen", "silent"));       // true
        print("Q10 charFrequency(hello)", charFrequency("hello"));                 // {h=1, e=1, l=2, o=1}

        int[] colors = {2, 0, 1, 2, 0, 1};
        sortZeroOneTwo(colors);
        print("Q11 sort 0/1/2", Arrays.toString(colors));                          // [0, 0, 1, 1, 2, 2]

        print("Q12 missingNumber", missingNumber(new int[]{1, 2, 4, 5}, 5));       // 3
        print("Q13 maxSubarraySum", maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        print("Q14 valid ()[]{}", isValidParentheses("()[]{}"));                   // true
        print("Q14 valid (]", isValidParentheses("(]"));                           // false
        print("Q15 merge sorted", Arrays.toString(mergeSortedArrays(new int[]{1, 3, 5}, new int[]{2, 4, 6})));
        print("Q16 firstNonRepeating(swiss)", firstNonRepeating("swiss"));          // w
        print("Q17 gcd / lcm (12, 18)", gcd(12, 18) + " / " + lcm(12, 18));        // 6 / 36
        print("Q18 armstrong(153)", isArmstrong(153));                             // true

        int[] withZeros = {0, 1, 0, 3, 12};
        moveZerosToEnd(withZeros);
        print("Q19 moveZeros", Arrays.toString(withZeros));                        // [1, 3, 12, 0, 0]

        print("Q20 reverseWords", reverseWords("I love Java"));                    // Java love I
        print("Q21 majority", majorityElement(new int[]{2, 2, 1, 1, 2, 2, 3}));     // 2
        print("Q22 climbStairs(5)", climbStairs(5));                               // 8
        print("Q23 longestUniqueSubstring(abcabcbb)", longestUniqueSubstring("abcabcbb")); // 3
        print("Q24 binarySearch(7)", binarySearch(new int[]{1, 3, 5, 7, 9}, 7));    // 3
        print("Q25 reverse/sum/palindrome(121)",
                reverseNumber(1234) + " / " + sumOfDigits(1234) + " / " + isPalindromeNumber(121)); // 4321 / 10 / true
        print("Q26 vowels, consonants", Arrays.toString(countVowelsAndConsonants("Hello World"))); // [3, 7]
        print("Q27 rotateRight(3)", Arrays.toString(rotateRight(new int[]{1, 2, 3, 4, 5, 6, 7}, 3))); // [5,6,7,1,2,3,4]
        print("Q28 leaders", leaders(new int[]{16, 17, 4, 3, 5, 2}));                // [17, 5, 2]

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        print("Q29 linked list before", listToString(head));                         // 1 -> 2 -> 3
        print("Q29 linked list after ", listToString(reverseLinkedList(head)));      // 3 -> 2 -> 1

        int[] toSort = {5, 2, 9, 1};
        bubbleSort(toSort);
        print("Q30 bubbleSort", Arrays.toString(toSort));                            // [1, 2, 5, 9]
        print("Q31 common", commonElements(new int[]{1, 2, 3, 4}, new int[]{3, 4, 5, 6})); // [3, 4]
        print("Q32 duplicates", findDuplicates(new int[]{4, 3, 2, 4, 3, 5}));         // [4, 3]
        print("Q33 compress(aaabbc)", compressString("aaabbc"));                      // a3b2c1
        print("Q34 commonPrefix", longestCommonPrefix(new String[]{"flower", "flow", "flight"})); // fl

        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);                  // 1 is now the most recently used
        cache.put(3, "C");             // cache is full, so 2 (least recently used) is removed
        print("Q35 LRU cache", cache);                                               // {1=A, 3=C}

        print("Q36 groupAnagrams", groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        System.out.println("Q37 pyramid:");
        printPyramid(3);
        print("Q38 swap(5, 9)", Arrays.toString(swapWithoutTemp(5, 9)));              // [9, 5]
        print("Q39 isRotation(abcd, cdab)", isRotation("abcd", "cdab"));              // true
        print("Q40 transpose", Arrays.deepToString(transpose(new int[][]{{1, 2, 3}, {4, 5, 6}}))); // [[1, 4], [2, 5], [3, 6]]
        print("Q41 maxProfit", maxProfit(new int[]{7, 1, 5, 3, 6, 4}));               // 5
        print("Q42 productExceptSelf", Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4}))); // [24, 12, 8, 6]
        print("Q43 longestConsecutive", longestConsecutive(new int[]{100, 4, 200, 1, 3, 2})); // 4
        print("Q44 mergeIntervals", Arrays.deepToString(
                mergeIntervals(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));     // [[1, 6], [8, 10], [15, 18]]
        print("Q45 trapRainWater", trapRainWater(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
        print("Q46 topKFrequent", topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));      // [1, 2]
        print("Q47 kthLargest", kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));          // 5

        Node loop = buildList(1, 2, 3);
        loop.next.next.next = loop.next;                                              // 3 points back to 2
        print("Q48 hasCycle", hasCycle(loop));                                        // true
        print("Q49 middle of 1..5", middleNode(buildList(1, 2, 3, 4, 5)).value);      // 3
        print("Q50 merged lists", listToString(mergeLists(buildList(1, 3, 5), buildList(2, 4, 6))));

        StackQueue queue = new StackQueue();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        print("Q51 queue remove", queue.remove());                                    // 1
        print("Q52 nextGreater", Arrays.toString(nextGreater(new int[]{4, 5, 2, 25}))); // [5, 25, 25, -1]

        TreeNode root = null;
        for (int value : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            root = insert(root, value);
        }
        List<Integer> inorderValues = new ArrayList<>();
        inorder(root, inorderValues);
        print("Q53 inorder", inorderValues);                                          // sorted
        print("Q53 level order", levelOrder(root));                                   // [[50], [30, 70], [20, 40, 60, 80]]
        print("Q54 height", height(root));                                            // 3
        print("Q54 isBst", isBst(root, Long.MIN_VALUE, Long.MAX_VALUE));              // true
        print("Q55 searchRotated(0)", searchRotated(new int[]{4, 5, 6, 7, 0, 1, 2}, 0)); // 4
        print("Q56 subarrays with sum 2", countSubarraysWithSum(new int[]{1, 1, 1}, 2)); // 2
        print("Q57 coinChange(11)", coinChange(new int[]{1, 2, 5}, 11));              // 3
        print("Q58 same singleton", Singleton.getInstance() == Singleton.getInstance()); // true
        print("Q59 producer/consumer sum 1..5", producerConsumer(5));                 // 15
        print("Q60 odd/even", printOddEven(6));                                       // 1 2 3 4 5 6
        print("Q61 canPlaceFlowers(1)", canPlaceFlowers(new int[]{1, 0, 0, 0, 1}, 1)); // true
        print("Q61 canPlaceFlowers(2)", canPlaceFlowers(new int[]{1, 0, 0, 0, 1}, 2)); // false
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        print("Q62 cheapestFlight k=1", cheapestFlight(3, flights, 0, 2, 1));          // 200
        print("Q62 cheapestFlight k=0", cheapestFlight(3, flights, 0, 2, 0));          // 500

        System.out.println();
        System.out.println("========== PART 2 : STREAM API ==========");
        streamExamples();
    }
}
