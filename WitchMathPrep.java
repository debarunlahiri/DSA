import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * MATHEMATICAL CODING QUESTIONS IN JAVA - interview preparation
 * (Wipro, Infosys, TCS, Cognizant, HCL and similar).
 *
 * Every question has:
 *   Question  : worded the way an interviewer asks it
 *   Example   : input and expected result
 *   Idea      : the maths behind it
 *   Follow-up : the next thing the interviewer may ask, with a short answer
 *
 * SECTION A : Digit problems        Q1  - Q10
 * SECTION B : Prime and factors     Q11 - Q20
 * SECTION C : Series and counting   Q21 - Q28
 * SECTION D : Numbers and bits      Q29 - Q40
 * SECTION E : Arithmetic, modular   Q41 - Q50
 * SECTION F : Matrices, geometry    Q51 - Q58
 * SECTION G : Conversions, random   Q59 - Q64
 *
 * Inputs are assumed to be valid and non-negative unless a question says
 * otherwise. Works on Java 8 or newer.
 *
 * Run:  javac WitchMathPrep.java && java WitchMathPrep
 */
public class WitchMathPrep {

    // =====================================================================
    // SECTION A : Digit problems
    // number % 10 gives the last digit, number / 10 removes it.
    // =====================================================================

    // Q1. Question: Reverse the digits of an integer, including negative ones.
    //               Return 0 if the reversed value does not fit in an int.
    //   Example  : -123 -> -321
    //   Idea     : Build the result digit by digit in a long, then check range.
    //   Follow-up: Why long? -> The reverse of a valid int can overflow int.
    static int reverseNumber(int number) {
        long reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        boolean fits = reversed >= Integer.MIN_VALUE && reversed <= Integer.MAX_VALUE;
        return fits ? (int) reversed : 0;
    }

    // Q2. Question: Check whether a number reads the same from both ends,
    //               without converting it to a String.
    //   Example  : 121 -> true, -121 -> false
    //   Idea     : Reverse only the second half and compare it with the first.
    //   Follow-up: Why half? -> It can never overflow.
    static boolean isPalindromeNumber(int number) {
        if (number < 0 || (number % 10 == 0 && number != 0)) {
            return false;
        }
        int secondHalf = 0;
        while (number > secondHalf) {
            secondHalf = secondHalf * 10 + number % 10;
            number /= 10;
        }
        return number == secondHalf || number == secondHalf / 10;
    }

    // Q3. Question: Find the sum of the digits of a number.
    //   Example  : 1234 -> 10
    //   Idea     : Add the last digit, then remove it.
    //   Follow-up: Negative input? -> Use Math.abs on each digit.
    static int sumOfDigits(long number) {
        int sum = 0;
        while (number != 0) {
            sum += Math.abs((int) (number % 10));
            number /= 10;
        }
        return sum;
    }

    // Q4. Question: Keep adding the digits until only one digit is left.
    //   Example  : 9875 -> 29 -> 11 -> 2
    //   Idea     : The digital root: 0 for 0, otherwise 1 + (n - 1) % 9.
    //   Follow-up: Complexity? -> O(1) with the formula.
    static int digitalRoot(int number) {
        return number == 0 ? 0 : 1 + (number - 1) % 9;
    }

    // Q5. Question: Count how many digits a number has.
    //   Example  : 90210 -> 5
    //   Idea     : Divide by 10 until nothing is left. 0 has one digit.
    //   Follow-up: Another way? -> (int) Math.log10(n) + 1, for n > 0.
    static int countDigits(long number) {
        int count = 0;
        do {
            count++;
            number /= 10;
        } while (number != 0);
        return count;
    }

    // Q6. Question: Check whether a number is an Armstrong number.
    //   Example  : 153 = 1 + 125 + 27 -> true
    //   Idea     : Sum each digit raised to the number of digits.
    //   Follow-up: Others? -> 370, 371, 407, 1634.
    static boolean isArmstrong(int number) {
        int digits = countDigits(number);
        long total = 0;
        for (int rest = number; rest > 0; rest /= 10) {
            total += (long) Math.pow(rest % 10, digits);
        }
        return total == number;
    }

    // Q7. Question: A strong number equals the sum of the factorials of its
    //               digits. Check a given number.
    //   Example  : 145 = 1! + 4! + 5! -> true
    //   Idea     : Work out the factorial of every digit and add them.
    //   Follow-up: Speed up? -> Store the factorials of 0 to 9 once.
    static boolean isStrongNumber(int number) {
        long total = 0;
        for (int rest = number; rest > 0; rest /= 10) {
            total += factorial(rest % 10);
        }
        return number > 0 && total == number;
    }

    // Q8. Question: A happy number reaches 1 when you repeatedly replace it by
    //               the sum of the squares of its digits. Check a number.
    //   Example  : 19 -> 82 -> 68 -> 100 -> 1 -> true
    //   Idea     : If a value repeats, you are in a loop and will never reach 1.
    //   Follow-up: Without a Set? -> Use slow and fast pointers.
    static boolean isHappyNumber(int number) {
        Set<Integer> seen = new HashSet<>();
        while (number != 1 && seen.add(number)) {
            int sum = 0;
            for (int rest = number; rest > 0; rest /= 10) {
                sum += (rest % 10) * (rest % 10);
            }
            number = sum;
        }
        return number == 1;
    }

    // Q9. Question: A Harshad number is divisible by the sum of its digits.
    //               Check a given positive number.
    //   Example  : 18 -> 18 % 9 == 0 -> true
    //   Idea     : Reuse the digit sum.
    //   Follow-up: And 0? -> Excluded, it would divide by zero.
    static boolean isHarshad(int number) {
        return number > 0 && number % sumOfDigits(number) == 0;
    }

    // Q10. Question: An automorphic number appears at the end of its own square.
    //                Check a given number.
    //   Example  : 25 -> 625 -> true
    //   Idea     : Compare the last digits of the square with the number.
    //   Follow-up: Overflow? -> Square it as a long.
    static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        long divisor = (long) Math.pow(10, countDigits(number));
        return square % divisor == number;
    }

    // =====================================================================
    // SECTION B : Prime numbers and factors
    // =====================================================================

    // Q11. Question: Check whether a number is prime, efficiently.
    //   Example  : 97 -> true, 1 -> false
    //   Idea     : Try divisors only up to the square root.
    //   Follow-up: Faster? -> After 2 and 3, test only 6k - 1 and 6k + 1.
    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    // Q12. Question: Print all prime numbers up to n.
    //   Example  : 30 -> [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
    //   Idea     : Sieve of Eratosthenes: cross out the multiples of each prime.
    //   Follow-up: Why start at i * i? -> Smaller multiples are already crossed.
    static List<Integer> primesUpTo(int n) {
        boolean[] composite = new boolean[n + 1];
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= n; j += i) {
                    composite[(int) j] = true;
                }
            }
        }
        return primes;
    }

    // Q13. Question: Break a number into its prime factors.
    //   Example  : 360 -> [2, 2, 2, 3, 3, 5]
    //   Idea     : Divide by the smallest factor as long as it divides.
    //   Follow-up: What is left at the end? -> If above 1, it is a prime factor.
    static List<Integer> primeFactors(int number) {
        List<Integer> factors = new ArrayList<>();
        for (int factor = 2; factor <= number / factor; factor++) {
            while (number % factor == 0) {
                factors.add(factor);
                number /= factor;
            }
        }
        if (number > 1) {
            factors.add(number);
        }
        return factors;
    }

    // Q14. Question: Find the GCD (HCF) of two numbers.
    //   Example  : 48, 18 -> 6
    //   Idea     : Euclid: gcd(a, b) = gcd(b, a % b).
    //   Follow-up: Complexity? -> O(log of the smaller number).
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // Q15. Question: Find the LCM of two positive numbers.
    //   Example  : 4, 6 -> 12
    //   Idea     : LCM = a / GCD * b.
    //   Follow-up: Why divide first? -> To avoid overflow.
    static long lcm(int a, int b) {
        return (long) (a / gcd(a, b)) * b;
    }

    // Q16. Question: Find the GCD of all the numbers in an array.
    //   Example  : {24, 36, 60} -> 12
    //   Idea     : Fold the array with gcd, starting from 0.
    //   Follow-up: Stop early? -> Yes, once the result is 1.
    static int gcdOfArray(int[] numbers) {
        return Arrays.stream(numbers).reduce(0, WitchMathPrep::gcd);
    }

    // Q17. Question: A perfect number equals the sum of its divisors, excluding
    //                itself. Check a number.
    //   Example  : 28 = 1 + 2 + 4 + 7 + 14 -> true
    //   Idea     : Divisors come in pairs, so loop up to the square root.
    //   Follow-up: Next one? -> 496.
    static boolean isPerfectNumber(int number) {
        if (number < 2) {
            return false;
        }
        long sum = 1;
        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0) {
                sum += i;
                if (i != number / i) {
                    sum += number / i;
                }
            }
        }
        return sum == number;
    }

    // Q18. Question: Count the divisors of a number.
    //   Example  : 36 -> 9
    //   Idea     : Each divisor below the square root has a partner above it.
    //   Follow-up: Which numbers have an odd count? -> Perfect squares.
    static int countDivisors(int number) {
        int count = 0;
        for (int i = 1; i <= number / i; i++) {
            if (number % i == 0) {
                count += (i == number / i) ? 1 : 2;
            }
        }
        return count;
    }

    // Q19. Question: Count the trailing zeros of n! without computing n!.
    //   Example  : 100 -> 24
    //   Idea     : Each zero needs a factor 5: n/5 + n/25 + n/125 ...
    //   Follow-up: Why not count 2s? -> There are always more 2s than 5s.
    static int trailingZerosOfFactorial(int n) {
        int zeros = 0;
        while (n >= 5) {
            n /= 5;
            zeros += n;
        }
        return zeros;
    }

    // Q20. Question: Check whether two numbers are co-prime.
    //   Example  : 8, 15 -> true
    //   Idea     : Co-prime means their GCD is 1.
    //   Follow-up: Must they be prime? -> No, neither 8 nor 15 is.
    static boolean areCoPrime(int a, int b) {
        return gcd(a, b) == 1;
    }

    // =====================================================================
    // SECTION C : Series and counting
    // =====================================================================

    // Q21. Question: Find the factorial of a number up to 20.
    //   Example  : 5 -> 120
    //   Idea     : Multiply 1 to n.
    //   Follow-up: Why only 20? -> 21! overflows a long.
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Q22. Question: Find the factorial of a large number such as 30.
    //   Example  : 30 -> 265252859812191058636308480000000
    //   Idea     : BigInteger has no size limit.
    //   Follow-up: Cost? -> Slower, and every operation creates a new object.
    static BigInteger bigFactorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    // Q23. Question: Find the nth Fibonacci number, with F(0) = 0.
    //   Example  : 10 -> 55
    //   Idea     : Keep the last two values only.
    //   Follow-up: Why not plain recursion? -> It takes exponential time.
    static long fibonacci(int n) {
        long previous = 0;
        long current = 1;
        for (int i = 0; i < n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return previous;
    }

    // Q24. Question: Find the sum of the first n natural numbers in O(1).
    //   Example  : 100 -> 5050
    //   Idea     : n(n + 1) / 2.
    //   Follow-up: Sum of squares? -> n(n + 1)(2n + 1) / 6.
    static long sumOfFirstN(int n) {
        return (long) n * (n + 1) / 2;
    }

    // Q25. Question: Find nCr, the number of ways to choose r items from n.
    //   Example  : 5C2 -> 10
    //   Idea     : Multiply and divide step by step to keep numbers small.
    //   Follow-up: Why is the division exact? -> Each step is itself an nCr.
    static long combinations(int n, int r) {
        r = Math.min(r, n - r);
        long result = 1;
        for (int i = 1; i <= r; i++) {
            result = result * (n - r + i) / i;
        }
        return result;
    }

    // Q26. Question: Print the first n rows of Pascal's triangle.
    //   Example  : 4 -> [1] [1,1] [1,2,1] [1,3,3,1]
    //   Idea     : Each inner value is the sum of the two above it.
    //   Follow-up: Link to nCr? -> Row n, column r is nCr.
    static List<List<Integer>> pascalTriangle(int rows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                boolean edge = j == 0 || j == i;
                row.add(edge ? 1 : triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j));
            }
            triangle.add(row);
        }
        return triangle;
    }

    // Q27. Question: Find the nth Catalan number.
    //   Example  : 4 -> 14
    //   Idea     : next = current * 2(2i + 1) / (i + 2).
    //   Follow-up: Where is it used? -> Valid bracket strings, BST shapes.
    static long catalan(int n) {
        long result = 1;
        for (int i = 0; i < n; i++) {
            result = result * 2 * (2 * i + 1) / (i + 2);
        }
        return result;
    }

    // Q28. Question: Find the missing number in an array holding 0 to n.
    //   Example  : {3, 0, 1} -> 2
    //   Idea     : Expected sum minus actual sum.
    //   Follow-up: Without overflow risk? -> XOR all indexes and values.
    static int missingNumber(int[] numbers) {
        long expected = sumOfFirstN(numbers.length);
        long actual = Arrays.stream(numbers).asLongStream().sum();
        return (int) (expected - actual);
    }

    // =====================================================================
    // SECTION D : Numbers and bits
    // =====================================================================

    // Q29. Question: Compute x raised to the power n faster than n multiplications.
    //   Example  : 2^10 -> 1024.0, 2^-2 -> 0.25
    //   Idea     : Square the base and halve the exponent: O(log n).
    //   Follow-up: Why a long exponent? -> -Integer.MIN_VALUE overflows int.
    static double power(double base, int exponent) {
        long e = Math.abs((long) exponent);
        double result = 1;
        while (e > 0) {
            if ((e & 1) == 1) {
                result *= base;
            }
            base *= base;
            e >>= 1;
        }
        return exponent < 0 ? 1 / result : result;
    }

    // Q30. Question: Find the integer square root without Math.sqrt.
    //   Example  : 17 -> 4
    //   Idea     : Binary search for the largest x with x * x <= n.
    //   Follow-up: Overflow? -> Compare x <= n / x instead of x * x.
    static int integerSquareRoot(int n) {
        int low = 1;
        int high = n;
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (mid <= n / mid) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }

    // Q31. Question: Check whether a number is a power of two.
    //   Example  : 64 -> true, 12 -> false
    //   Idea     : It has exactly one bit set, so n & (n - 1) is 0.
    //   Follow-up: Why n > 0? -> 0 would pass the bit test.
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // Q32. Question: Count the 1 bits in a number.
    //   Example  : 13 (1101) -> 3
    //   Idea     : n & (n - 1) removes the lowest 1 bit.
    //   Follow-up: Built in? -> Integer.bitCount(n).
    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }

    // Q33. Question: Every number in an array appears twice except one. Find it.
    //   Example  : {4, 1, 2, 1, 2} -> 4
    //   Idea     : x ^ x = 0, so pairs cancel out.
    //   Follow-up: Space? -> O(1).
    static int singleNumber(int[] numbers) {
        return Arrays.stream(numbers).reduce(0, (a, b) -> a ^ b);
    }

    // Q34. Question: Swap two numbers without a third variable.
    //   Example  : (5, 9) -> (9, 5)
    //   Idea     : XOR three times.
    //   Follow-up: Real code? -> Use a temporary variable, it is clearer.
    static int[] swap(int a, int b) {
        a ^= b;
        b ^= a;
        a ^= b;
        return new int[]{a, b};
    }

    // Q35. Question: Convert a decimal number to binary without library methods.
    //   Example  : 10 -> "1010"
    //   Idea     : Collect the remainders of division by 2, then reverse.
    //   Follow-up: Built in? -> Integer.toBinaryString(n).
    static String toBinary(int number) {
        StringBuilder bits = new StringBuilder();
        do {
            bits.append(number % 2);
            number /= 2;
        } while (number > 0);
        return bits.reverse().toString();
    }

    // Q36. Question: Convert a binary string to a decimal number.
    //   Example  : "1010" -> 10
    //   Idea     : For each bit: value = value * 2 + bit.
    //   Follow-up: Built in? -> Integer.parseInt(text, 2).
    static int toDecimal(String binary) {
        int value = 0;
        for (char bit : binary.toCharArray()) {
            value = value * 2 + (bit - '0');
        }
        return value;
    }

    // Q37. Question: Check whether a year is a leap year.
    //   Example  : 2000 -> true, 1900 -> false
    //   Idea     : Divisible by 400, or by 4 but not by 100.
    //   Follow-up: Built in? -> java.time.Year.isLeap(year).
    static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    // Q38. Question: Add two very large numbers given as strings, without
    //                BigInteger.
    //   Example  : "999" + "1" -> "1000"
    //   Idea     : Add from the right and carry, as on paper.
    //   Follow-up: Complexity? -> O(length of the longer number).
    static String addStrings(String first, String second) {
        StringBuilder result = new StringBuilder();
        int i = first.length() - 1;
        int j = second.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += first.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += second.charAt(j--) - '0';
            }
            result.append(sum % 10);
            carry = sum / 10;
        }
        return result.reverse().toString();
    }

    // Q39. Question: Convert a number from 1 to 3999 into Roman numerals.
    //   Example  : 1994 -> MCMXCIV
    //   Idea     : Greedy: always subtract the largest value that fits.
    //   Follow-up: Why list 900 and 4? -> They handle the subtractive forms.
    static String toRoman(int number) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder roman = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (number >= values[i]) {
                number -= values[i];
                roman.append(symbols[i]);
            }
        }
        return roman.toString();
    }

    // Q40. Question: Add two numbers without using + or -.
    //   Example  : 7 + 5 -> 12
    //   Idea     : XOR adds without carry, AND shifted left is the carry.
    //   Follow-up: Negative numbers? -> Works, due to two's complement.
    static int addWithoutPlus(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a ^= b;
            b = carry;
        }
        return a;
    }

    // =====================================================================
    // SECTION E : Arithmetic, special numbers and modular maths
    // =====================================================================

    // Q41. Question: Divide two integers without using *, / or %. Drop the
    //                fraction, and cap the result at the int range.
    //   Example  : 43, -5 -> -8
    //   Idea     : Subtract the largest shifted divisor that still fits.
    //   Follow-up: Which case overflows? -> Integer.MIN_VALUE / -1.
    static int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("divide by zero");
        }
        long remaining = Math.abs((long) dividend);
        long step = Math.abs((long) divisor);
        long quotient = 0;
        for (int shift = 31; shift >= 0; shift--) {
            if ((step << shift) <= remaining) {
                remaining -= step << shift;
                quotient += 1L << shift;
            }
        }
        if ((dividend < 0) != (divisor < 0)) {
            quotient = -quotient;
        }
        return (int) Math.min(quotient, Integer.MAX_VALUE);
    }

    // Q42. Question: Multiply two large non-negative numbers given as strings,
    //                without BigInteger.
    //   Example  : "123" x "456" -> "56088"
    //   Idea     : Digit i times digit j lands at positions i + j and i + j + 1.
    //   Follow-up: Complexity? -> O(n x m).
    static String multiplyStrings(String first, String second) {
        int[] digits = new int[first.length() + second.length()];
        for (int i = first.length() - 1; i >= 0; i--) {
            for (int j = second.length() - 1; j >= 0; j--) {
                int sum = (first.charAt(i) - '0') * (second.charAt(j) - '0') + digits[i + j + 1];
                digits[i + j + 1] = sum % 10;
                digits[i + j] += sum / 10;
            }
        }
        StringBuilder result = new StringBuilder();
        for (int digit : digits) {
            if (result.length() > 0 || digit != 0) {
                result.append(digit);                  // skips leading zeros
            }
        }
        return result.length() == 0 ? "0" : result.toString();
    }

    // Q43. Question: A neon number equals the digit sum of its square.
    //   Example  : 9 -> 81 -> 8 + 1 = 9 -> true
    //   Idea     : Reuse sumOfDigits.
    //   Follow-up: Others? -> Only 0, 1 and 9.
    static boolean isNeonNumber(int number) {
        return number >= 0 && sumOfDigits((long) number * number) == number;
    }

    // Q44. Question: A spy number has a digit sum equal to its digit product.
    //   Example  : 1124 -> sum 8, product 8 -> true
    //   Idea     : Build the sum and product in one loop.
    //   Follow-up: A zero digit? -> The product becomes 0.
    static boolean isSpyNumber(int number) {
        int sum = 0;
        long product = 1;
        for (int rest = number; rest > 0; rest /= 10) {
            sum += rest % 10;
            product *= rest % 10;
        }
        return number > 0 && sum == product;
    }

    // Q45. Question: A magic number ends at 1 when its digits are added again
    //                and again until one digit is left.
    //   Example  : 1729 -> 19 -> 10 -> 1 -> true
    //   Idea     : It is a digital root of 1.
    //   Follow-up: Shortcut? -> n % 9 == 1 for positive n.
    static boolean isMagicNumber(int number) {
        return number > 0 && digitalRoot(number) == 1;
    }

    // Q46. Question: A Kaprekar number's square can be split into two parts that
    //                add up to the number.
    //   Example  : 45 -> 2025 -> 20 + 25 = 45 -> true
    //   Idea     : Try every split point. The right part must not be zero.
    //   Follow-up: Others? -> 1, 9, 55, 99, 297.
    static boolean isKaprekar(int number) {
        if (number == 1) {
            return true;
        }
        long square = (long) number * number;
        for (long divisor = 10; divisor <= square; divisor *= 10) {
            long right = square % divisor;
            if (right > 0 && square / divisor + right == number) {
                return true;
            }
        }
        return false;
    }

    // Q47. Question: An ugly number has no prime factors other than 2, 3 and 5.
    //   Example  : 30 -> true, 14 -> false
    //   Idea     : Divide out 2, 3 and 5. Only 1 should remain.
    //   Follow-up: nth ugly number? -> Three pointers, or a min-heap.
    static boolean isUgly(int number) {
        if (number <= 0) {
            return false;
        }
        for (int factor : new int[]{2, 3, 5}) {
            while (number % factor == 0) {
                number /= factor;
            }
        }
        return number == 1;
    }

    // Q48. Question: Print all twin primes up to n (primes that differ by 2).
    //   Example  : 20 -> (3,5) (5,7) (11,13) (17,19)
    //   Idea     : Get the primes, then compare neighbours.
    //   Follow-up: Reuse? -> The sieve from Q12.
    static List<String> twinPrimes(int n) {
        List<Integer> primes = primesUpTo(n);
        List<String> pairs = new ArrayList<>();
        for (int i = 1; i < primes.size(); i++) {
            if (primes.get(i) - primes.get(i - 1) == 2) {
                pairs.add("(" + primes.get(i - 1) + "," + primes.get(i) + ")");
            }
        }
        return pairs;
    }

    // Q49. Question: Compute (base ^ exponent) % modulus for a huge exponent.
    //   Example  : 2^10 % 1000 -> 24
    //   Idea     : Fast power, taking the remainder after every multiply.
    //   Follow-up: Where is it used? -> RSA encryption and hashing.
    //   Note     : base and exponent are non-negative, modulus is a positive int.
    static long modPower(long base, long exponent, int modulus) {
        long result = 1 % modulus;
        base %= modulus;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = result * base % modulus;
            }
            base = base * base % modulus;
            exponent >>= 1;
        }
        return result;
    }

    // Q50. Question: Find the nth Fibonacci number modulo 1,000,000,007.
    //   Example  : 10 -> 55
    //   Idea     : Take the remainder at each step so values stay small.
    //   Follow-up: n up to 10^18? -> Matrix exponentiation or fast doubling.
    static long fibonacciModulo(int n) {
        long previous = 0;
        long current = 1;
        for (int i = 0; i < n; i++) {
            long next = (previous + current) % 1_000_000_007L;
            previous = current;
            current = next;
        }
        return previous;
    }

    // =====================================================================
    // SECTION F : Matrices, decimals and geometry
    // =====================================================================

    // Q51. Question: Multiply two matrices.
    //   Example  : {{1,2},{3,4}} x {{5,6},{7,8}} -> {{19,22},{43,50}}
    //   Idea     : Cell (i, j) = row i of A dotted with column j of B.
    //   Follow-up: When is it allowed? -> Columns of A must equal rows of B.
    static int[][] multiplyMatrices(int[][] a, int[][] b) {
        if (a[0].length != b.length) {
            throw new IllegalArgumentException("sizes do not match");
        }
        int[][] result = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    // Q52. Question: Return the elements of a matrix in spiral order.
    //   Example  : {{1,2,3},{4,5,6},{7,8,9}} -> [1,2,3,6,9,8,7,4,5]
    //   Idea     : Keep four borders and shrink them after each side.
    //   Follow-up: Why the two if checks? -> To avoid repeating a row or column.
    static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                result.add(matrix[top][c]);
            }
            top++;
            for (int r = top; r <= bottom; r++) {
                result.add(matrix[r][right]);
            }
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    result.add(matrix[bottom][c]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    result.add(matrix[r][left]);
                }
                left++;
            }
        }
        return result;
    }

    // Q53. Question: Check whether a square matrix is a magic square: all rows,
    //                columns and both diagonals have the same sum.
    //   Example  : {{2,7,6},{9,5,1},{4,3,8}} -> true
    //   Idea     : Compare every sum with the first row's sum.
    //   Follow-up: Must numbers be 1 to n^2? -> In a "normal" magic square, yes;
    //              this method checks only the sums.
    static boolean isMagicSquare(int[][] matrix) {
        int n = matrix.length;
        int target = Arrays.stream(matrix[0]).sum();
        int diagonal = 0;
        int antiDiagonal = 0;
        for (int i = 0; i < n; i++) {
            int row = 0;
            int column = 0;
            for (int j = 0; j < n; j++) {
                row += matrix[i][j];
                column += matrix[j][i];
            }
            if (row != target || column != target) {
                return false;
            }
            diagonal += matrix[i][i];
            antiDiagonal += matrix[i][n - 1 - i];
        }
        return diagonal == target && antiDiagonal == target;
    }

    // Q54. Question: Write a fraction as a decimal, putting any repeating part
    //                in brackets.
    //   Example  : 1/3 -> 0.(3), 1/6 -> 0.1(6)
    //   Idea     : Long division. A repeated remainder starts the cycle.
    //   Follow-up: Why long? -> To handle Integer.MIN_VALUE safely.
    static String fractionToDecimal(int numerator, int denominator) {
        if (denominator == 0) {
            throw new ArithmeticException("divide by zero");
        }
        if (numerator == 0) {
            return "0";
        }
        StringBuilder result = new StringBuilder((numerator < 0) != (denominator < 0) ? "-" : "");
        long top = Math.abs((long) numerator);
        long bottom = Math.abs((long) denominator);
        result.append(top / bottom);
        long remainder = top % bottom;
        if (remainder == 0) {
            return result.toString();
        }
        result.append('.');
        Map<Long, Integer> seenAt = new HashMap<>();
        while (remainder != 0) {
            if (seenAt.containsKey(remainder)) {
                result.insert((int) seenAt.get(remainder), "(").append(')');
                break;
            }
            seenAt.put(remainder, result.length());
            remainder *= 10;
            result.append(remainder / bottom);
            remainder %= bottom;
        }
        return result.toString();
    }

    // Q55. Question: Find the square root with decimal places, without Math.sqrt.
    //   Example  : 2 -> 1.414214
    //   Idea     : Newton's method: guess = (guess + n / guess) / 2.
    //   Follow-up: When to stop? -> When the guess no longer changes much.
    static double squareRoot(double number) {
        if (number < 0) {
            return Double.NaN;
        }
        if (number == 0) {
            return 0;
        }
        double guess = Math.max(number, 1);
        double next = (guess + number / guess) / 2;
        while (guess - next > 1e-12 * guess) {
            guess = next;
            next = (guess + number / guess) / 2;
        }
        return next;
    }

    // Q56. Question: Do two rectangles overlap? Each is {x1, y1, x2, y2}, the
    //                bottom-left and top-right corners.
    //   Example  : {0,0,2,2} and {1,1,3,3} -> true
    //   Idea     : They must overlap on both the x axis and the y axis.
    //   Follow-up: Touching edges? -> Not counted here.
    static boolean rectanglesOverlap(int[] a, int[] b) {
        return a[0] < b[2] && b[0] < a[2] && a[1] < b[3] && b[1] < a[3];
    }

    // Q57. Question: Do all the given points lie on one straight line?
    //   Example  : (1,1) (2,2) (3,3) -> true
    //   Idea     : Compare slopes by cross multiplying, so no division.
    //   Follow-up: Why not divide? -> Vertical lines and rounding errors.
    static boolean areCollinear(int[][] points) {
        for (int i = 2; i < points.length; i++) {
            long left = (long) (points[1][1] - points[0][1]) * (points[i][0] - points[0][0]);
            long right = (long) (points[i][1] - points[0][1]) * (points[1][0] - points[0][0]);
            if (left != right) {
                return false;
            }
        }
        return true;
    }

    // Q58. Question: Find the smaller angle between the hour and minute hands.
    //   Example  : 3:15 -> 7.5 degrees
    //   Idea     : Minute hand: 6 per minute. Hour hand: 30 per hour + 0.5 per
    //              minute.
    //   Follow-up: Why the 0.5? -> The hour hand keeps moving between hours.
    static double clockAngle(int hour, int minute) {
        double angle = Math.abs((hour % 12) * 30 + minute * 0.5 - minute * 6);
        return Math.min(angle, 360 - angle);
    }

    // =====================================================================
    // SECTION G : Conversions and randomness
    // =====================================================================

    // Q59. Question: Convert a valid Roman numeral to an integer.
    //   Example  : MCMXCIV -> 1994
    //   Idea     : Read from the right. Subtract a symbol smaller than the one
    //              after it, otherwise add it.
    //   Follow-up: Reverse direction? -> Q39.
    static int romanToInt(String roman) {
        int total = 0;
        int previous = 0;
        for (int i = roman.length() - 1; i >= 0; i--) {
            int value = new int[]{1, 5, 10, 50, 100, 500, 1000}["IVXLCDM".indexOf(roman.charAt(i))];
            total += value < previous ? -value : value;
            previous = value;
        }
        return total;
    }

    // Q60. Question: Convert a column number to its Excel title.
    //   Example  : 1 -> A, 28 -> AB
    //   Idea     : Base 26 with no zero, so subtract 1 before each step.
    //   Follow-up: After ZZ? -> AAA (column 703).
    static String excelColumnTitle(int column) {
        StringBuilder title = new StringBuilder();
        while (column > 0) {
            column--;
            title.append((char) ('A' + column % 26));
            column /= 26;
        }
        return title.reverse().toString();
    }

    // Q61. Question: Convert an Excel column title back to its number.
    //   Example  : AB -> 28
    //   Idea     : value = value * 26 + letter position.
    //   Follow-up: Position of A? -> 1, not 0.
    static int excelColumnNumber(String title) {
        int number = 0;
        for (char letter : title.toCharArray()) {
            number = number * 26 + (letter - 'A' + 1);
        }
        return number;
    }

    // Q62. Question: Write a non-negative int in English words.
    //   Example  : 1234 -> One Thousand Two Hundred Thirty Four
    //   Idea     : Handle billions, millions and thousands, then recurse.
    //   Follow-up: Indian format? -> Use Crore and Lakh as the units.
    static String numberToWords(int number) {
        return number == 0 ? "Zero" : words(number).trim();
    }

    private static final String[] BELOW_TWENTY = {"", "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
            "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"};

    private static String words(int n) {
        if (n >= 1_000_000_000) {
            return words(n / 1_000_000_000) + "Billion " + words(n % 1_000_000_000);
        }
        if (n >= 1_000_000) {
            return words(n / 1_000_000) + "Million " + words(n % 1_000_000);
        }
        if (n >= 1000) {
            return words(n / 1000) + "Thousand " + words(n % 1000);
        }
        if (n >= 100) {
            return words(n / 100) + "Hundred " + words(n % 100);
        }
        if (n >= 20) {
            return TENS[n / 10] + " " + words(n % 10);
        }
        return n == 0 ? "" : BELOW_TWENTY[n] + " ";
    }

    // Q63. Question: Shuffle an array so that every order is equally likely.
    //   Example  : {1,2,3,4,5} -> a random order
    //   Idea     : Fisher-Yates: swap each position with a random one at or
    //              before it.
    //   Follow-up: Why not any position? -> That gives a biased result.
    static void shuffle(int[] numbers, Random random) {
        for (int i = numbers.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;
        }
    }

    // Q64. Question: Pick k random items from a stream whose length you do not
    //                know in advance.
    //   Example  : k = 3 from 1..100 -> any 3 values, all equally likely
    //   Idea     : Reservoir sampling: keep the first k, then replace one with
    //              probability k / (items seen).
    //   Follow-up: Memory? -> O(k), whatever the stream length.
    static int[] reservoirSample(Iterator<Integer> stream, int k, Random random) {
        int[] sample = new int[k];
        int seen = 0;
        while (stream.hasNext()) {
            int item = stream.next();
            if (seen < k) {
                sample[seen] = item;
            } else {
                int slot = random.nextInt(seen + 1);
                if (slot < k) {
                    sample[slot] = item;
                }
            }
            seen++;
        }
        return seen < k ? Arrays.copyOf(sample, seen) : sample;
    }

    // =====================================================================
    // RUNNER
    // =====================================================================

    private static void print(String label, Object value) {
        System.out.println(label + " => " + value);
    }

    public static void main(String[] args) {
        System.out.println("===== SECTION A : Digit problems =====");
        print("Q1  reverse(-123)", reverseNumber(-123));
        print("Q2  palindrome(121)", isPalindromeNumber(121));
        print("Q3  sumOfDigits(1234)", sumOfDigits(1234));
        print("Q4  digitalRoot(9875)", digitalRoot(9875));
        print("Q5  countDigits(90210)", countDigits(90210));
        print("Q6  armstrong(153)", isArmstrong(153));
        print("Q7  strong(145)", isStrongNumber(145));
        print("Q8  happy(19)", isHappyNumber(19));
        print("Q9  harshad(18)", isHarshad(18));
        print("Q10 automorphic(25)", isAutomorphic(25));

        System.out.println("\n===== SECTION B : Prime and factors =====");
        print("Q11 prime(97)", isPrime(97));
        print("Q12 primesUpTo(30)", primesUpTo(30));
        print("Q13 primeFactors(360)", primeFactors(360));
        print("Q14 gcd(48, 18)", gcd(48, 18));
        print("Q15 lcm(4, 6)", lcm(4, 6));
        print("Q16 gcdOfArray", gcdOfArray(new int[]{24, 36, 60}));
        print("Q17 perfect(28)", isPerfectNumber(28));
        print("Q18 countDivisors(36)", countDivisors(36));
        print("Q19 trailingZeros(100!)", trailingZerosOfFactorial(100));
        print("Q20 coPrime(8, 15)", areCoPrime(8, 15));

        System.out.println("\n===== SECTION C : Series and counting =====");
        print("Q21 factorial(5)", factorial(5));
        print("Q22 factorial(30)", bigFactorial(30));
        print("Q23 fibonacci(10)", fibonacci(10));
        print("Q24 sumOfFirstN(100)", sumOfFirstN(100));
        print("Q25 5C2", combinations(5, 2));
        print("Q26 pascal(4)", pascalTriangle(4));
        print("Q27 catalan(4)", catalan(4));
        print("Q28 missingNumber", missingNumber(new int[]{3, 0, 1}));

        System.out.println("\n===== SECTION D : Numbers and bits =====");
        print("Q29 power(2, 10) and power(2, -2)", power(2, 10) + " and " + power(2, -2));
        print("Q30 squareRoot(17)", integerSquareRoot(17));
        print("Q31 powerOfTwo(64)", isPowerOfTwo(64));
        print("Q32 setBits(13)", countSetBits(13));
        print("Q33 singleNumber", singleNumber(new int[]{4, 1, 2, 1, 2}));
        print("Q34 swap(5, 9)", Arrays.toString(swap(5, 9)));
        print("Q35 toBinary(10)", toBinary(10));
        print("Q36 toDecimal(1010)", toDecimal("1010"));
        print("Q37 leapYear(2000), (1900)", isLeapYear(2000) + ", " + isLeapYear(1900));
        print("Q38 addStrings(999, 1)", addStrings("999", "1"));
        print("Q39 toRoman(1994)", toRoman(1994));
        print("Q40 addWithoutPlus(7, 5)", addWithoutPlus(7, 5));

        System.out.println("\n===== SECTION E : Arithmetic, special numbers, modular =====");
        print("Q41 divide(43, -5)", divide(43, -5));
        print("Q42 multiplyStrings(123, 456)", multiplyStrings("123", "456"));
        print("Q43 neon(9)", isNeonNumber(9));
        print("Q44 spy(1124)", isSpyNumber(1124));
        print("Q45 magic(1729)", isMagicNumber(1729));
        print("Q46 kaprekar(45)", isKaprekar(45));
        print("Q47 ugly(30), (14)", isUgly(30) + ", " + isUgly(14));
        print("Q48 twinPrimes(20)", twinPrimes(20));
        print("Q49 modPower(2, 10, 1000)", modPower(2, 10, 1000));
        print("Q50 fibonacciModulo(10)", fibonacciModulo(10));

        System.out.println("\n===== SECTION F : Matrices, decimals, geometry =====");
        int[][] product = multiplyMatrices(new int[][]{{1, 2}, {3, 4}}, new int[][]{{5, 6}, {7, 8}});
        print("Q51 matrix product", Arrays.deepToString(product));
        print("Q52 spiral", spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        print("Q53 magicSquare", isMagicSquare(new int[][]{{2, 7, 6}, {9, 5, 1}, {4, 3, 8}}));
        print("Q54 1/3, 1/6", fractionToDecimal(1, 3) + ", " + fractionToDecimal(1, 6));
        print("Q55 squareRoot(2)", String.format("%.6f", squareRoot(2)));
        print("Q56 overlap", rectanglesOverlap(new int[]{0, 0, 2, 2}, new int[]{1, 1, 3, 3}));
        print("Q57 collinear", areCollinear(new int[][]{{1, 1}, {2, 2}, {3, 3}}));
        print("Q58 clockAngle(3:15)", clockAngle(3, 15));

        System.out.println("\n===== SECTION G : Conversions and randomness =====");
        print("Q59 romanToInt(MCMXCIV)", romanToInt("MCMXCIV"));
        print("Q60 excelTitle(28)", excelColumnTitle(28));
        print("Q61 excelNumber(AB)", excelColumnNumber("AB"));
        print("Q62 numberToWords(1234)", numberToWords(1234));
        int[] cards = {1, 2, 3, 4, 5};
        shuffle(cards, new Random());
        print("Q63 shuffle (random)", Arrays.toString(cards));
        Iterator<Integer> stream = IntStream.rangeClosed(1, 100).iterator();
        print("Q64 sample of 3 (random)", Arrays.toString(reservoirSample(stream, 3, new Random())));
    }
}
