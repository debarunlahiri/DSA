# Beginner's Guide to Java Interview Preparation

| Part | Topic | What it teaches |
|---|---|---|
| 1 | Maths questions | 64 maths-style coding questions (Q1-Q64) |
| 2 | Stream API | 75 questions (Q1-Q75) and theory |
| 3 | Data structures and streams | 62 questions (Q1-Q62), 45 stream drills (S1-S45) and theory |
| 4 | Medium online-test problems | 60 problems (M01-M60) with keyboard input |

**Suggested order:** Part 0 below, then Part 1, Part 3, Part 2, Part 4.

---

# Part 0: The basics you need first

## 0.1 How to run a file

Replace `YourFile` with the name of the Java file, without `.java` after `java`.

```bash
javac YourFile.java && java YourFile
```

`javac` translates your code into something Java can run. `java` runs it. Execution starts at the `main` method.

## 0.2 Java words you will see everywhere

| Word | Plain meaning |
|---|---|
| `int` | Whole number, about -2.1 billion to +2.1 billion |
| `long` | Much bigger whole number (about 9 followed by 18 zeros) |
| `double` | Number with decimals |
| `boolean` | `true` or `false` |
| `char` | One character, such as `'a'` |
| `String` | Text. It can never be changed; "changing" it makes a new one |
| `StringBuilder` | Text you *can* change cheaply |
| `static` | The method belongs to the class, so you need no object to call it |
| `return` | Hand back the answer and leave the method |

**Overflow:** an `int` that goes past its limit does not stop with an error. It silently wraps round to a negative number. That is why the code often switches to `long`.

## 0.3 Operators that look strange

| Code | Meaning | Example |
|---|---|---|
| `a % b` | Remainder after division | `17 % 5` is `2` |
| `a / b` (whole numbers) | Division, fraction thrown away | `17 / 5` is `3` |
| `n % 10` | Last digit | `1234 % 10` is `4` |
| `n / 10` | Remove last digit | `1234 / 10` is `123` |
| `x++` | Add 1 | |
| `cond ? a : b` | If cond then a, else b | |
| `&  \|  ^` | Bit AND, OR, XOR | see Part 1, section D |
| `<<  >>` | Shift bits left (double) or right (halve) | `5 << 1` is `10` |

## 0.4 Data structures (containers for data)

| Container | Think of it as | Good for |
|---|---|---|
| Array `int[]` | Numbered lockers, fixed count | Fast access by position |
| `ArrayList` | A list that grows | Most lists |
| `HashSet` | A bag with no repeats | "Have I seen this?" instantly |
| `HashMap` | A dictionary: key to value | Counting, lookups |
| `LinkedHashMap` / `LinkedHashSet` | Same, but remembers insertion order | "First one that..." |
| `TreeMap` / `TreeSet` | Same, but kept sorted | Sorted output |
| Stack | Pile of plates: last in, first out | Brackets, "undo" |
| Queue | Line at a counter: first in, first out | Level-by-level search |
| Deque | A line open at both ends | Can be a stack or a queue |
| PriorityQueue (heap) | A line where the smallest is served first | "Top k", "nearest next" |
| Linked list | A treasure hunt: each item points to the next | Re-linking without moving data |
| Tree | A family tree: each node has children | Sorted searching |
| Graph | Dots joined by lines | Maps, friendships, prerequisites |

## 0.5 Big-O: how speed is described

Big-O says how the work grows when the input gets bigger. `n` is the input size.

| Big-O | Name | For n = 1,000,000 roughly |
|---|---|---|
| O(1) | Constant | 1 step |
| O(log n) | Halving each time | 20 steps |
| O(n) | One pass | 1 million |
| O(n log n) | Sorting | 20 million |
| O(n²) | Loop inside a loop | 1 trillion (too slow) |
| O(2ⁿ) | Try everything | Only works for tiny n |

**Time** means steps. **Space** means extra memory.

## 0.6 The big ideas that solve most problems

1. **Remember what you saw** (HashMap/HashSet) instead of searching again.
2. **Two pointers:** one finger at each end (or both moving forward), moved cleverly.
3. **Sliding window:** a stretch `[left..right]` that grows on the right and shrinks on the left.
4. **Binary search:** throw away half each step.
5. **Recursion:** a method that calls itself on a smaller problem, with a stopping case.
6. **Dynamic programming (DP):** solve small versions once, store the answers, build bigger ones.
7. **Backtracking:** try a choice, explore, undo it, try the next.
8. **Greedy:** take the best-looking step now (only correct for some problems).

---

# Part 1: Maths questions

## Section A: Digit problems

### Q1. Reverse the digits of an integer, including negative ones.

**The problem:** Reverse the digits of an integer, including negative ones. Return 0 if the reversed value does not fit in an int.

**Example:** `-123 -> -321`

**The idea:** Build the result digit by digit in a long, then check range.

**Interviewer may then ask:** Why long? -> The reverse of a valid int can overflow int.

```java
static int reverseNumber(int number) {
    long reversed = 0;
    while (number != 0) {
        reversed = reversed * 10 + number % 10;
        number /= 10;
    }
    boolean fits = reversed >= Integer.MIN_VALUE && reversed <= Integer.MAX_VALUE;
    return fits ? (int) reversed : 0;
}
```

**How it works, step by step**

Trace `123`:

| number | last digit | reversed = reversed*10 + digit |
|---|---|---|
| 123 | 3 | 3 |
| 12 | 2 | 32 |
| 1 | 1 | 321 |

The loop ends when `number` becomes 0. Multiplying by 10 shifts the digits left to make room for the next one. The last two lines check that the result still fits in an `int`.

### Q2. Check whether a number reads the same from both ends, without converting it to a String.

**The problem:** Check whether a number reads the same from both ends, without converting it to a String.

**Example:** `121 -> true, -121 -> false`

**The idea:** Reverse only the second half and compare it with the first.

**Interviewer may then ask:** Why half? -> It can never overflow.

```java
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
```

**How it works, step by step**

Trace `1221`: `secondHalf=0`. Move 1 → `number=122, secondHalf=1`. Move 2 → `number=12, secondHalf=12`. Now `number` is not bigger than `secondHalf`, so stop. `12 == 12` → true.

For `121` you end with `number=1, secondHalf=12`; `12 / 10 = 1` removes the middle digit.

### Q3. Find the sum of the digits of a number.

**The problem:** Find the sum of the digits of a number.

**Example:** `1234 -> 10`

**The idea:** Add the last digit, then remove it.

**Interviewer may then ask:** Negative input? -> Use Math.abs on each digit.

```java
static int sumOfDigits(long number) {
    int sum = 0;
    while (number != 0) {
        sum += Math.abs((int) (number % 10));
        number /= 10;
    }
    return sum;
}
```

**How it works, step by step**

Trace `1234`: sum 4, then 7, then 9, then 10. Each turn takes `number % 10` and then does `number /= 10`.

### Q4. Keep adding the digits until only one digit is left.

**The problem:** Keep adding the digits until only one digit is left.

**Example:** `9875 -> 29 -> 11 -> 2`

**The idea:** The digital root: 0 for 0, otherwise 1 + (n - 1) % 9.

**Interviewer may then ask:** Complexity? -> O(1) with the formula.

```java
static int digitalRoot(int number) {
    return number == 0 ? 0 : 1 + (number - 1) % 9;
}
```

**How it works, step by step**

For 9875: `(9875 - 1) % 9 = 9874 % 9 = 1`, plus 1 = **2**. Check by hand: 9+8+7+5 = 29, 2+9 = 11, 1+1 = 2.

### Q5. Count how many digits a number has.

**The problem:** Count how many digits a number has.

**Example:** `90210 -> 5`

**The idea:** Divide by 10 until nothing is left. 0 has one digit.

**Interviewer may then ask:** Another way? -> (int) Math.log10(n) + 1, for n > 0.

```java
static int countDigits(long number) {
    int count = 0;
    do {
        count++;
        number /= 10;
    } while (number != 0);
    return count;
}
```

**How it works, step by step**

`90210` → 9021 → 902 → 90 → 9 → 0. Five divisions, so five digits.

### Q6. Check whether a number is an Armstrong number.

**The problem:** Check whether a number is an Armstrong number.

**Example:** `153 = 1 + 125 + 27 -> true`

**The idea:** Sum each digit raised to the number of digits.

**Interviewer may then ask:** Others? -> 370, 371, 407, 1634.

```java
static boolean isArmstrong(int number) {
    int digits = countDigits(number);
    long total = 0;
    for (int rest = number; rest > 0; rest /= 10) {
        total += (long) Math.pow(rest % 10, digits);
    }
    return total == number;
}
```

**How it works, step by step**

`153` has 3 digits. `3^3 = 27`, `5^3 = 125`, `1^3 = 1`, total 153, which equals the number. The `for` loop takes digits from the right; order does not matter for a sum.

### Q7. A strong number equals the sum of the factorials of its digits.

**The problem:** A strong number equals the sum of the factorials of its digits. Check a given number.

**Example:** `145 = 1! + 4! + 5! -> true`

**The idea:** Work out the factorial of every digit and add them.

**Interviewer may then ask:** Speed up? -> Store the factorials of 0 to 9 once.

```java
static boolean isStrongNumber(int number) {
    long total = 0;
    for (int rest = number; rest > 0; rest /= 10) {
        total += factorial(rest % 10);
    }
    return number > 0 && total == number;
}
```

**How it works, step by step**

`145`: digit 5 → 120, digit 4 → 24, digit 1 → 1. Total 145 → true. `number > 0` rejects 0.

### Q8. A happy number reaches 1 when you repeatedly replace it by the sum of the squares of its digits.

**The problem:** A happy number reaches 1 when you repeatedly replace it by the sum of the squares of its digits. Check a number.

**Example:** `19 -> 82 -> 68 -> 100 -> 1 -> true`

**The idea:** If a value repeats, you are in a loop and will never reach 1.

**Interviewer may then ask:** Without a Set? -> Use slow and fast pointers.

```java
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
```

**How it works, step by step**

`19`: 1²+9²=82 → 8²+2²=68 → 6²+8²=100 → 1. Reached 1, so true. For `4` the values go 16, 37, 58, 89, 145, 42, 20, 4: 4 repeats, so `seen.add` returns false and the loop stops.

### Q9. A Harshad number is divisible by the sum of its digits.

**The problem:** A Harshad number is divisible by the sum of its digits. Check a given positive number.

**Example:** `18 -> 18 % 9 == 0 -> true`

**The idea:** Reuse the digit sum.

**Interviewer may then ask:** And 0? -> Excluded, it would divide by zero.

```java
static boolean isHarshad(int number) {
    return number > 0 && number % sumOfDigits(number) == 0;
}
```

**How it works, step by step**

`18`: digits add to 9, `18 % 9 = 0` → true. `19`: digits add to 10, `19 % 10 = 9` → false.

### Q10. An automorphic number appears at the end of its own square.

**The problem:** An automorphic number appears at the end of its own square. Check a given number.

**Example:** `25 -> 625 -> true`

**The idea:** Compare the last digits of the square with the number.

**Interviewer may then ask:** Overflow? -> Square it as a long.

```java
static boolean isAutomorphic(int number) {
    long square = (long) number * number;
    long divisor = (long) Math.pow(10, countDigits(number));
    return square % divisor == number;
}
```

**How it works, step by step**

`25 * 25 = 625`. `countDigits(25)` is 2, so `divisor = 100` and `625 % 100 = 25` → equal to the number.

## Section B: Prime numbers and factors

### Q11. Check whether a number is prime, efficiently.

**The problem:** Check whether a number is prime, efficiently.

**Example:** `97 -> true, 1 -> false`

**The idea:** Try divisors only up to the square root.

**Interviewer may then ask:** Faster? -> After 2 and 3, test only 6k - 1 and 6k + 1.

```java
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
```

**How it works, step by step**

`97`: try 2, 3, ... 9 (because 10 > 97/10 = 9). None divides it → prime. Numbers below 2 are rejected first. For `91`, divisor 7 gives remainder 0 → not prime (7 × 13).

### Q12. Print all prime numbers up to n.

**The problem:** Print all prime numbers up to n.

**Example:** `30 -> [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]`

**The idea:** Sieve of Eratosthenes: cross out the multiples of each prime.

**Interviewer may then ask:** Why start at i * i? -> Smaller multiples are already crossed.

```java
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
```

**How it works, step by step**

`composite[i] == true` means "crossed out". For n=30: 2 is kept and 4,6,8... crossed; 3 kept and 9,12,15... crossed; 5 kept and 25,30 crossed. `long j` stops `i*i` from overflowing.

### Q13. Break a number into its prime factors.

**The problem:** Break a number into its prime factors.

**Example:** `360 -> [2, 2, 2, 3, 3, 5]`

**The idea:** Divide by the smallest factor as long as it divides.

**Interviewer may then ask:** What is left at the end? -> If above 1, it is a prime factor.

```java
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
```

**How it works, step by step**

`360`: divide by 2 three times (180, 90, 45), by 3 twice (15, 5). Now factor² > 5, so the loop ends and the leftover 5 is added: `[2,2,2,3,3,5]`.

### Q14. Find the GCD (HCF) of two numbers.

**The problem:** Find the GCD (HCF) of two numbers.

**Example:** `48, 18 -> 6`

**The idea:** Euclid: gcd(a, b) = gcd(b, a % b).

**Interviewer may then ask:** Complexity? -> O(log of the smaller number).

```java
static int gcd(int a, int b) {
    return b == 0 ? a : gcd(b, a % b);
}
```

**How it works, step by step**

`gcd(48,18)` calls `gcd(18,12)`, then `gcd(12,6)`, then `gcd(6,0)`, which returns 6. A method calling itself is **recursion**; `b == 0` is the stopping case.

### Q15. Find the LCM of two positive numbers.

**The problem:** Find the LCM of two positive numbers.

**Example:** `4, 6 -> 12`

**The idea:** LCM = a / GCD * b.

**Interviewer may then ask:** Why divide first? -> To avoid overflow.

```java
static long lcm(int a, int b) {
    return (long) (a / gcd(a, b)) * b;
}
```

**How it works, step by step**

`lcm(4,6)`: `gcd = 2`, `4 / 2 = 2`, `2 * 6 = 12`.

### Q16. Find the GCD of all the numbers in an array.

**The problem:** Find the GCD of all the numbers in an array.

**Example:** `{24, 36, 60} -> 12`

**The idea:** Fold the array with gcd, starting from 0.

**Interviewer may then ask:** Stop early? -> Yes, once the result is 1.

```java
static int gcdOfArray(int[] numbers) {
    return Arrays.stream(numbers).reduce(0, WitchMathPrep::gcd);
}
```

**How it works, step by step**

`reduce(0, gcd)`: start 0 → `gcd(0,24)=24` → `gcd(24,36)=12` → `gcd(12,60)=12`.

### Q17. A perfect number equals the sum of its divisors, excluding itself.

**The problem:** A perfect number equals the sum of its divisors, excluding itself. Check a number.

**Example:** `28 = 1 + 2 + 4 + 7 + 14 -> true`

**The idea:** Divisors come in pairs, so loop up to the square root.

**Interviewer may then ask:** Next one? -> 496.

```java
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
```

**How it works, step by step**

`28`: start `sum = 1`. i=2 divides: add 2 and 14. i=4 divides: add 4 and 7. Total 1+2+14+4+7 = 28 → perfect.

### Q18. Count the divisors of a number.

**The problem:** Count the divisors of a number.

**Example:** `36 -> 9`

**The idea:** Each divisor below the square root has a partner above it.

**Interviewer may then ask:** Which numbers have an odd count? -> Perfect squares.

```java
static int countDivisors(int number) {
    int count = 0;
    for (int i = 1; i <= number / i; i++) {
        if (number % i == 0) {
            count += (i == number / i) ? 1 : 2;
        }
    }
    return count;
}
```

**How it works, step by step**

`36`: pairs (1,36), (2,18), (3,12), (4,9) give 8, and 6×6 gives 1 more → **9**.

### Q19. Count the trailing zeros of n! without computing n!.

**The problem:** Count the trailing zeros of n! without computing n!.

**Example:** `100 -> 24`

**The idea:** Each zero needs a factor 5: n/5 + n/25 + n/125 ...

**Interviewer may then ask:** Why not count 2s? -> There are always more 2s than 5s.

```java
static int trailingZerosOfFactorial(int n) {
    int zeros = 0;
    while (n >= 5) {
        n /= 5;
        zeros += n;
    }
    return zeros;
}
```

**How it works, step by step**

`100`: `100/5 = 20` (zeros=20), `20/5 = 4` (zeros=24), 4 < 5 stop → **24**.

### Q20. Check whether two numbers are co-prime.

**The problem:** Check whether two numbers are co-prime.

**Example:** `8, 15 -> true`

**The idea:** Co-prime means their GCD is 1.

**Interviewer may then ask:** Must they be prime? -> No, neither 8 nor 15 is.

```java
static boolean areCoPrime(int a, int b) {
    return gcd(a, b) == 1;
}
```

**How it works, step by step**

Divisors of 8 are 1,2,4,8 and of 15 are 1,3,5,15. Only 1 is shared → co-prime.

## Section C: Series and counting

### Q21. Find the factorial of a number up to 20.

**The problem:** Find the factorial of a number up to 20.

**Example:** `5 -> 120`

**The idea:** Multiply 1 to n.

**Interviewer may then ask:** Why only 20? -> 21! overflows a long.

```java
static long factorial(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) {
        result *= i;
    }
    return result;
}
```

**How it works, step by step**

`factorial(5)`: result 2, 6, 24, 120.

### Q22. Find the factorial of a large number such as 30.

**The problem:** Find the factorial of a large number such as 30.

**Example:** `30 -> 265252859812191058636308480000000`

**The idea:** BigInteger has no size limit.

**Interviewer may then ask:** Cost? -> Slower, and every operation creates a new object.

```java
static BigInteger bigFactorial(int n) {
    BigInteger result = BigInteger.ONE;
    for (int i = 2; i <= n; i++) {
        result = result.multiply(BigInteger.valueOf(i));
    }
    return result;
}
```

**How it works, step by step**

`BigInteger` cannot use `*`, so write `result.multiply(BigInteger.valueOf(i))`. It returns a new object each time, so the result must be assigned back.

### Q23. Find the nth Fibonacci number, with F(0) = 0.

**The problem:** Find the nth Fibonacci number, with F(0) = 0.

**Example:** `10 -> 55`

**The idea:** Keep the last two values only.

**Interviewer may then ask:** Why not plain recursion? -> It takes exponential time.

```java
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
```

**How it works, step by step**

Trace: (previous, current) = (0,1) → (1,1) → (1,2) → (2,3) → (3,5) ... after 10 steps `previous = 55`.

### Q24. Find the sum of the first n natural numbers in O(1).

**The problem:** Find the sum of the first n natural numbers in O(1).

**Example:** `100 -> 5050`

**The idea:** n(n + 1) / 2.

**Interviewer may then ask:** Sum of squares? -> n(n + 1)(2n + 1) / 6.

```java
static long sumOfFirstN(int n) {
    return (long) n * (n + 1) / 2;
}
```

**How it works, step by step**

`100 * 101 / 2 = 5050`. The `(long)` cast happens before the multiplication, so large `n` does not overflow.

### Q25. Find nCr, the number of ways to choose r items from n.

**The problem:** Find nCr, the number of ways to choose r items from n.

**Example:** `5C2 -> 10`

**The idea:** Multiply and divide step by step to keep numbers small.

**Interviewer may then ask:** Why is the division exact? -> Each step is itself an nCr.

```java
static long combinations(int n, int r) {
    r = Math.min(r, n - r);
    long result = 1;
    for (int i = 1; i <= r; i++) {
        result = result * (n - r + i) / i;
    }
    return result;
}
```

**How it works, step by step**

`combinations(5,2)`: i=1: `1 * 4 / 1 = 4`. i=2: `4 * 5 / 2 = 10`.

### Q26. Print the first n rows of Pascal's triangle.

**The problem:** Print the first n rows of Pascal's triangle.

**Example:** `4 -> [1] [1,1] [1,2,1] [1,3,3,1]`

**The idea:** Each inner value is the sum of the two above it.

**Interviewer may then ask:** Link to nCr? -> Row n, column r is nCr.

```java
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
```

**How it works, step by step**

Row 0 `[1]`. Row 1 `[1,1]`. Row 2 `[1, 1+1, 1]`. Row 3 `[1, 1+2, 2+1, 1]`. `edge` is true for the first and last positions.

### Q27. Find the nth Catalan number.

**The problem:** Find the nth Catalan number.

**Example:** `4 -> 14`

**The idea:** next = current * 2(2i + 1) / (i + 2).

**Interviewer may then ask:** Where is it used? -> Valid bracket strings, BST shapes.

```java
static long catalan(int n) {
    long result = 1;
    for (int i = 0; i < n; i++) {
        result = result * 2 * (2 * i + 1) / (i + 2);
    }
    return result;
}
```

**How it works, step by step**

Start 1. i=0: `1*2*1/2 = 1`. i=1: `1*2*3/3 = 2`. i=2: `2*2*5/4 = 5`. i=3: `5*2*7/5 = 14`.

### Q28. Find the missing number in an array holding 0 to n.

**The problem:** Find the missing number in an array holding 0 to n.

**Example:** `{3, 0, 1} -> 2`

**The idea:** Expected sum minus actual sum.

**Interviewer may then ask:** Without overflow risk? -> XOR all indexes and values.

```java
static int missingNumber(int[] numbers) {
    long expected = sumOfFirstN(numbers.length);
    long actual = Arrays.stream(numbers).asLongStream().sum();
    return (int) (expected - actual);
}
```

**How it works, step by step**

`{3,0,1}`: length 3, expected `0+1+2+3 = 6`, actual 4, missing **2**.

## Section D: Numbers and bits

### Q29. Compute x raised to the power n faster than n multiplications.

**The problem:** Compute x raised to the power n faster than n multiplications.

**Example:** `2^10 -> 1024.0, 2^-2 -> 0.25`

**The idea:** Square the base and halve the exponent: O(log n).

**Interviewer may then ask:** Why a long exponent? -> -Integer.MIN_VALUE overflows int.

```java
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
```

**How it works, step by step**

`2^10`: the exponent 10 in binary is `1010`.

| e | odd? | result | base afterwards |
|---|---|---|---|
| 10 | no | 1 | 4 |
| 5 | yes | 4 | 16 |
| 2 | no | 4 | 256 |
| 1 | yes | 1024 | |

`e >>= 1` halves `e`.

### Q30. Find the integer square root without Math.sqrt.

**The problem:** Find the integer square root without Math.sqrt.

**Example:** `17 -> 4`

**The idea:** Binary search for the largest x with x * x <= n.

**Interviewer may then ask:** Overflow? -> Compare x <= n / x instead of x * x.

```java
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
```

**How it works, step by step**

`n = 17`: low 1, high 17. mid 9 too big; mid 4 works (answer 4, go higher); mid 6 too big; mid 5 too big. Answer **4**.

### Q31. Check whether a number is a power of two.

**The problem:** Check whether a number is a power of two.

**Example:** `64 -> true, 12 -> false`

**The idea:** It has exactly one bit set, so n & (n - 1) is 0.

**Interviewer may then ask:** Why n > 0? -> 0 would pass the bit test.

```java
static boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}
```

**How it works, step by step**

`64 = 1000000`, `63 = 0111111`, AND = 0 → true. `12 = 1100`, `11 = 1011`, AND = `1000` → not 0.

### Q32. Count the 1 bits in a number.

**The problem:** Count the 1 bits in a number.

**Example:** `13 (1101) -> 3`

**The idea:** n & (n - 1) removes the lowest 1 bit.

**Interviewer may then ask:** Built in? -> Integer.bitCount(n).

```java
static int countSetBits(int n) {
    int count = 0;
    while (n != 0) {
        n &= n - 1;
        count++;
    }
    return count;
}
```

**How it works, step by step**

`13 = 1101` → `1100` → `1000` → `0000`: three steps, three 1 bits.

### Q33. Every number in an array appears twice except one.

**The problem:** Every number in an array appears twice except one. Find it.

**Example:** `{4, 1, 2, 1, 2} -> 4`

**The idea:** x ^ x = 0, so pairs cancel out.

**Interviewer may then ask:** Space? -> O(1).

```java
static int singleNumber(int[] numbers) {
    return Arrays.stream(numbers).reduce(0, (a, b) -> a ^ b);
}
```

**How it works, step by step**

`4^1^2^1^2`: order does not matter, so `(1^1)^(2^2)^4 = 4`.

### Q34. Swap two numbers without a third variable.

**The problem:** Swap two numbers without a third variable.

**Example:** `(5, 9) -> (9, 5)`

**The idea:** XOR three times.

**Interviewer may then ask:** Real code? -> Use a temporary variable, it is clearer.

```java
static int[] swap(int a, int b) {
    a ^= b;
    b ^= a;
    a ^= b;
    return new int[]{a, b};
}
```

**How it works, step by step**

a=5 (`0101`), b=9 (`1001`). `a ^= b` → a=12. `b ^= a` → b=5. `a ^= b` → a=9. Swapped. The method returns both in an array because Java cannot change the caller's variables.

### Q35. Convert a decimal number to binary without library methods.

**The problem:** Convert a decimal number to binary without library methods.

**Example:** `10 -> "1010"`

**The idea:** Collect the remainders of division by 2, then reverse.

**Interviewer may then ask:** Built in? -> Integer.toBinaryString(n).

```java
static String toBinary(int number) {
    StringBuilder bits = new StringBuilder();
    do {
        bits.append(number % 2);
        number /= 2;
    } while (number > 0);
    return bits.reverse().toString();
}
```

**How it works, step by step**

`10`: remainders 0, 1, 0, 1 collected as `"0101"`, reversed `"1010"`.

### Q36. Convert a binary string to a decimal number.

**The problem:** Convert a binary string to a decimal number.

**Example:** `"1010" -> 10`

**The idea:** For each bit: value = value * 2 + bit.

**Interviewer may then ask:** Built in? -> Integer.parseInt(text, 2).

```java
static int toDecimal(String binary) {
    int value = 0;
    for (char bit : binary.toCharArray()) {
        value = value * 2 + (bit - '0');
    }
    return value;
}
```

**How it works, step by step**

`"1010"`: value 1 → 2 → 5 → 10.

### Q37. Check whether a year is a leap year.

**The problem:** Check whether a year is a leap year.

**Example:** `2000 -> true, 1900 -> false`

**The idea:** Divisible by 400, or by 4 but not by 100.

**Interviewer may then ask:** Built in? -> java.time.Year.isLeap(year).

```java
static boolean isLeapYear(int year) {
    return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
}
```

**How it works, step by step**

`2000 % 400 == 0` → leap. `1900`: not divisible by 400, divisible by 4 but also by 100 → not leap. `2024` → leap.

### Q38. Add two very large numbers given as strings, without BigInteger.

**The problem:** Add two very large numbers given as strings, without BigInteger.

**Example:** `"999" + "1" -> "1000"`

**The idea:** Add from the right and carry, as on paper.

**Interviewer may then ask:** Complexity? -> O(length of the longer number).

```java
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
```

**How it works, step by step**

`"999" + "1"`: 9+1=10 write 0 carry 1; 9+0+1=10 write 0 carry 1; same again; carry 1 writes 1. Reversed: `1000`.

### Q39. Convert a number from 1 to 3999 into Roman numerals.

**The problem:** Convert a number from 1 to 3999 into Roman numerals.

**Example:** `1994 -> MCMXCIV`

**The idea:** Greedy: always subtract the largest value that fits.

**Interviewer may then ask:** Why list 900 and 4? -> They handle the subtractive forms.

```java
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
```

**How it works, step by step**

`1994`: 1000 → M (994 left), 900 → CM (94), 90 → XC (4), 4 → IV → `MCMXCIV`.

### Q40. Add two numbers without using + or -.

**The problem:** Add two numbers without using + or -.

**Example:** `7 + 5 -> 12`

**The idea:** XOR adds without carry, AND shifted left is the carry.

**Interviewer may then ask:** Negative numbers? -> Works, due to two's complement.

```java
static int addWithoutPlus(int a, int b) {
    while (b != 0) {
        int carry = (a & b) << 1;
        a ^= b;
        b = carry;
    }
    return a;
}
```

**How it works, step by step**

`7 + 5`: a=0111, b=0101. carry = `(a&b)<<1` = 1010, a = 0010. Next: carry 0100, a=1000. Next: carry 0000, a=1100 = **12**.

## Section E: Arithmetic, special numbers and modular maths

### Q41. Divide two integers without using *, / or %.

**The problem:** Divide two integers without using *, / or %. Drop the fraction, and cap the result at the int range.

**Example:** `43, -5 -> -8`

**The idea:** Subtract the largest shifted divisor that still fits.

**Interviewer may then ask:** Which case overflows? -> Integer.MIN_VALUE / -1.

```java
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
```

**How it works, step by step**

`43 / -5`: work with 43 and 5. `5<<3 = 40` fits → quotient 8, remainder 3. Signs differ → **-8**.

### Q42. Multiply two large non-negative numbers given as strings, without BigInteger.

**The problem:** Multiply two large non-negative numbers given as strings, without BigInteger.

**Example:** `"123" x "456" -> "56088"`

**The idea:** Digit i times digit j lands at positions i + j and i + j + 1.

**Interviewer may then ask:** Complexity? -> O(n x m).

```java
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
```

**How it works, step by step**

In `123 × 456`, the last digits 3×6=18: write 8 at the last position and carry 1 to the position before. Every pair is added into the array the same way, giving `56088`.

### Q43. A neon number equals the digit sum of its square.

**The problem:** A neon number equals the digit sum of its square.

**Example:** `9 -> 81 -> 8 + 1 = 9 -> true`

**The idea:** Reuse sumOfDigits.

**Interviewer may then ask:** Others? -> Only 0, 1 and 9.

```java
static boolean isNeonNumber(int number) {
    return number >= 0 && sumOfDigits((long) number * number) == number;
}
```

**How it works, step by step**

`9*9 = 81`, `8+1 = 9` → true.

### Q44. A spy number has a digit sum equal to its digit product.

**The problem:** A spy number has a digit sum equal to its digit product.

**Example:** `1124 -> sum 8, product 8 -> true`

**The idea:** Build the sum and product in one loop.

**Interviewer may then ask:** A zero digit? -> The product becomes 0.

```java
static boolean isSpyNumber(int number) {
    int sum = 0;
    long product = 1;
    for (int rest = number; rest > 0; rest /= 10) {
        sum += rest % 10;
        product *= rest % 10;
    }
    return number > 0 && sum == product;
}
```

**How it works, step by step**

`1124`: sum 8, product 8 → true. `12`: sum 3, product 2 → false.

### Q45. A magic number ends at 1 when its digits are added again and again until one digit is left.

**The problem:** A magic number ends at 1 when its digits are added again and again until one digit is left.

**Example:** `1729 -> 19 -> 10 -> 1 -> true`

**The idea:** It is a digital root of 1.

**Interviewer may then ask:** Shortcut? -> n % 9 == 1 for positive n.

```java
static boolean isMagicNumber(int number) {
    return number > 0 && digitalRoot(number) == 1;
}
```

**How it works, step by step**

`1729` → 19 → 10 → 1 → true.

### Q46. A Kaprekar number's square can be split into two parts that add up to the number.

**The problem:** A Kaprekar number's square can be split into two parts that add up to the number.

**Example:** `45 -> 2025 -> 20 + 25 = 45 -> true`

**The idea:** Try every split point. The right part must not be zero.

**Interviewer may then ask:** Others? -> 1, 9, 55, 99, 297.

```java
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
```

**How it works, step by step**

`45² = 2025`. divisor 10: right 5, left 202, no. divisor 100: right 25, left 20, `20+25 = 45` → yes.

### Q47. An ugly number has no prime factors other than 2, 3 and 5.

**The problem:** An ugly number has no prime factors other than 2, 3 and 5.

**Example:** `30 -> true, 14 -> false`

**The idea:** Divide out 2, 3 and 5. Only 1 should remain.

**Interviewer may then ask:** nth ugly number? -> Three pointers, or a min-heap.

```java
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
```

**How it works, step by step**

`30` → divide by 2 → 15, by 3 → 5, by 5 → 1 → ugly. `14` → 7, which cannot be divided further → not ugly.

### Q48. Print all twin primes up to n (primes that differ by 2).

**The problem:** Print all twin primes up to n (primes that differ by 2).

**Example:** `20 -> (3,5) (5,7) (11,13) (17,19)`

**The idea:** Get the primes, then compare neighbours.

**Interviewer may then ask:** Reuse? -> The sieve from Q12.

```java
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
```

**How it works, step by step**

Primes to 20: 2,3,5,7,11,13,17,19. Neighbours differing by 2: (3,5), (5,7), (11,13), (17,19).

### Q49. Compute (base ^ exponent) % modulus for a huge exponent.

**The problem:** Compute (base ^ exponent) % modulus for a huge exponent.

**Example:** `2^10 % 1000 -> 24`

**The idea:** Fast power, taking the remainder after every multiply.

**Interviewer may then ask:** Where is it used? -> RSA encryption and hashing.

**Note:** base and exponent are non-negative, modulus is a positive int.

```java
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
```

**How it works, step by step**

Same halving steps as Q29, but every product is followed by `% modulus`: `2^10 = 1024`, `1024 % 1000 = 24`.

### Q50. Find the nth Fibonacci number modulo 1,000,000,007.

**The problem:** Find the nth Fibonacci number modulo 1,000,000,007.

**Example:** `10 -> 55`

**The idea:** Take the remainder at each step so values stay small.

**Interviewer may then ask:** n up to 10^18? -> Matrix exponentiation or fast doubling.

```java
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
```

**How it works, step by step**

Fibonacci with `% 1,000,000,007` after each addition. For n=10 the value 55 is below the modulus, so it is unchanged.

## Section F: Matrices, decimals and geometry

### Q51. Multiply two matrices.

**The problem:** Multiply two matrices.

**Example:** `{{1,2},{3,4}} x {{5,6},{7,8}} -> {{19,22},{43,50}}`

**The idea:** Cell (i, j) = row i of A dotted with column j of B.

**Interviewer may then ask:** When is it allowed? -> Columns of A must equal rows of B.

```java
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
```

**How it works, step by step**

Top-left cell: row `[1,2]` × column `[5,7]` = 5+14 = **19**. Loop `i` picks the row, `j` the column, `k` walks along both.

### Q52. Return the elements of a matrix in spiral order.

**The problem:** Return the elements of a matrix in spiral order.

**Example:** `{{1,2,3},{4,5,6},{7,8,9}} -> [1,2,3,6,9,8,7,4,5]`

**The idea:** Keep four borders and shrink them after each side.

**Interviewer may then ask:** Why the two if checks? -> To avoid repeating a row or column.

```java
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
```

**How it works, step by step**

For the 3×3 example: top row `1 2 3`, right column `6 9`, bottom row backwards `8 7`, left column upwards `4`, then the centre `5`.

### Q53. Check whether a square matrix is a magic square: all rows, columns and both diagonals have the same sum.

**The problem:** Check whether a square matrix is a magic square: all rows, columns and both diagonals have the same sum.

**Example:** `{{2,7,6},{9,5,1},{4,3,8}} -> true`

**The idea:** Compare every sum with the first row's sum.

**Interviewer may then ask:** Must numbers be 1 to n^2? -> In a "normal" magic square, yes; this method checks only the sums.

```java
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
```

**How it works, step by step**

Every line of `{{2,7,6},{9,5,1},{4,3,8}}` adds to 15. `matrix[i][i]` is one diagonal and `matrix[i][n-1-i]` the other.

### Q54. Write a fraction as a decimal, putting any repeating part in brackets.

**The problem:** Write a fraction as a decimal, putting any repeating part in brackets.

**Example:** `1/3 -> 0.(3), 1/6 -> 0.1(6)`

**The idea:** Long division. A repeated remainder starts the cycle.

**Interviewer may then ask:** Why long? -> To handle Integer.MIN_VALUE safely.

```java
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
```

**How it works, step by step**

`1/6`: whole part 0, remainder 1. 10/6 → digit 1, remainder 4. 40/6 → digit 6, remainder 4 again → the 6 repeats → `0.1(6)`.

### Q55. Find the square root with decimal places, without Math.sqrt.

**The problem:** Find the square root with decimal places, without Math.sqrt.

**Example:** `2 -> 1.414214`

**The idea:** Newton's method: guess = (guess + n / guess) / 2.

**Interviewer may then ask:** When to stop? -> When the guess no longer changes much.

```java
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
```

**How it works, step by step**

`sqrt(2)`: guess 2 → 1.5 → 1.41667 → 1.41422 → 1.414214. The loop stops when the change is tiny.

### Q56. Do two rectangles overlap?

**The problem:** Do two rectangles overlap? Each is {x1, y1, x2, y2}, the bottom-left and top-right corners.

**Example:** `{0,0,2,2} and {1,1,3,3} -> true`

**The idea:** They must overlap on both the x axis and the y axis.

**Interviewer may then ask:** Touching edges? -> Not counted here.

```java
static boolean rectanglesOverlap(int[] a, int[] b) {
    return a[0] < b[2] && b[0] < a[2] && a[1] < b[3] && b[1] < a[3];
}
```

**How it works, step by step**

Each rectangle is `{x1,y1,x2,y2}`. A starts left of B's right edge **and** B starts left of A's right edge; the same for up and down.

### Q57. Do all the given points lie on one straight line?

**The problem:** Do all the given points lie on one straight line?

**Example:** `(1,1) (2,2) (3,3) -> true`

**The idea:** Compare slopes by cross multiplying, so no division.

**Interviewer may then ask:** Why not divide? -> Vertical lines and rounding errors.

```java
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
```

**How it works, step by step**

It compares `dy1 * dx2` with `dy2 * dx1`, which is the slope test without division. (1,1),(2,2),(3,3): `1*2 == 2*1` → true.

### Q58. Find the smaller angle between the hour and minute hands.

**The problem:** Find the smaller angle between the hour and minute hands.

**Example:** `3:15 -> 7.5 degrees`

**The idea:** Minute hand: 6 per minute. Hour hand: 30 per hour + 0.5 per minute.

**Interviewer may then ask:** Why the 0.5? -> The hour hand keeps moving between hours.

```java
static double clockAngle(int hour, int minute) {
    double angle = Math.abs((hour % 12) * 30 + minute * 0.5 - minute * 6);
    return Math.min(angle, 360 - angle);
}
```

**How it works, step by step**

3:15: hour hand `3*30 + 15*0.5 = 97.5`, minute hand `15*6 = 90`, difference **7.5**.

## Section G: Conversions and randomness

### Q59. Convert a valid Roman numeral to an integer.

**The problem:** Convert a valid Roman numeral to an integer.

**Example:** `MCMXCIV -> 1994`

**The idea:** Read from the right. Subtract a symbol smaller than the one after it, otherwise add it.

**Interviewer may then ask:** Reverse direction? -> Q39.

```java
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
```

**How it works, step by step**

`MCMXCIV` from the right: V +5, I −1 (smaller than V), C +100, X −10, M +1000, C −100, M +1000 = **1994**. `"IVXLCDM".indexOf` finds which value a letter has.

### Q60. Convert a column number to its Excel title.

**The problem:** Convert a column number to its Excel title.

**Example:** `1 -> A, 28 -> AB`

**The idea:** Base 26 with no zero, so subtract 1 before each step.

**Interviewer may then ask:** After ZZ? -> AAA (column 703).

```java
static String excelColumnTitle(int column) {
    StringBuilder title = new StringBuilder();
    while (column > 0) {
        column--;
        title.append((char) ('A' + column % 26));
        column /= 26;
    }
    return title.reverse().toString();
}
```

**How it works, step by step**

`28`: subtract 1 → 27, 27 % 26 = 1 → 'B', 27/26 = 1. Subtract 1 → 0 → 'A'. Reversed: `AB`.

### Q61. Convert an Excel column title back to its number.

**The problem:** Convert an Excel column title back to its number.

**Example:** `AB -> 28`

**The idea:** value = value * 26 + letter position.

**Interviewer may then ask:** Position of A? -> 1, not 0.

```java
static int excelColumnNumber(String title) {
    int number = 0;
    for (char letter : title.toCharArray()) {
        number = number * 26 + (letter - 'A' + 1);
    }
    return number;
}
```

**How it works, step by step**

`AB`: A → 1; then `1*26 + 2 = 28`.

### Q62. Write a non-negative int in English words.

**The problem:** Write a non-negative int in English words.

**Example:** `1234 -> One Thousand Two Hundred Thirty Four`

**The idea:** Handle billions, millions and thousands, then recurse.

**Interviewer may then ask:** Indian format? -> Use Crore and Lakh as the units.

```java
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
```

**How it works, step by step**

`1234`: `words(1)` + "Thousand " + `words(234)`; 234 is `words(2)` + "Hundred " + `words(34)`; 34 is "Thirty" + "Four".

### Q63. Shuffle an array so that every order is equally likely.

**The problem:** Shuffle an array so that every order is equally likely.

**Example:** `{1,2,3,4,5} -> a random order`

**The idea:** Fisher-Yates: swap each position with a random one at or before it.

**Interviewer may then ask:** Why not any position? -> That gives a biased result.

```java
static void shuffle(int[] numbers, Random random) {
    for (int i = numbers.length - 1; i > 0; i--) {
        int j = random.nextInt(i + 1);
        int temp = numbers[i];
        numbers[i] = numbers[j];
        numbers[j] = temp;
    }
}
```

**How it works, step by step**

For 5 cards: swap position 4 with a random one of 0-4, then position 3 with one of 0-3, and so on. A position already filled is never touched again. The printed result differs on each run.

### Q64. Pick k random items from a stream whose length you do not know in advance.

**The problem:** Pick k random items from a stream whose length you do not know in advance.

**Example:** `k = 3 from 1..100 -> any 3 values, all equally likely`

**The idea:** Reservoir sampling: keep the first k, then replace one with probability k / (items seen).

**Interviewer may then ask:** Memory? -> O(k), whatever the stream length.

```java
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
```

**How it works, step by step**

Keep the first 3 items. For item number 4, it gets in with chance 3/4; item 100 with chance 3/100. These odds work out so that every item ends up equally likely to be chosen. The output differs each run.

---

# Part 2: Stream API

## 2.1 What is a stream?

Think of a factory conveyor belt:

```
source  ->  intermediate steps  ->  terminal step
a list      filter, map, sorted     collect, count, findFirst
```

- The stream does not store data and does not change your list.
- Intermediate steps are **lazy**: nothing moves until a terminal step asks.
- A stream can be used only **once**.

## 2.2 Lambdas and method references

`n -> n % 2 == 0` is a tiny unnamed method: "given n, answer whether it is even".
`Employee::getName` is short for `e -> e.getName()`.

## 2.3 The operations

| Operation | What it does |
|---|---|
| `filter(test)` | Keep items that pass |
| `map(change)` | Turn each item into something else |
| `flatMap(change)` | Turn each item into many, and merge them into one stream |
| `distinct()` | Remove repeats |
| `sorted()` | Sort |
| `limit(n)` / `skip(n)` | Take the first n / throw away the first n |
| `peek(action)` | Look at items passing by (debugging) |
| `reduce(start, combine)` | Boil everything down to one value |
| `collect(...)` | Pour results into a List, Set, Map or String |
| `findFirst`, `anyMatch`, `allMatch`, `noneMatch` | Answer a question and stop early |
| `mapToInt` | Switch to a number stream that has `sum()`, `average()` |
| `boxed()` | Turn number stream back into objects so it can be collected |

## 2.4 Collectors

| Collector | Result |
|---|---|
| `toList()` | A list |
| `toMap(key, value, merge, mapType)` | A map. `merge` decides what to do when two keys clash |
| `groupingBy(key)` | Map from key to list of matching items |
| `groupingBy(key, downstream)` | Same, but each group is then processed (count, sum, average) |
| `partitioningBy(test)` | Map with exactly two keys, `true` and `false` |
| `counting()`, `summingDouble`, `averagingDouble` | Count, total, average |
| `mapping(change, collector)` | Change each item before collecting |
| `joining(sep, prefix, suffix)` | One String |
| `collectingAndThen(collector, finish)` | Collect, then run one more step |

**Optional** is a box that may be empty. `max`, `min`, `findFirst` return it. `orElse(x)` gives a fallback; `get()` throws if empty.

## 2.5 The sample data

| Name | Department | Gender | City | Salary | Age | Joined |
|---|---|---|---|---|---|---|
| Amit | IT | M | Pune | 90000 | 32 | 2019 |
| Neha | IT | F | Bangalore | 120000 | 38 | 2016 |
| Ravi | HR | M | Pune | 50000 | 29 | 2022 |
| Sara | HR | F | Chennai | 65000 | 35 | 2018 |
| John | Finance | M | Bangalore | 80000 | 41 | 2015 |
| Priya | Finance | F | Chennai | 80000 | 27 | 2023 |
| Karan | IT | M | Pune | 105000 | 30 | 2021 |

Orders: Asha 1200 (Laptop bag, Mouse), Vikram 55000 (Laptop), Asha 700 (Mouse, Keyboard), Meera 300 (Pen).

## Section A: Numbers

### Q1. You are given a list of integers.

**The problem:** You are given a list of integers. Using a single stream, separate it into two groups, even and odd, and keep the original order inside each group.

**Example:** `[5,3,8,2] -> {false=[5,3], true=[8,2]}`

**The idea:** partitioningBy always gives two groups: true and false.

**Interviewer may then ask:** Why partitioningBy and not groupingBy? -> It always returns both keys, even if one group is empty.

```java
Map<Boolean, List<Integer>> evenAndOdd = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
print("Q1  even/odd", evenAndOdd);
```

**How it works, step by step**

Goal: make two piles in one trip through the list.
1. `numbers.stream()` puts `5,3,8,3,9,1,5,7,2,8` on the conveyor belt one by one.
2. `n -> n % 2 == 0` asks each number "is the remainder after dividing by 2 zero?" (that means even).
3. `partitioningBy` drops it into the `true` pile or the `false` pile. 5 goes to `false`, 3 to `false`, 8 to `true`, and so on.
4. Result: `{false=[5,3,3,9,1,5,7], true=[8,2,8]}`.

The result type `Map<Boolean, List<Integer>>` reads as "a dictionary whose keys are true/false and whose values are lists".

### Q2. A list contains repeated numbers.

**The problem:** A list contains repeated numbers. Return a new list where each number appears only once, in the order it was first seen. Do not change the original list.

**Example:** `[5,3,8,3,5] -> [5,3,8]`

**Interviewer may then ask:** How does distinct() compare items? -> With equals() and hashCode().

```java
List<Integer> distinctNumbers = numbers.stream().distinct().collect(Collectors.toList());
print("Q2  distinct", distinctNumbers);
```

**How it works, step by step**

1. `distinct()` keeps a private memory of what already passed.
2. 5 is new, let it through. 3 new. 8 new. 3 again: blocked.
3. `collect(Collectors.toList())` gathers the survivors into a new list: `[5,3,8,9,1,7,2]`.

The original `numbers` list is untouched; a stream only reads it.

### Q3. Find every number that appears more than once in a list.

**The problem:** Find every number that appears more than once in a list. Each duplicate must be reported only once.

**Example:** `[5,3,8,3,5] -> [5,3]`

**The idea:** Count every number, keep those seen more than once.

**Interviewer may then ask:** Another way? -> filter(n -> !set.add(n)), but it relies on outside state and is unsafe in parallel.

```java
List<Integer> duplicateNumbers =
        numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
print("Q3  duplicates", duplicateNumbers);
```

**How it works, step by step**

This needs **two streams**.

**Stream 1: count.** `groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())` has three parts:
- `Function.identity()`: group by the number itself,
- `LinkedHashMap::new`: remember the order keys first appeared,
- `counting()`: for each group, just count.

This gives `{5=2, 3=2, 8=2, 9=1, 1=1, 7=1, 2=1}`.

**Stream 2: pick.** `entrySet().stream()` walks over the pairs. `filter(e -> e.getValue() > 1)` keeps pairs counted more than once, and `map(Map.Entry::getKey)` throws away the count. Result: `[5,3,8]`.

### Q4. Find the largest and the smallest value in a list of integers using streams.

**The problem:** Find the largest and the smallest value in a list of integers using streams.

**Example:** `[5,3,9,1] -> max 9, min 1`

**The idea:** get() is safe only because we know the list is not empty.

**Interviewer may then ask:** What if the list is empty? -> max() returns an empty Optional and get() throws NoSuchElementException.

```java
int maxNumber = numbers.stream().max(Comparator.naturalOrder()).get();
print("Q4  max", maxNumber);
int minNumber = numbers.stream().min(Comparator.naturalOrder()).get();
print("Q4  min", minNumber);
```

**How it works, step by step**

`max` needs to know how to compare two items. `Comparator.naturalOrder()` means "the normal order for numbers".

`max` returns an `Optional<Integer>`, a box that is empty if the list was empty. `.get()` opens the box: `9`. `min` works the same way and gives `1`.

Safer version: `.orElse(0)` instead of `.get()`, which never crashes.

### Q5. Calculate the total and the average of all numbers in a list.

**The problem:** Calculate the total and the average of all numbers in a list.

**Example:** `[2,4,6] -> sum 12, average 4.0`

**The idea:** mapToInt avoids boxing and gives sum() and average().

**Interviewer may then ask:** Why mapToInt? -> It avoids boxing and provides sum() and average().

```java
int sum = numbers.stream().mapToInt(Integer::intValue).sum();
print("Q5  sum", sum);
double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
print("Q5  average", average);
```

**How it works, step by step**

A `Stream<Integer>` holds number **objects** and has no `sum()`. `mapToInt(Integer::intValue)` unwraps each into a plain `int`, giving an `IntStream`, which does.
- `sum()`: 5+3+8+3+9+1+5+7+2+8 = **51**.
- `average()`: 51 / 10 = **5.1**. It returns an optional value (an empty list has no average), so `orElse(0)` supplies a fallback.

"Boxing" means wrapping a plain `int` in an `Integer` object. Avoiding it saves memory and time.

### Q6. Sort a list of integers from small to large, and then from large to small, without modifying the input.

**The problem:** Sort a list of integers from small to large, and then from large to small, without modifying the input.

**Example:** `[3,1,2] -> [1,2,3] and [3,2,1]`

**Interviewer may then ask:** Does sorted() sort the source list? -> No, it only orders the stream.

```java
List<Integer> ascending = numbers.stream().sorted().collect(Collectors.toList());
print("Q6  ascending", ascending);
List<Integer> descending = numbers.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
print("Q6  descending", descending);
```

**How it works, step by step**

- `sorted()` arranges small to large: `[1,2,3,3,5,5,7,8,8,9]`.
- `sorted(Collections.reverseOrder())` flips the rule: `[9,8,8,7,5,5,3,3,2,1]`.

Each line starts a fresh stream, because a stream can be used only once. Duplicates are kept.

### Q7. Find the second highest number.

**The problem:** Find the second highest number. The highest value may appear several times and must not be counted twice.

**Example:** `[9,9,8,1] -> 8`

**Interviewer may then ask:** What if there is only one distinct value? -> findFirst() is empty, so orElse gives the fallback.

```java
Integer secondHighest =
        numbers.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
print("Q7  second highest", secondHighest);
```

**How it works, step by step**

Follow the data on the input `5,3,8,3,9,1,5,7,2,8`:
1. `distinct()` → `5,3,8,9,1,7,2`
2. `sorted(reverseOrder())` → `9,8,7,5,3,2,1`
3. `skip(1)` throws away the biggest → `8,7,5,3,2,1`
4. `findFirst()` takes the next one → **8**
5. `orElse(null)` returns `null` if nothing was left.

Without step 1, `[9,9,8]` would wrongly answer 9.

### Q8. Return the three smallest and the three largest numbers from a list.

**The problem:** Return the three smallest and the three largest numbers from a list.

**Example:** `[5,1,9,3,7] -> [1,3,5] and [9,7,5]`

**Interviewer may then ask:** Complexity? -> O(n log n) due to sorting. A heap of size 3 gives O(n log 3).

```java
List<Integer> threeSmallest = numbers.stream().sorted().limit(3).collect(Collectors.toList());
print("Q8  three smallest", threeSmallest);
List<Integer> threeLargest =
        numbers.stream()
                .sorted(Collections.reverseOrder()).limit(3).collect(Collectors.toList());
print("Q8  three largest", threeLargest);
```

**How it works, step by step**

Sort, then cut.
- Ascending, `limit(3)`: `[1,2,3]`.
- Descending, `limit(3)`: `[9,8,8]`.

`limit(3)` means "stop after three items". There is no `distinct()` here, so 8 appears twice.

### Q9. Take only the even numbers, square each one, and return the sum of the squares.

**The problem:** Take only the even numbers, square each one, and return the sum of the squares.

**Example:** `[1,2,3,4] -> 4 + 16 = 20`

**Interviewer may then ask:** Does the order of filter and map matter? -> Filter first so fewer items are mapped.

```java
int evenSquaresSum =
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n * n)
                .sum();
print("Q9  even squares sum", evenSquaresSum);
```

**How it works, step by step**

1. `filter(n -> n % 2 == 0)` keeps `8, 2, 8`.
2. `mapToInt(n -> n * n)` turns them into `64, 4, 64` (as plain ints).
3. `sum()` → **132**.

Think of it as three workers on the belt: a gatekeeper, a transformer and an adder.

### Q10. From a list of integers, pick all the numbers whose first digit is 1.

**The problem:** From a list of integers, pick all the numbers whose first digit is 1.

**Example:** `[10,15,8,49,112] -> [10,15,112]`

**Interviewer may then ask:** How would you do it without Strings? -> Divide by 10 until one digit is left.

```java
List<String> startingWithOne =
        Stream.of(10, 15, 8, 49, 25, 98, 112)
                .map(String::valueOf)
                .filter(s -> s.startsWith("1"))
                .collect(Collectors.toList());
print("Q10 start with 1", startingWithOne);
```

**How it works, step by step**

Numbers have no "first digit" method, but text does.
1. `Stream.of(...)` builds a stream straight from the listed values.
2. `map(String::valueOf)` turns `10` into `"10"`.
3. `filter(s -> s.startsWith("1"))` keeps `"10"`, `"15"`, `"112"`.

The result is a `List<String>`, not numbers. Add `.map(Integer::valueOf)` if you need numbers back.

### Q11. Multiply all the numbers in a list using reduce().

**The problem:** Multiply all the numbers in a list using reduce().

**Example:** `[1,2,3,4,5] -> 120`

**The idea:** reduce(identity, accumulator). The identity for multiply is 1.

**Interviewer may then ask:** What is the identity value? -> The starting value that changes nothing: 1 for multiply, 0 for add.

```java
int product = Stream.of(1, 2, 3, 4, 5).reduce(1, (a, b) -> a * b);
print("Q11 product", product);
```

**How it works, step by step**

`reduce` folds the whole stream into one value. It keeps a running result `a` and meets each item `b`:

| a (so far) | b (next) | a * b |
|---|---|---|
| 1 (start) | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 3 | 6 |
| 6 | 4 | 24 |
| 24 | 5 | **120** |

The start value must change nothing: 1 for multiplying. Starting at 0 would always give 0.

### Q12. Print all the prime numbers between 1 and 50 using only streams, with no for loop.

**The problem:** Print all the prime numbers between 1 and 50 using only streams, with no for loop.

**Example:** `2, 3, 5, 7, 11 ... 47`

**The idea:** A number is prime if nothing from 2 to its square root divides it.

**Interviewer may then ask:** Why only up to the square root? -> A larger factor always has a smaller partner.

```java
List<Integer> primes =
        IntStream.rangeClosed(2, 50)
                .filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0))
                .boxed()
                .collect(Collectors.toList());
print("Q12 primes", primes);
```

**How it works, step by step**

Read it from the inside out.
1. `IntStream.rangeClosed(2, 50)` produces 2, 3, ... 50 (closed means 50 is included).
2. For each `n`, a second stream produces the possible divisors 2 up to √n.
3. `noneMatch(i -> n % i == 0)` is true if **no** divisor divides `n` exactly.
4. `boxed()` turns plain ints into objects so they can go into a list.

For `n = 9`: √9 = 3, try 2 (no), try 3 (yes) → rejected. For `n = 7`: try 2 (no) → no more → prime.

### Q13. Generate the first 10 Fibonacci numbers with a stream.

**The problem:** Generate the first 10 Fibonacci numbers with a stream.

**Example:** `0 1 1 2 3 5 8 13 21 34`

**The idea:** Carry a pair {current, next} and keep only the current value.

**Interviewer may then ask:** Why is limit() needed? -> iterate() is infinite.

```java
List<Long> fibonacci =
        Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(10)
                .map(f -> f[0])
                .collect(Collectors.toList());
print("Q13 fibonacci", fibonacci);
```

**How it works, step by step**

The trick is to carry a **pair** `{this number, next number}`.
- Start: `{0,1}`
- The rule `{f[1], f[0]+f[1]}` shifts forward: `{1,1}`, `{1,2}`, `{2,3}`, `{3,5}` ...

`iterate` would go on forever, so `limit(10)` stops it. `map(f -> f[0])` keeps the first of each pair: `0,1,1,2,3,5,8,13,21,34`. `long` is used because these grow fast.

### Q14. You have two integer arrays.

**The problem:** You have two integer arrays. Combine them into one sorted list with no repeated values.

**Example:** `{5,1,3} + {4,3,2} -> [1,2,3,4,5]`

**Interviewer may then ask:** Why boxed()? -> Collectors need objects, and IntStream holds primitives.

```java
List<Integer> mergedNumbers =
        IntStream.concat(
                        Arrays.stream(new int[]{5, 1, 3}), Arrays.stream(new int[]{4, 3, 2}))
                .distinct()
                .sorted()
                .boxed()
                .collect(Collectors.toList());
print("Q14 merge arrays", mergedNumbers);
```

**How it works, step by step**

1. `Arrays.stream(array)` turns each array into an `IntStream`.
2. `IntStream.concat` glues them: `5,1,3,4,3,2`
3. `distinct()` → `5,1,3,4,2`
4. `sorted()` → `1,2,3,4,5`
5. `boxed()` then `toList()` → a `List<Integer>`.

### Q15. Given two lists, return the values present in both, each only once.

**The problem:** Given two lists, return the values present in both, each only once.

**Example:** `[1,3,8] and [3,8,100] -> [3,8]`

**The idea:** A Set makes contains() fast: O(1) instead of O(n).

**Interviewer may then ask:** Why a Set for the second list? -> contains() is much faster than on a List.

```java
Set<Integer> other = new TreeSet<>(Arrays.asList(3, 8, 100));
List<Integer> commonNumbers = numbers.stream().filter(other::contains).distinct().collect(Collectors.toList());
print("Q15 common", commonNumbers);
```

**How it works, step by step**

1. Put the second list in a `Set`. A set can say "do I contain 8?" instantly, while a list has to look item by item.
2. `filter(other::contains)` keeps only numbers the set has. `other::contains` is short for `n -> other.contains(n)`.
3. `distinct()` removes repeats: **[3, 8]**.

## Section B: Strings

Two helper methods and three sample values are used by the questions in this section:

```java
// Turns "abc" into a Stream of 'a', 'b', 'c'. chars() alone gives int codes.
static Stream<Character> letters(String text) {
    return text.chars().mapToObj(c -> (char) c);
}

// Counts each letter and keeps the order in which letters first appear.
static Map<Character, Long> letterCount(String text) {
    return letters(text).collect(
            Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
}

String word = "programming";
String sentence = "java is fun and java is powerful";
List<String> fruits = Arrays.asList("banana", "apple", "cherry", "apple", "date");
```

### Q16. Given a word, count how many times each character occurs.

**The problem:** Given a word, count how many times each character occurs. Show characters in the order they first appear.

**Example:** `"hello" -> {h=1, e=1, l=2, o=1}`

**Interviewer may then ask:** Why LinkedHashMap::new? -> A normal groupingBy gives a HashMap with no order.

```java
Map<Character, Long> charCount = letterCount(word);
print("Q16 char count", charCount);
```

**How it works, step by step**

`letterCount("programming")` does two things:
1. `text.chars()` gives the letter **codes** (p is 112); `mapToObj(c -> (char) c)` turns each code back into a letter.
2. `groupingBy(identity, LinkedHashMap::new, counting())` makes one bucket per letter and counts it.

Result: `{p=1, r=2, o=1, g=2, a=1, m=2, i=1, n=1}`. `LinkedHashMap` keeps the letters in the order first seen, which the next two questions rely on.

### Q17. Find the first character in a string that occurs exactly once.

**The problem:** Find the first character in a string that occurs exactly once.

**Example:** `"swiss" -> w`

**Interviewer may then ask:** What if every character repeats? -> orElse(null) is returned.

```java
Character firstNonRepeating =
        letterCount(word).entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
print("Q17 first non-repeating", firstNonRepeating);
```

**How it works, step by step**

Reuse the counts from Q16.
1. `entrySet().stream()` walks the pairs `p=1, r=2, o=1, ...` in order.
2. `filter(e -> e.getValue() == 1)` keeps letters seen once.
3. `map(Map.Entry::getKey)` keeps the letter, drops the number.
4. `findFirst()` → **p**. For `"swiss"` the answer would be `w`.

A plain `HashMap` would give the pairs in random-looking order, so "first" would be meaningless.

### Q18. Find the first character, in order of appearance, that occurs more than once.

**The problem:** Find the first character, in order of appearance, that occurs more than once.

**Example:** `"programming" -> r`

**Interviewer may then ask:** Note: this is the first letter that HAS a repeat, not the first second-occurrence.

```java
Character firstRepeating =
        letterCount(word).entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
print("Q18 first repeating", firstRepeating);
```

**How it works, step by step**

Identical to Q17 except the test is `> 1`. In `programming`, `p` has count 1 (skipped) and `r` has count 2, so the answer is **r**.

Careful: the first letter *to be seen a second time* in `programming` is also `r`, but in `"abba"` this method gives `a` while the second-time answer is `b`.

### Q19. Given a sentence, count how many times each word is used.

**The problem:** Given a sentence, count how many times each word is used.

**Example:** `"java is java" -> {java=2, is=1}`

**Interviewer may then ask:** How to ignore case and punctuation? -> Use toLowerCase() and split("\\W+").

```java
Map<String, Long> wordCount =
        Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
print("Q19 word count", wordCount);
```

**How it works, step by step**

1. `sentence.split("\\s+")` cuts the sentence wherever there is one or more spaces. `\s` means a space character and `+` means "one or more".
2. That gives `["java","is","fun","and","java","is","powerful"]`.
3. Group identical words and count: `{java=2, is=2, fun=1, and=1, powerful=1}`.

### Q20. Find the word that is used the most in a sentence.

**The problem:** Find the word that is used the most in a sentence.

**Example:** `"a b a c" -> a`

**Interviewer may then ask:** What if two words tie? -> max() returns one of them; add a second comparator for a fixed rule.

```java
String mostRepeatedWord =
        Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
print("Q20 most repeated", mostRepeatedWord);
```

**How it works, step by step**

1. Count words exactly as in Q19.
2. `max(Map.Entry.comparingByValue())` compares the pairs by their **count** and picks the largest.
3. `map(Map.Entry::getKey)` takes the word.
4. `orElse("")` covers an empty sentence.

`java` and `is` both appear twice. Ties are resolved by how `max` happens to compare; here it keeps one of them (run the file to see which).

### Q21. Return the longest word in a sentence.

**The problem:** Return the longest word in a sentence.

**Example:** `"java is powerful" -> powerful`

**Interviewer may then ask:** How to get all words of that length? -> Group by length in a TreeMap and take the last entry.

```java
String longestWord =
        Arrays.stream(sentence.split("\\s+"))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
print("Q21 longest word", longestWord);
```

**How it works, step by step**

`max(Comparator.comparingInt(String::length))` means "find the largest, judging each word by its length". Lengths are 4, 2, 3, 3, 4, 2, **8**, so the answer is `powerful`.

### Q22. Reverse the letters of each word but keep the words in their original positions.

**The problem:** Reverse the letters of each word but keep the words in their original positions.

**Example:** `"I love Java" -> "I evol avaJ"`

**Interviewer may then ask:** Why StringBuilder? -> It has reverse(), String does not.

```java
String eachWordReversed =
        Arrays.stream(sentence.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));
print("Q22 reverse each word", eachWordReversed);
```

**How it works, step by step**

1. `split(" ")` gives the words.
2. For each word: `new StringBuilder(w).reverse().toString()` turns `java` into `avaj`. A `String` has no `reverse()`, which is why a `StringBuilder` is borrowed.
3. `joining(" ")` glues them back with spaces.

`java is fun` → `avaj si nuf`. The word order is unchanged.

### Q23. Reverse the order of the words in a sentence, keeping each word unchanged.

**The problem:** Reverse the order of the words in a sentence, keeping each word unchanged.

**Example:** `"I love Java" -> "Java love I"`

**The idea:** Collect to a list, then reverse the list.

**Interviewer may then ask:** What does collectingAndThen do? -> Runs one more step on the collected result.

```java
String wordOrderReversed =
        Arrays.stream(sentence.split(" "))
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    Collections.reverse(list);
            return String.join(" ", list);
        }));
print("Q23 reverse word order", wordOrderReversed);
```

**How it works, step by step**

1. Collect the words into a list.
2. `collectingAndThen(toList(), list -> {...})` means "first make the list, then do one more thing with it".
3. The extra step reverses the list and joins it with spaces.

`I love Java` → list `[I, love, Java]` → reversed `[Java, love, I]` → `Java love I`.

### Q24. Check whether a string reads the same forwards and backwards, without creating a reversed copy.

**The problem:** Check whether a string reads the same forwards and backwards, without creating a reversed copy.

**Example:** `madam -> true, hello -> false`

**The idea:** Compare the two ends, only up to the middle.

**Interviewer may then ask:** Why allMatch? -> It stops at the first mismatch.

```java
String text = "madam";
boolean isPalindrome =
        IntStream.range(0, text.length() / 2)
                .allMatch(i -> text.charAt(i) == text.charAt(text.length() - 1 - i));
print("Q24 palindrome", isPalindrome);
```

**How it works, step by step**

For `madam` (length 5), check only positions `0` and `1` (that is `length / 2`); the middle letter needs no partner.

| i | letter i | mirror `length-1-i` | equal? |
|---|---|---|---|
| 0 | m | position 4 = m | yes |
| 1 | a | position 3 = a | yes |

`allMatch` is true only if every check passes, and it stops at the first failure.

### Q25. Two strings are anagrams if they use exactly the same letters.

**The problem:** Two strings are anagrams if they use exactly the same letters. Check this using streams.

**Example:** `listen, silent -> true`

**Interviewer may then ask:** Faster way? -> Compare two letter-count maps, which is O(n).

```java
boolean isAnagram = sortLetters("listen").equals(sortLetters("silent"));
print("Q25 anagram", isAnagram);
```

**How it works, step by step**

Anagrams contain the same letters, so sorting both gives identical text.
- `listen` → `eilnst`
- `silent` → `eilnst`

The helper `sortLetters` streams the letter codes, sorts them, turns each back into a one-letter String and joins them.

### Q26. You get a list of words.

**The problem:** You get a list of words. Put all words made of the same letters into one group.

**Example:** `eat tea tan ate nat bat -> [[eat,tea,ate],[tan,nat],[bat]]`

**The idea:** Anagrams give the same key after sorting their letters.

**Interviewer may then ask:** What is the map key? -> The word with its letters sorted.

```java
Collection<List<String>> anagramGroups =
        Stream.of("eat", "tea", "tan", "ate", "nat", "bat")
                .collect(Collectors.groupingBy(WitchJavaStreamApi::sortLetters,
                        LinkedHashMap::new, Collectors.toList()))
                .values();
print("Q26 anagram groups", anagramGroups);
```

**How it works, step by step**

1. For every word compute `sortLetters(word)`: eat→`aet`, tea→`aet`, tan→`ant`, ate→`aet`, nat→`ant`, bat→`abt`.
2. `groupingBy` puts words with the same key together: `{aet=[eat,tea,ate], ant=[tan,nat], abt=[bat]}`.
3. `.values()` throws away the keys, leaving the groups.

`WitchJavaStreamApi::sortLetters` is short for `w -> sortLetters(w)`.

### Q27. Count the total number of vowels in a string.

**The problem:** Count the total number of vowels in a string.

**Example:** `"programming" -> 3`

**Interviewer may then ask:** What about capital letters? -> Convert the text to lower case first.

```java
long vowelCount = letters(word).filter(c -> "aeiou".indexOf(c) >= 0).count();
print("Q27 vowels", vowelCount);
```

**How it works, step by step**

`"aeiou".indexOf(c)` gives the position of `c` inside that text, or `-1` if it is not there. So `>= 0` means "c is a vowel". In `programming` the vowels are o, a, i, so `count()` gives **3** (as a `long`).

### Q28. Group a list of words by the number of letters in each word.

**The problem:** Group a list of words by the number of letters in each word.

**Example:** `date, apple, banana -> {4=[date], 5=[apple], 6=[banana]}`

**Interviewer may then ask:** What is the key type? -> Integer, taken from String::length.

```java
Map<Integer, List<String>> wordsByLength = fruits.stream().distinct().collect(Collectors.groupingBy(String::length));
print("Q28 by length", wordsByLength);
```

**How it works, step by step**

`groupingBy(String::length)` uses the word length as the key. After `distinct()`: banana(6), apple(5), cherry(6), date(4) → `{4=[date], 5=[apple], 6=[banana, cherry]}`.

### Q29. Sort words by length, shortest first.

**The problem:** Sort words by length, shortest first. Words of equal length must be in alphabetical order.

**Example:** `banana, date, apple -> [date, apple, banana]`

**Interviewer may then ask:** How do you add a second sort rule? -> thenComparing().

```java
List<String> sortedByLength =
        fruits.stream()
                .distinct()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
print("Q29 sort by length", sortedByLength);
```

**How it works, step by step**

A **comparator** is a rule for ordering two items.
1. `comparingInt(String::length)`: shorter first.
2. `thenComparing(naturalOrder())`: only when lengths tie, use alphabetical order.

Result: `[date, apple, banana, cherry]`. banana and cherry both have 6 letters, so b comes before c.

### Q30. Join all words into one upper case string separated by commas and wrapped in square brackets.

**The problem:** Join all words into one upper case string separated by commas and wrapped in square brackets.

**Example:** `a, b -> [A, B]`

**Interviewer may then ask:** Why not + in a loop? -> Each step creates a new String.

```java
    String joinedFruits =
            fruits.stream()
                    .map(String::toUpperCase)
                    .collect(Collectors.joining(", ", "[", "]"));
    print("Q30 joining", joinedFruits);
}

static String sortLetters(String word) {
    return word.chars()
            .sorted()
            .mapToObj(c -> String.valueOf((char) c))
            .collect(Collectors.joining());
```

**How it works, step by step**

1. `map(String::toUpperCase)`: `banana` → `BANANA`.
2. `joining(", ", "[", "]")` takes three texts: what goes **between** items, what goes **before** everything, and what goes **after**.

Result: `[BANANA, APPLE, CHERRY, APPLE, DATE]`. The repeated apple stays because there is no `distinct()`.

## Section C: Employees (asked in almost every interview)

### Q31. You have a list of employees.

**The problem:** You have a list of employees. Return the names of those whose salary is above 75,000.

**Example:** `Sample data -> [Amit, Neha, John, Priya, Karan]`

**Interviewer may then ask:** Does the order of filter and map matter? -> Yes, after map you no longer have the salary.

```java
List<String> highEarners =
        employees.stream()
                .filter(e -> e.getSalary() > 75000)
                .map(Employee::getName)
                .collect(Collectors.toList());
print("Q31 salary > 75000", highEarners);
```

**How it works, step by step**

1. `filter(e -> e.getSalary() > 75000)` lets whole employee objects through: Amit, Neha, John, Priya, Karan.
2. `map(Employee::getName)` swaps each object for its name.
3. Collect into a list.

Order matters: after `map` you only have names, so there is no salary left to test.

### Q32. Find the employee who has the highest salary in the company.

**The problem:** Find the employee who has the highest salary in the company.

**Example:** `Sample data -> Neha`

**Interviewer may then ask:** Why does max() return Optional? -> The stream could be empty.

```java
Employee highestPaid =
        employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .get();
print("Q32 highest paid", highestPaid);
```

**How it works, step by step**

`comparingDouble(Employee::getSalary)` tells `max` to judge employees by salary. The answer is the whole `Employee` (Neha), not just the number. It prints as her name because `toString()` returns the name.

### Q33. Find the second highest salary.

**The problem:** Find the second highest salary. If two employees share the top salary, it still counts once.

**Example:** `120000, 105000, ... -> 105000`

**The idea:** distinct() matters: two people may share the top salary.

**Interviewer may then ask:** What happens without distinct()? -> A repeated top salary is returned again.

```java
Optional<Double> secondHighestSalary = nthHighestSalary(employees, 2);
print("Q33 second highest salary", secondHighestSalary);
```

**How it works, step by step**

This calls the shared helper `nthHighestSalary(employees, 2)`:
1. `map` to salaries: 90000, 120000, 50000, 65000, 80000, 80000, 105000
2. `distinct` removes the second 80000
3. sort high to low: 120000, 105000, 90000, ...
4. `skip(n - 1)` = skip 1
5. `findFirst` → **105000**

### Q34. Write a reusable method that returns the Nth highest salary for any N.

**The problem:** Write a reusable method that returns the Nth highest salary for any N.

**Example:** `N=3 -> 90000, N=20 -> empty`

**The idea:** It returns Optional, because N may be larger than the data.

**Interviewer may then ask:** Why return Optional? -> N can be larger than the number of different salaries.

```java
Optional<Double> thirdHighestSalary = nthHighestSalary(employees, 3);
print("Q34 3rd highest salary", thirdHighestSalary);
Optional<Double> twentiethHighestSalary = nthHighestSalary(employees, 20);
print("Q34 20th highest salary", twentiethHighestSalary);
```

**How it works, step by step**

The same helper with a different `n`. `n = 3` skips two and returns 90000. `n = 20` skips more values than exist, so there is nothing left and you get `Optional.empty` instead of a crash. Writing one method with a parameter is better than three copies.

### Q35. Several employees may earn the same amount.

**The problem:** Several employees may earn the same amount. Return ALL employees who earn the second highest salary, not just one.

**Example:** `Sample data -> [Karan]`

**The idea:** Group by salary in reverse order, then take the second group.

**Interviewer may then ask:** Why a TreeMap with reverseOrder? -> Groups come out from highest to lowest salary.

```java
List<Employee> secondHighestEarners =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getSalary,
                        () -> new TreeMap<Double, List<Employee>>(Collections.reverseOrder()),
                        Collectors.toList()))
                .values().stream()
                .skip(1)
                .findFirst()
                .orElse(Collections.emptyList());
print("Q35 who earns 2nd highest", secondHighestEarners);
```

**How it works, step by step**

1. `groupingBy(getSalary, TreeMap with reverseOrder, toList())` builds `{120000=[Neha], 105000=[Karan], 90000=[Amit], 80000=[John,Priya], ...}`, highest first.
2. `.values()` gives the groups only.
3. `skip(1).findFirst()` takes the second group: `[Karan]`.
4. If there is only one salary, `orElse(emptyList())` returns an empty list.

### Q36. Group all employees by the department they work in.

**The problem:** Group all employees by the department they work in.

**Example:** `{IT=[Amit,Neha,Karan], HR=[...], ...}`

**Interviewer may then ask:** What is the SQL equivalent? -> GROUP BY department.

```java
Map<String, List<Employee>> byDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
print("Q36 by department", byDepartment);
```

**How it works, step by step**

`groupingBy(Employee::getDepartment)` creates one bucket per department name and drops each employee in:
`IT=[Amit, Neha, Karan]`, `HR=[Ravi, Sara]`, `Finance=[John, Priya]`.

### Q37. Count how many employees work in each department.

**The problem:** Count how many employees work in each department.

**Example:** `{Finance=2, HR=2, IT=3}`

**Interviewer may then ask:** Why is the value Long? -> Collectors.counting() returns Long.

```java
Map<String, Long> countByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
print("Q37 count per dept", countByDepartment);
```

**How it works, step by step**

Same buckets as Q36, but the second argument `counting()` replaces each list with its size: `{Finance=2, HR=2, IT=3}`. That second argument is called the **downstream collector**: "what to do with each bucket".

### Q38. Find the average salary paid in each department.

**The problem:** Find the average salary paid in each department.

**Example:** `{Finance=80000.0, HR=57500.0, IT=105000.0}`

**Interviewer may then ask:** What is the second argument of groupingBy? -> The downstream collector applied to each group.

```java
Map<String, Double> averageByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));
print("Q38 average per dept", averageByDepartment);
```

**How it works, step by step**

The downstream collector is now `averagingDouble(getSalary)`.
- IT: (90000 + 120000 + 105000) / 3 = 105000
- HR: (50000 + 65000) / 2 = 57500
- Finance: (80000 + 80000) / 2 = 80000

### Q39. Find the total salary cost of each department.

**The problem:** Find the total salary cost of each department.

**Example:** `{Finance=160000.0, HR=115000.0, IT=315000.0}`

**Interviewer may then ask:** Which other collector can do this? -> toMap with Double::sum.

```java
Map<String, Double> totalByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)));
print("Q39 total per dept", totalByDepartment);
```

**How it works, step by step**

Downstream `summingDouble`: IT 315000, HR 115000, Finance 160000. Only the downstream collector differs between Q37, Q38 and Q39.

### Q40. For each department, find the employee with the highest salary.

**The problem:** For each department, find the employee with the highest salary. The result must not contain Optional.

**Example:** `{Finance=John, HR=Sara, IT=Neha}`

**The idea:** toMap with BinaryOperator.maxBy avoids the Optional that maxBy gives.

**Interviewer may then ask:** What happens on a tie? -> This code keeps the first one seen.

```java
Map<String, Employee> topByDepartment =
        employees.stream()
                .collect(Collectors.toMap(Employee::getDepartment, Function.identity(),
                        (a, b) -> a.getSalary() >= b.getSalary() ? a : b));
print("Q40 top per dept", topByDepartment);
```

**How it works, step by step**

`toMap` takes: how to make the key, how to make the value, and what to do when two entries share a key.
- key: department
- value: the employee (`Function.identity()`)
- clash rule: keep whichever earns more

Walking IT: put Amit. Neha arrives, 90000 vs 120000, keep Neha. Karan arrives, 120000 vs 105000, keep Neha.

### Q41. For each department, find the second highest salary.

**The problem:** For each department, find the second highest salary. Some departments may not have one.

**Example:** `Finance -> empty, HR -> 50000, IT -> 105000`

**The idea:** collectingAndThen = group first, then process each group. Optional.empty means the department has no second salary.

**Interviewer may then ask:** Why is Finance empty? -> Both employees earn 80000.

```java
Map<String, Optional<Double>> secondSalaryByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.toList(),
                                list -> nthHighestSalary(list, 2))));
print("Q41 2nd highest per dept", secondSalaryByDepartment);
```

**How it works, step by step**

1. Group by department.
2. `collectingAndThen(toList(), list -> nthHighestSalary(list, 2))`: for each bucket, make a list, then run the helper on just that bucket.

IT → 105000, HR → 50000, Finance → empty because its two salaries are equal and `distinct` leaves one value.

### Q42. List the three highest paid employees, highest first.

**The problem:** List the three highest paid employees, highest first.

**Example:** `Sample data -> [Neha, Karan, Amit]`

**Interviewer may then ask:** What if there are fewer than 3? -> limit() returns what exists, with no error.

```java
List<Employee> topThree =
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());
print("Q42 top 3", topThree);
```

**How it works, step by step**

1. `comparingDouble(getSalary).reversed()`: highest first.
2. `limit(3)`: keep three.

Order: Neha 120000, Karan 105000, Amit 90000.

### Q43. Sort employees by department name A to Z.

**The problem:** Sort employees by department name A to Z. Inside the same department, sort by salary from high to low.

**Example:** `Finance first, then HR, then IT`

**Interviewer may then ask:** Why not call reversed() at the end? -> It would reverse the department order too.

```java
List<Employee> sortedEmployees =
        employees.stream()
                .sorted(Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Employee::getSalary, Comparator.reverseOrder()))
                .collect(Collectors.toList());
print("Q43 two level sort", sortedEmployees);
```

**How it works, step by step**

1. `comparing(Employee::getDepartment)`: Finance, HR, IT (alphabetical).
2. `thenComparing(Employee::getSalary, reverseOrder())`: inside the same department, high salary first.

Result: John, Priya, Sara, Ravi, Neha, Karan, Amit. John stays before Priya because equal items keep their original order.

### Q44. Which department has the highest average salary?

**The problem:** Which department has the highest average salary? Return only its name.

**Example:** `Sample data -> IT`

**Interviewer may then ask:** How many streams are used? -> Two: one builds the map, one scans it.

```java
String bestPaidDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
print("Q44 best paid dept", bestPaidDepartment);
```

**How it works, step by step**

Two steps.
1. Build `{Finance=80000.0, HR=57500.0, IT=105000.0}` as in Q38.
2. Stream those pairs, `max` by value, take the key: **IT**.

### Q45. List the departments that have more than two employees.

**The problem:** List the departments that have more than two employees.

**Example:** `Sample data -> [IT]`

**The idea:** Group first, then filter the map entries (like SQL HAVING).

**Interviewer may then ask:** SQL equivalent? -> GROUP BY with HAVING COUNT(*) > 2.

```java
List<String> bigDepartments =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
print("Q45 dept size > 2", bigDepartments);
```

**How it works, step by step**

1. Count per department: `{Finance=2, HR=2, IT=3}`.
2. Keep pairs where the count is above 2.
3. Keep the keys: `[IT]`.

Filtering **after** grouping is what SQL calls `HAVING`.

### Q46. For each department, count how many male and female employees it has.

**The problem:** For each department, count how many male and female employees it has.

**Example:** `{IT={F=1, M=2}, ...}`

**The idea:** A groupingBy inside a groupingBy gives a nested map.

**Interviewer may then ask:** What is the result type? -> Map<String, Map<String, Long>>.

```java
Map<String, Map<String, Long>> genderByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.groupingBy(Employee::getGender, Collectors.counting())));
print("Q46 dept and gender", genderByDepartment);
```

**How it works, step by step**

A `groupingBy` whose downstream is another `groupingBy` makes boxes inside boxes: first by department, then inside each by gender, then count.

`{Finance={F=1, M=1}, HR={F=1, M=1}, IT={F=1, M=2}}`

### Q47. Find the average age of male employees and of female employees.

**The problem:** Find the average age of male employees and of female employees.

**Example:** `{F=33.33, M=33.0}`

**Interviewer may then ask:** Return type of averagingInt? -> Double.

```java
Map<String, Double> averageAgeByGender =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.averagingInt(Employee::getAge)));
print("Q47 average age", averageAgeByGender);
```

**How it works, step by step**

Two buckets, `M` and `F`; average the ages in each.
- M: Amit 32, Ravi 29, John 41, Karan 30 → 132 / 4 = 33.0
- F: Neha 38, Sara 35, Priya 27 → 100 / 3 = 33.33

### Q48. Find the youngest and the oldest employee in the company.

**The problem:** Find the youngest and the oldest employee in the company.

**Example:** `Sample data -> Priya and John`

**Interviewer may then ask:** How to get both in one pass? -> Collectors.teeing in Java 12+, or summaryStatistics for ages only.

```java
Employee youngest = employees.stream().min(Comparator.comparingInt(Employee::getAge)).get();
print("Q48 youngest", youngest);
Employee oldest = employees.stream().max(Comparator.comparingInt(Employee::getAge)).get();
print("Q48 oldest", oldest);
```

**How it works, step by step**

`min` and `max` with the rule "compare by age". Youngest is Priya (27), oldest John (41). `get()` opens the Optional.

### Q49. Who has the most experience in the company, based on joining date?

**The problem:** Who has the most experience in the company, based on joining date?

**Example:** `Sample data -> John (2015)`

**Interviewer may then ask:** Does LocalDate work with comparing()? -> Yes, it is Comparable.

```java
Employee mostSenior =
        employees.stream()
                .min(Comparator.comparing(Employee::getJoiningDate))
                .get();
print("Q49 most senior", mostSenior);
```

**How it works, step by step**

`LocalDate` is Java's date type, and earlier dates count as "smaller". So `min` by joining date finds the longest-serving person: John, 2015-05-05.

### Q50. List the employees who joined after the year 2020.

**The problem:** List the employees who joined after the year 2020.

**Example:** `Sample data -> [Ravi, Priya, Karan]`

**Interviewer may then ask:** How to filter by an exact date? -> getJoiningDate().isAfter(date).

```java
List<Employee> recentJoiners =
        employees.stream()
                .filter(e -> e.getJoiningDate().getYear() > 2020)
                .collect(Collectors.toList());
print("Q50 joined after 2020", recentJoiners);
```

**How it works, step by step**

For each employee: take the joining date, take its year, keep if greater than 2020. Ravi (2022), Priya (2023), Karan (2021).

### Q51. Group employee names by city, with the cities in alphabetical order.

**The problem:** Group employee names by city, with the cities in alphabetical order.

**Example:** `{Bangalore=[Neha,John], Chennai=[...], Pune=[...]}`

**The idea:** TreeMap keeps keys sorted. mapping() turns Employee into name.

**Interviewer may then ask:** What does mapping() do? -> Changes each item before it is collected.

```java
Map<String, List<String>> namesByCity =
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity, TreeMap::new,
                        Collectors.mapping(Employee::getName, Collectors.toList())));
print("Q51 by city", namesByCity);
```

**How it works, step by step**

`groupingBy` with three arguments:
1. key: city
2. `TreeMap::new`: keep cities alphabetical
3. `mapping(getName, toList())`: store the name, not the whole employee

`{Bangalore=[Neha, John], Chennai=[Sara, Priya], Pune=[Amit, Ravi, Karan]}`

### Q52. Convert the employee list into a Map from employee id to name.

**The problem:** Convert the employee list into a Map from employee id to name.

**Example:** `{1=Amit, 2=Neha, ...}`

**The idea:** toMap throws IllegalStateException on a duplicate key unless you pass a merge function.

**Interviewer may then ask:** What if two employees had the same id? -> IllegalStateException without a merge function.

```java
Map<Integer, String> namesById =
        employees.stream()
                .collect(Collectors.toMap(Employee::getId, Employee::getName));
print("Q52 id -> name", namesById);
```

**How it works, step by step**

`toMap(Employee::getId, Employee::getName)`: the id is the key, the name is the value → `{1=Amit, 2=Neha, ...}`. Ids are unique, so no clash rule is needed. If two ids matched, this version would throw `IllegalStateException`.

### Q53. Get the minimum, maximum, total, average and count of salaries in a single pass.

**The problem:** Get the minimum, maximum, total, average and count of salaries in a single pass.

**Example:** `count=7, min=50000, max=120000`

**Interviewer may then ask:** Why is one pass better? -> The data is read once instead of five times.

```java
DoubleSummaryStatistics stats = employees.stream()
        .collect(Collectors.summarizingDouble(Employee::getSalary));
print("Q53 statistics", stats);
```

**How it works, step by step**

`summarizingDouble` returns one object holding five answers, gathered in a single pass: `getCount()`, `getSum()`, `getMin()`, `getAverage()`, `getMax()`.

### Q54. Find the employees who earn more than the company average salary.

**The problem:** Find the employees who earn more than the company average salary.

**Example:** `Sample data -> [Amit, Neha, Karan]`

**The idea:** Calculate the average once, not inside the filter.

**Interviewer may then ask:** Why compute the average outside the filter? -> Inside, it would be recalculated for every employee: O(n^2).

```java
double average = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
List<Employee> aboveAverage =
        employees.stream()
                .filter(e -> e.getSalary() > average)
                .collect(Collectors.toList());
print("Q54 above average", aboveAverage);
```

**How it works, step by step**

1. First compute the average: 590000 / 7 ≈ 84285.7.
2. Then keep employees above it: Amit, Neha, Karan.

The variable `average` is used inside the lambda, so Java requires that it is never reassigned.

### Q55. The company gives IT a 10 percent raise.

**The problem:** The company gives IT a 10 percent raise. Return each IT name with the new salary, without changing the Employee objects.

**Example:** `Amit=99000, Neha=132000, Karan=115500`

**The idea:** Streams should not modify the source, so build a new result.

**Interviewer may then ask:** Why not use a setter in forEach? -> It changes the source data and is unsafe in parallel.

```java
    Map<String, Long> salaryAfterRaise =
            employees.stream()
                    .filter(e -> "IT".equals(e.getDepartment()))
                    .collect(Collectors.toMap(Employee::getName, e -> Math.round(e.getSalary() * 1.10),
                            (a, b) -> a, LinkedHashMap::new));
    print("Q55 IT after raise", salaryAfterRaise);
}

static Optional<Double> nthHighestSalary(List<Employee> employees, int n) {
    return employees.stream()
            .map(Employee::getSalary)
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(n - 1L)
            .findFirst();
```

**How it works, step by step**

1. Keep IT only. `"IT".equals(x)` is written this way round so a `null` department cannot crash it.
2. Build a map: name → `Math.round(salary * 1.10)`.
3. `(a, b) -> a` handles duplicate names; `LinkedHashMap::new` keeps order.

`{Amit=99000, Neha=132000, Karan=115500}`

## Section D: flatMap and Orders

`map` on a list of lists gives a stream of lists. `flatMap` opens each list and pours everything into one stream.

### Q56. You have a list of lists of numbers.

**The problem:** You have a list of lists of numbers. Convert it into one flat list.

**Example:** `[[1,2],[3,4],[5]] -> [1,2,3,4,5]`

**The idea:** map would give a stream of lists. flatMap opens each list.

**Interviewer may then ask:** map vs flatMap? -> map gives a stream of lists, flatMap a stream of numbers.

```java
List<Integer> flattened =
        Stream.of(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5))
                .flatMap(List::stream)
                .collect(Collectors.toList());
print("Q56 flatten", flattened);
```

**How it works, step by step**

`Stream.of(list, list, list)` is a stream of **three lists**. `flatMap(List::stream)` opens each one and pours its numbers onto a single belt: `1,2,3,4,5`.

With `map` instead you would get three separate streams, not numbers.

### Q57. Each order contains several items.

**The problem:** Each order contains several items. List every distinct item ordered by anyone, in alphabetical order.

**Example:** `[Keyboard, Laptop, Laptop bag, Mouse, Pen]`

**Interviewer may then ask:** Why flatMap here? -> Each order holds a list of items.

```java
List<String> uniqueItems =
        orders.stream()
                .flatMap(o -> o.getItems().stream())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
print("Q57 unique items", uniqueItems);
```

**How it works, step by step**

1. Each order has its own item list. `flatMap(o -> o.getItems().stream())` produces: Laptop bag, Mouse, Laptop, Mouse, Keyboard, Pen.
2. `distinct()` removes the second Mouse.
3. `sorted()` → `[Keyboard, Laptop, Laptop bag, Mouse, Pen]`

### Q58. A customer can place many orders.

**The problem:** A customer can place many orders. Find the total amount spent by each customer.

**Example:** `Asha: 1200 + 700 = 1900`

**Interviewer may then ask:** Is HashMap order guaranteed? -> No.

```java
Map<String, Double> totalByCustomer =
        orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer,
                        Collectors.summingDouble(Order::getAmount)));
print("Q58 total per customer", totalByCustomer);
```

**How it works, step by step**

Group orders by customer name, and add up `getAmount` in each group: Asha 1900, Vikram 55000, Meera 300.

### Q59. Find the customer who has spent the most money across all their orders.

**The problem:** Find the customer who has spent the most money across all their orders.

**Example:** `Sample data -> Vikram`

**Interviewer may then ask:** Why not max() on the orders? -> That finds the biggest single order, not the biggest total.

```java
String topCustomer =
        orders.stream()
                .collect(Collectors.toMap(Order::getCustomer, Order::getAmount, Double::sum))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
print("Q59 top customer", topCustomer);
```

**How it works, step by step**

1. `toMap(customer, amount, Double::sum)`: when a customer repeats, **add** the two amounts.
2. Stream the pairs and take the max by value.

Vikram wins with 55000.

### Q60. For each customer, list the different items they bought, sorted by name.

**The problem:** For each customer, list the different items they bought, sorted by name.

**Example:** `Asha -> [Keyboard, Laptop bag, Mouse]`

**The idea:** flatten the (customer, item) pairs first, then group.

**Interviewer may then ask:** Java 9 way? -> Collectors.flatMapping.

```java
Map<String, TreeSet<String>> itemsByCustomer =
        orders.stream()
                .flatMap(o -> o.getItems().stream()
                        .map(item -> new AbstractMap.SimpleEntry<>(o.getCustomer(), item)))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toCollection(TreeSet::new))));
print("Q60 items per customer", itemsByCustomer);
```

**How it works, step by step**

A `flatMap` loses track of which customer an item came from, so first glue them together.
1. For every item, make a pair `(customer, item)` using `SimpleEntry`, a ready-made two-value holder.
2. Group the pairs by their key (customer).
3. `mapping(Entry::getValue, toCollection(TreeSet::new))`: keep only the item, in a sorted set with no repeats.

`Asha=[Keyboard, Laptop bag, Mouse]`

### Q61. Find the item that appears in the largest number of order lines.

**The problem:** Find the item that appears in the largest number of order lines.

**Example:** `Sample data -> Mouse`

**Interviewer may then ask:** How to get the top 3? -> Sort entries by value in reverse and limit(3).

```java
String popularItem =
        orders.stream()
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");
print("Q61 popular item", popularItem);
```

**How it works, step by step**

Flatten all items, count each (`Mouse=2`, others 1), then take the pair with the largest count: **Mouse**.

### Q62. You have a map of subject to marks.

**The problem:** You have a map of subject to marks. Sort it by marks from high to low.

**Example:** `{Math=70, Science=90} -> {Science=90, Math=70}`

**The idea:** A LinkedHashMap is needed to remember the sorted order.

**Interviewer may then ask:** Why can't the result be a HashMap? -> It would lose the sorted order.

```java
Map<String, Integer> marks = new LinkedHashMap<>();
marks.put("Math", 70);
marks.put("Science", 90);
marks.put("English", 80);
Map<String, Integer> sortedMarks =
        marks.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
print("Q62 sort map by value", sortedMarks);
```

**How it works, step by step**

A map has no sort method, so:
1. Turn it into a stream of pairs.
2. Sort pairs by value, high to low.
3. Rebuild a `LinkedHashMap`, which remembers insertion order.

`{Math=70, Science=90, English=80}` → `{Science=90, English=80, Math=70}`

### Q63. Given an array, find all pairs of elements whose sum is 10.

**The problem:** Given an array, find all pairs of elements whose sum is 10. Do not pair an element with itself.

**Example:** `{2,8,3,7} -> (2,8), (3,7)`

**The idea:** j starts after i, so no pair is repeated.

**Interviewer may then ask:** Complexity? -> O(n^2). A set of seen values can make it O(n).

```java
int[] values = {2, 8, 3, 7, 5, 5};
List<String> pairs =
        IntStream.range(0, values.length)
                .boxed()
                .flatMap(i -> IntStream.range(i + 1, values.length)
                        .filter(j -> values[i] + values[j] == 10)
                        .mapToObj(j -> "(" + values[i] + "," + values[j] + ")"))
                .collect(Collectors.toList());
print("Q63 pairs for 10", pairs);
```

**How it works, step by step**

This is two nested loops written with streams.
- Outer: `i` goes over every index.
- Inner: `j` starts at `i + 1`, so each pair is checked once and an element never pairs with itself.
- Keep `j` when `values[i] + values[j] == 10`, and format it as text.

On `{2,8,3,7,5,5}`: `(2,8)`, `(3,7)`, `(5,5)`.

## Section E: Advanced (senior level)

### Q64. The interviewer asks: what is printed here, and why are 3 and 4 never read?

**The problem:** The interviewer asks: what is printed here, and why are 3 and 4 never read? Explain lazy evaluation.

**Example:** `Only 1 and 2 are read`

**The idea:** Nothing is printed until the terminal step, and each element goes through the whole pipeline before the next one starts.

**Interviewer may then ask:** What starts the pipeline? -> The terminal operation, findFirst().

```java
Stream<Integer> pipeline = Stream.of(1, 2, 3, 4)
        .peek(x -> System.out.println("Q64 read " + x))
        .filter(x -> x % 2 == 0);
System.out.println("Q64 pipeline built, nothing has run yet");
pipeline.findFirst();        // stops after 2, so 3 and 4 are never read
```

**How it works, step by step**

`peek` prints each item as it passes. The output is:
```
Q64 pipeline built, nothing has run yet
Q64 read 1
Q64 read 2
```
The message comes first, proving that building a pipeline runs nothing. `findFirst` then pulls item 1 (odd, rejected), then item 2 (even, done). Items 3 and 4 are never touched.

### Q65. What happens if you call a terminal operation twice on the same stream?

**The problem:** What happens if you call a terminal operation twice on the same stream?

**Example:** `The second call throws IllegalStateException`

**The idea:** It throws IllegalStateException.

**Interviewer may then ask:** Fix? -> Create a new stream from the source.

```java
Stream<String> once = Stream.of("a", "b");
once.count();
try {
    once.count();
} catch (IllegalStateException e) {
    print("Q65 reuse", "IllegalStateException");
}
```

**How it works, step by step**

A stream is like a one-time ticket. The first `count()` uses it up. The second throws `IllegalStateException`, which the `try / catch` block traps so the program keeps running.

### Q66. You need to run the same pipeline more than once.

**The problem:** You need to run the same pipeline more than once. How can you avoid rewriting it?

**Example:** `count 3, first "a"`

**The idea:** Use a Supplier: it creates a new stream on every get().

**Interviewer may then ask:** Are the results cached? -> No, the work runs again on each get().

```java
Supplier<Stream<String>> supplier = () -> Stream.of("a", "b", "c");
String supplierResult = supplier.get().count() + " and " + supplier.get().findFirst().get();
print("Q66 supplier", supplierResult);
```

**How it works, step by step**

`Supplier<Stream<String>>` is a recipe: `() -> Stream.of("a","b","c")`. Every `supplier.get()` cooks a **new** stream, so you can count with one and find the first with another: `3 and a`.

### Q67. Filter conditions are chosen at run time.

**The problem:** Filter conditions are chosen at run time. Combine two conditions without writing one long lambda.

**Example:** `IT AND salary > 100000 -> [Neha, Karan]`

**The idea:** Predicates can be joined with and(), or(), negate().

**Interviewer may then ask:** Other methods? -> or() and negate().

```java
Predicate<Employee> inIt = e -> "IT".equals(e.getDepartment());
Predicate<Employee> wellPaid = e -> e.getSalary() > 100000;
List<Employee> itAndWellPaid =
        employees.stream()
                .filter(inIt.and(wellPaid))
                .collect(Collectors.toList());
print("Q67 IT and well paid", itAndWellPaid);
```

**How it works, step by step**

A `Predicate<Employee>` is a named yes/no question.
- `inIt`: is the person in IT?
- `wellPaid`: salary above 100000?

`inIt.and(wellPaid)` asks both. Neha and Karan pass.

### Q68. Write a custom Collector that joins names with a pipe symbol, and explain its four parts.

**The problem:** Write a custom Collector that joins names with a pipe symbol, and explain its four parts.

**Example:** `Amit|Neha|Ravi`

**The idea:** A collector has: supplier, accumulator, combiner, finisher. The combiner is used by parallel streams.

**Interviewer may then ask:** When is the combiner called? -> When a parallel stream merges partial results.

```java
Collector<String, ?, String> pipeJoin = Collector.of(
        StringBuilder::new,
        (builder, name) -> builder.append(builder.length() == 0 ? "" : "|").append(name),
        (left, right) -> left.length() == 0 ? right
                : right.length() == 0 ? left : left.append('|').append(right),
        StringBuilder::toString);
String joinedNames = employees.stream().map(Employee::getName).collect(pipeJoin);
print("Q68 custom collector", joinedNames);
```

**How it works, step by step**

`Collector.of` takes four instructions:
1. **supplier** `StringBuilder::new`: start with an empty text.
2. **accumulator**: add a name, with `|` in front unless it is the first.
3. **combiner**: when a parallel run produces two partial texts, join them with `|`.
4. **finisher** `StringBuilder::toString`: convert to a `String`.

Result: `Amit|Neha|Ravi|Sara|John|Priya|Karan`.

### Q69. Keep only one employee for each city, the first one found.

**The problem:** Keep only one employee for each city, the first one found. distinct() cannot do this, explain why.

**Example:** `Sample data -> [Amit, Neha, Sara]`

**The idea:** distinct() uses equals() on the whole object, so use toMap instead.

**Interviewer may then ask:** Alternative? -> Override equals/hashCode, but that changes equality everywhere.

```java
Collection<Employee> onePerCity =
        employees.stream()
                .collect(Collectors.toMap(Employee::getCity, Function.identity(),
                        (first, second) -> first, LinkedHashMap::new))
                .values();
print("Q69 one per city", onePerCity);
```

**How it works, step by step**

`toMap` with city as key and the clash rule `(first, second) -> first` keeps the first person per city: Amit (Pune), Neha (Bangalore), Sara (Chennai). `LinkedHashMap` keeps the order cities appeared.

### Q70. You must save 10 records in batches of 3.

**The problem:** You must save 10 records in batches of 3. Split the list using streams.

**Example:** `[[1,2,3],[4,5,6],[7,8,9],[10]]`

**The idea:** Useful for bulk database inserts or API calls.

**Interviewer may then ask:** Is subList a copy? -> No, it is a view of the original list.

```java
List<Integer> data = IntStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
int size = 3;
List<List<Integer>> batches =
        IntStream.range(0, (data.size() + size - 1) / size)
                .mapToObj(i -> data.subList(i * size, Math.min((i + 1) * size, data.size())))
                .collect(Collectors.toList());
print("Q70 batches", batches);
```

**How it works, step by step**

10 items in groups of 3.
- Number of groups: `(10 + 3 - 1) / 3 = 4` (this rounds up).
- Group `i` runs from `i * 3` to `min((i+1) * 3, 10)`.

i=0: positions 0-2, i=1: 3-5, i=2: 6-8, i=3: 9 only → `[[1,2,3],[4,5,6],[7,8,9],[10]]`.

### Q71. A list may contain null values.

**The problem:** A list may contain null values. Process it without getting a NullPointerException.

**Example:** `[a, null, b] -> [a, b]`

**Interviewer may then ask:** Java 9 helper? -> Stream.ofNullable for a single value that may be null.

```java
List<String> nonNullValues =
        Stream.of("a", null, "b")
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
print("Q71 skip nulls", nonNullValues);
```

**How it works, step by step**

`Objects::nonNull` is true for anything that is not `null`, so `["a", null, "b"]` becomes `["a","b"]`. Calling a method on `null` is what causes `NullPointerException`.

### Q72. Find an employee by id and return the city, or "not found", without calling get().

**The problem:** Find an employee by id and return the city, or "not found", without calling get().

**Example:** `id 99 -> not found`

**Interviewer may then ask:** orElse vs orElseGet? -> orElse always evaluates its argument, orElseGet only when empty.

```java
String city =
        employees.stream()
                .filter(e -> e.getId() == 99)
                .findFirst()
                .map(Employee::getCity)
                .orElse("not found");
print("Q72 city of id 99", city);
```

**How it works, step by step**

1. Search for id 99: none.
2. `findFirst()` gives an empty Optional.
3. `map(getCity)` on an empty Optional stays empty (no crash).
4. `orElse("not found")` supplies the answer.

### Q73. Sum the numbers from 1 to 1,000,000 in parallel, and group employees using a parallel stream.

**The problem:** Sum the numbers from 1 to 1,000,000 in parallel, and group employees using a parallel stream.

**Example:** `500000500000`

**The idea:** No shared changing data. reduce needs an associative operation.

**Interviewer may then ask:** Why asLongStream()? -> The total does not fit in an int.

```java
long parallelSum = IntStream.rangeClosed(1, 1_000_000).parallel().asLongStream().sum();
print("Q73 parallel sum", parallelSum);
ConcurrentMap<String, List<Employee>> concurrent = employees.parallelStream()
        .collect(Collectors.groupingByConcurrent(Employee::getDepartment));
Set<String> departmentNames = new TreeSet<>(concurrent.keySet());
print("Q73 departments", departmentNames);
```

**How it works, step by step**

- `parallel()` splits 1..1,000,000 among CPU cores and adds the partial sums.
- `asLongStream()` switches to `long` first; the total 500000500000 is far above the `int` limit.
- `groupingByConcurrent` lets several threads fill one thread-safe map. The names inside each group may come out in any order.

### Q74. All parallel streams share one common pool.

**The problem:** All parallel streams share one common pool. How would you run a heavy one on a separate pool?

**Example:** `1..100 -> 5050`

**The idea:** By default all parallel streams share the common ForkJoinPool, so one slow task can block others. This trick is widely used but is not a documented guarantee of the Stream API.

**Interviewer may then ask:** Better option for blocking I/O? -> CompletableFuture with your own executor.

```java
ForkJoinPool pool = new ForkJoinPool(2);
try {
    int poolSum =
            pool.submit(() ->
                    IntStream.rangeClosed(1, 100).parallel().sum()).join();
    print("Q74 custom pool", poolSum);
} finally {
    pool.shutdown();
}
```

**How it works, step by step**

A **thread pool** is a fixed team of workers. Here a pool of 2 is created, the parallel sum is handed to it, `join()` waits for the answer (5050), and `finally` shuts the pool down even if something fails.

### Q75. Get count, sum, min, average and max of some numbers in one terminal operation.

**The problem:** Get count, sum, min, average and max of some numbers in one terminal operation.

**Example:** `[4,9,1,7] -> count 4, sum 21`

**Interviewer may then ask:** What if the stream is empty? -> min is Integer.MAX_VALUE and max is Integer.MIN_VALUE.

```java
IntSummaryStatistics stats = IntStream.of(4, 9, 1, 7).summaryStatistics();
print("Q75 summary", stats);
```

**How it works, step by step**

`IntStream.of(4,9,1,7).summaryStatistics()` → count 4, sum 21, min 1, average 5.25, max 9. One pass over the data gives all five.

## Section F: Theory in one line each

- **Stream:** a pipeline that processes data and stores none.
- **Intermediate vs terminal:** intermediate returns a stream and is lazy; terminal does the work.
- **Stateless vs stateful:** `filter` needs only the current item; `sorted` and `distinct` must remember earlier ones.
- **Short-circuit:** can stop early (`findFirst`, `anyMatch`, `limit`).
- **map vs flatMap:** one-to-one vs one-to-many, flattened.
- **reduce vs collect:** reduce makes a new value each step; collect fills a container.
- **findFirst vs findAny:** first in order vs any match (faster in parallel).
- **Avoid parallel when:** data is small, work blocks (database, network), order matters, or data is shared and changing.
- **forEach vs forEachOrdered:** only the second keeps order in parallel.
- **After Java 8:** `takeWhile`, `dropWhile`, `ofNullable` (9), `toUnmodifiableList` (10), `teeing` (12), `toList` and `mapMulti` (16).

---

# Part 3: Data structures and streams

## Section 1: Data structures and algorithms

### Q1. Reverse a String

**The problem:** You are given a string. Write a method that returns it reversed, without using the built-in reverse() of StringBuilder. Handle a null input.

**Example:** `"hello" -> "olleh"`

**The idea:** Walk the string from the LAST character to the FIRST and add each character to a new string.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** Why StringBuilder and not "result = result + c"? -> Strings are immutable. Each + creates a new String object (slow). StringBuilder changes the same object (fast).

```java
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
```

**How it works, step by step**

For `"hello"` the loop starts at position 4 and counts down: append `o`, `l`, `l`, `e`, `h` → `olleh`. Positions start at 0, so the last one is `length() - 1`. The `null` check comes first because calling a method on `null` crashes.

### Q2. Check Palindrome

**The problem:** Given a string, check whether it reads the same from both ends. Ignore upper/lower case and spaces, and do not build a reversed copy.

**Example:** `"madam" -> true, "hello" -> false`

**The idea:** Compare first char with last, second with second-last, and so on. If any pair is different, it is NOT a palindrome.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "What about 'Madam' or 'A man a plan'?" -> Convert to lower case and remove spaces first (done below).

```java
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
```

**How it works, step by step**

`"Race car"` → lower case, spaces removed → `racecar`. Compare positions 0 and 6 (r,r), 1 and 5 (a,a), 2 and 4 (c,c). The fingers meet in the middle → true. `return false` leaves immediately at the first mismatch.

### Q3. Check Prime Number

**The problem:** Given an integer n, return true if it is a prime number and false otherwise. It should be efficient for large values, and handle 0, 1 and negative numbers.

**Example:** `17 -> true, 15 -> false`

**The idea:** A prime is only divisible by 1 and itself. We try dividing by 2, 3, 4 ... up to the square root of n. If nothing divides it, it is prime. Why square root? If n = a * b, one of a or b is always <= sqrt(n).

**Speed:** O(sqrt n) Space : O(1)

**Interviewer may then ask:** "Can you skip more divisors?" -> Check 2 first, then only odd numbers.

```java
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
```

**How it works, step by step**

`17`: try 2, 3, 4 (5 > 17/5 = 3, so stop). None divides it → prime. `15`: 3 divides it → false.

### Q4. Fibonacci Series

**The problem:** Print the first n terms of the Fibonacci series without using recursion, using constant extra variables.

**Example:** `5 terms -> 0 1 1 2 3`

**The idea:** Every number = sum of the previous two. Keep two variables.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "Why is recursion slow here?" -> fib(5) calls fib(4) and fib(3); fib(4) calls fib(3) again... The same work is repeated again and again (O(2^n)).

```java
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
```

**How it works, step by step**

| step | added to list | previous | current |
|---|---|---|---|
| 1 | 0 | 1 | 1 |
| 2 | 1 | 1 | 2 |
| 3 | 1 | 2 | 3 |
| 4 | 2 | 3 | 5 |

`next` is a temporary holder so the old values are not lost while shifting.

### Q5. Factorial

**The problem:** Write a method to find the factorial of a non-negative number n using a loop, and tell where it stops working.

**Example:** `5! = 5 x 4 x 3 x 2 x 1 = 120`

**The idea:** Multiply all numbers from 1 to n.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "What happens for a big n like 25?" -> long overflows after 20!. Use BigInteger for bigger values.

```java
static long factorial(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) {
        result = result * i;
    }
    return result;
}
```

**How it works, step by step**

`result` starts at 1 and is multiplied by 2, 3, 4, 5 → 120. For 0 or 1 the loop never runs and 1 is returned.

### Q6. Second Largest Number in an Array

**The problem:** Given an unsorted integer array, find the second largest distinct value in a single pass, without sorting.

**Example:** `{10, 5, 8, 20, 15} -> 15`

**The idea:** Keep two boxes: "largest" and "secondLargest". Go through the array once and update the boxes when you find a bigger number.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "Can you do it by sorting?" -> Yes, but sorting is O(n log n). One loop is faster.

```java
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
```

**How it works, step by step**

`{10,5,8,20,15}` as (largest, second): 10 → (10, MIN); 5 → (10,5); 8 → (10,8); 20 → (20,10); 15 → (20,**15**). `Integer.MIN_VALUE` is the smallest possible int, a safe starting point.

### Q7. Remove Duplicates from an Array

**The problem:** An array contains repeated values. Return a new array without duplicates, keeping the order in which values first appear.

**Example:** `{1, 2, 2, 3, 4, 4, 5} -> {1, 2, 3, 4, 5}`

**The idea:** A Set never keeps duplicates. LinkedHashSet also keeps the original order.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "HashSet vs LinkedHashSet vs TreeSet?" -> HashSet: no order. LinkedHashSet: insertion order. TreeSet: sorted.

```java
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
```

**How it works, step by step**

The set receives 1,2,2,3,4,4,5 and silently ignores the repeats. An array has a fixed size, so it is created only after the set's size is known, then filled using `index`.

### Q8. Two Sum   (asked very often)

**The problem:** Given an array and a target, return the indexes of the two elements that add up to the target. You cannot use the same element twice. Do better than O(n

**Example:** `{2, 7, 11, 15}, target 9 -> indexes [0, 1] because 2 + 7 = 9`

**The idea:** For each number, the partner we need is (target - number). Keep a map of numbers we have already seen. If the partner is in the map, we are done.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "What is the brute force?" -> Two nested loops checking every pair: O(n^2). The map makes it O(n).

```java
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
```

**How it works, step by step**

`{2,7,11,15}`, target 9. i=0: need 7, map empty, store `2→0`. i=1: need 2, it is in the map at position 0 → `[0,1]`. Looking before storing means an element is never paired with itself.

### Q9. Check Anagram

**The problem:** Given two strings, check whether one can be made by rearranging all the letters of the other. Ignore case.

**Example:** `"listen" and "silent" -> true`

**The idea:** Two words are anagrams if they use the same letters the same number of times. Sort both and compare.

**Speed:** O(n log n) Space : O(n)

**Interviewer may then ask:** "Can you do better than sorting?" -> Yes. Count letters in an int[26] array: O(n).

```java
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
```

**How it works, step by step**

`"listen"` and `"silent"` both sort to `eilnst`. `Arrays.sort` reorders the character array, and `Arrays.equals` compares them item by item (`==` would only ask whether they are the same object).

### Q10. Count Frequency of Each Character

**The problem:** Given a string, count how many times each character occurs and print them in the order they first appear.

**Example:** `"hello" -> {h=1, e=1, l=2, o=1}`

**The idea:** Use a map. If the letter is new put 1, else add 1 to its count.

**Speed:** O(n) Space : O(k) (k = number of different letters)

**Interviewer may then ask:** "HashMap vs LinkedHashMap vs TreeMap?" -> HashMap: no order. LinkedHashMap: insertion order. TreeMap: sorted by key.

```java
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
```

**How it works, step by step**

`"hello"`: `{h=1}` → `{h=1,e=1}` → `{h=1,e=1,l=1}` → `l=2` → `o=1`.

### Q11. Sort an array of 0s, 1s and 2s

**The problem:** An array contains only 0s, 1s and 2s. Sort it in place in linear time without calling any sort method.

**Example:** `{2, 0, 1, 2, 0, 1} -> {0, 0, 1, 1, 2, 2}`

**The idea:** Easy way - count how many 0s, 1s, 2s there are, then write them back in order.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "Can you do it in ONE pass?" -> Yes, the Dutch National Flag algorithm using three pointers (low, mid, high). Mention it, explain only if asked.

```java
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
```

**How it works, step by step**

`{2,0,1,2,0,1}`: counts are two of each. The three loops write `0 0`, then `1 1`, then `2 2` over the same array. `numbers[index++] = 0` writes and then moves to the next slot.

### Q12. Find the Missing Number (1 to n)

**The problem:** An array holds n - 1 distinct numbers taken from 1 to n. Find the one missing number using no extra collection.

**Example:** `{1, 2, 4, 5}, n = 5 -> 3`

**The idea:** Sum of 1..n is n * (n + 1) / 2. Subtract the sum of the array. What is left is the missing number.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "What if n is very large?" -> The sum can overflow int; use long or XOR.

```java
static int missingNumber(int[] numbers, int n) {
    int expectedSum = n * (n + 1) / 2;
    int actualSum = 0;
    for (int number : numbers) {
        actualSum += number;
    }
    return expectedSum - actualSum;
}
```

**How it works, step by step**

n=5: expected `5*6/2 = 15`; actual `1+2+4+5 = 12`; missing **3**.

### Q13. Maximum Subarray Sum (Kadane's Algorithm)

**The problem:** Given an array with positive and negative numbers, find the largest sum of any continuous subarray. It must also work when all numbers are negative.

**Example:** `{-2, 1, -3, 4, -1, 2, 1, -5, 4} -> 6 (subarray 4, -1, 2, 1)`

**The idea:** Walk through the array keeping a running sum. If the running sum becomes negative, throw it away and start again from the next number (a negative sum can only hurt). Remember the best sum seen.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "How to return the subarray itself?" -> Track the start and end index when the best sum changes.

```java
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
```

**How it works, step by step**

`{-2,1,-3,4,-1,2,1,-5,4}`:

| number | running | best |
|---|---|---|
| -2 | -2 → reset 0 | -2 |
| 1 | 1 | 1 |
| -3 | -2 → reset 0 | 1 |
| 4 | 4 | 4 |
| -1 | 3 | 4 |
| 2 | 5 | 5 |
| 1 | 6 | **6** |
| -5 | 1 | 6 |
| 4 | 5 | 6 |

### Q14. Valid Parentheses

**The problem:** Given a string of brackets (), {} and [], check that every bracket is closed by the same type and in the correct order.

**Example:** `"()[]{}" -> true, "(]" -> false`

**The idea:** Use a stack. Push every opening bracket. For a closing bracket, the top of the stack must be its pair. At the end the stack must be empty.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Why a stack?" -> The LAST opened bracket must be the FIRST one closed (LIFO).

```java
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
```

**How it works, step by step**

`"{[]}"`: push `{`, push `[`, see `]` → pop `[`, matches; see `}` → pop `{`, matches; stack empty → true. `"(]"` pops `(` for `]` → false. `"(("` ends with items left → false. The code assumes the text holds only brackets.

### Q15. Merge Two Sorted Arrays

**The problem:** You have two arrays that are already sorted. Combine them into one sorted array in O(n + m), without calling sort.

**Example:** `{1, 3, 5} + {2, 4, 6} -> {1, 2, 3, 4, 5, 6}`

**The idea:** Put one finger on the start of each array. Take the smaller value, move that finger. When one array ends, copy the rest.

**Speed:** O(n + m) Space : O(n + m)

**Interviewer may then ask:** "Merge in place when the first array has spare room?" -> Fill it from the back.

```java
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
```

**How it works, step by step**

`i`, `j`, `k` are positions in the first, second and result arrays. {1,3,5} and {2,4,6}: take 1, 2, 3, 4, 5; the first array is finished, so the last `while` copies 6.

### Q16. First Non-Repeating Character

**The problem:** Find the first character in a string that occurs only once. Return a marker if there is none.

**Example:** `"swiss" -> 'w'`

**The idea:** Count every letter, then find the first letter with count 1.

**Interviewer may then ask:** "Complexity?" -> O(n) time: one pass to count and one to search.

```java
static char firstNonRepeating(String text) {
    Map<Character, Integer> count = charFrequency(text);
    for (char letter : text.toCharArray()) {
        if (count.get(letter) == 1) {
            return letter;
        }
    }
    return '-';   // none found
}
```

**How it works, step by step**

`"swiss"` counts: s=3, w=1, i=1. Walk again: `s` has 3, `w` has 1 → return `w`.

### Q17. GCD and LCM

**The problem:** Write methods to find the GCD (HCF) and the LCM of two positive integers efficiently.

**Example:** `12 and 18 -> GCD 6, LCM 36`

**The idea:** Euclid's rule: gcd(a, b) = gcd(b, a % b). Stop when b is 0. LCM = (a / GCD) * b.

**Interviewer may then ask:** "Why divide before multiplying in LCM?" -> (a / gcd) * b avoids overflow.

```java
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
```

**How it works, step by step**

`gcd(12,18)`: (12,18) → (18,12) → (12,6) → (6,0) → 6. `lcm = 12/6*18 = 36`.

### Q18. Armstrong Number

**The problem:** An Armstrong number equals the sum of its digits, each raised to the number of digits. Check whether a given number is one.

**Example:** `153 -> 1^3 + 5^3 + 3^3 = 153 -> true`

**The idea:** Take each digit, raise it to the power of the number of digits, add them all. If the total equals the number, it is Armstrong.

**Interviewer may then ask:** "Which other 3-digit ones exist?" -> 370, 371 and 407.

```java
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
```

**How it works, step by step**

`153`: digit count 3; 27 + 125 + 1 = 153. `temp` is a working copy so `number` survives for the final comparison.

### Q19. Move All Zeros to the End

**The problem:** Move all zeros in an array to the end, keeping the other elements in their original order. Do it in place.

**Example:** `{0, 1, 0, 3, 12} -> {1, 3, 12, 0, 0}`

**The idea:** Copy the non-zero numbers to the front, then fill zeros.

**Interviewer may then ask:** "Complexity?" -> O(n) time and O(1) space.

```java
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
```

**How it works, step by step**

`{0,1,0,3,12}`: copy 1, 3, 12 to positions 0, 1, 2. Then fill positions 3 and 4 with 0 → `{1,3,12,0,0}`.

### Q20. Reverse Words in a Sentence

**The problem:** Given a sentence with possibly extra spaces, reverse the order of the words but not the letters inside them.

**Example:** `"I love Java" -> "Java love I"`

**The idea:** Split into words, then read the words from the back.

**Interviewer may then ask:** "How are multiple spaces handled?" -> trim() and split("\\s+").

```java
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
```

**How it works, step by step**

`"  I love   Java "` → `trim()` removes the outer spaces, `split` gives `[I, love, Java]`. Loop from the last word, adding a space except after the final one → `Java love I`.

### Q21. Majority Element (appears more than n/2 times)

**The problem:** An array has an element that appears more than n/2 times. Find it.

**Example:** `{2, 2, 1, 1, 2, 2, 3} -> 2`

**The idea:** Count each number with a map. Return the one whose count is more than half of the array size.

**Interviewer may then ask:** "Can it be done in O(1) space?" -> Yes, the Boyer-Moore voting algorithm.

```java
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
```

**How it works, step by step**

`{2,2,1,1,2,2,3}`: counts 2→4, 1→2, 3→1. Size 7, half is 3; only 2 has more. `getOrDefault(x, 0)` means "the current count, or 0 if unseen".

### Q22. Climbing Stairs (1 or 2 steps at a time) - basic DP

**The problem:** You are climbing a staircase of n steps and can take 1 or 2 steps at a time. How many different ways can you reach the top?

**Example:** `5 stairs -> 8 ways`

**The idea:** Ways to reach stair n = ways to reach (n-1) + ways to reach (n-2). It is the Fibonacci pattern again.

**Interviewer may then ask:** "What if 3 steps are also allowed?" -> Add the previous three values.

```java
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
```

**How it works, step by step**

Stair 1: 1 way. Stair 2: 2 ways. Stair 3: 3. Stair 4: 5. Stair 5: **8**. Only the last two values are kept.

### Q23. Longest Substring Without Repeating Characters (sliding window)

**The problem:** Given a string, find the length of the longest substring that contains no repeated character.

**Example:** `"abcabcbb" -> 3 ("abc")`

**The idea:** Keep a "window" of unique letters using a Set. Move the right end forward. If the new letter is already in the window, shrink from the left until it is gone.

**Speed:** O(n) Space : O(k)

**Interviewer may then ask:** "Can the left pointer jump?" -> Yes, store each character's last index in a map.

```java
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
```

**How it works, step by step**

`abcabcbb`: window grows `a`, `ab`, `abc` (3). Next is `a`, already inside: remove the left `a`, add the new one → `bca`. It never exceeds 3. A `HashSet` answers "is it in the window?" instantly.

### Q24. Binary Search

**The problem:** Given a sorted array, find the index of a target value in O(log n) time. Return -1 if it is absent.

**Example:** `{1, 3, 5, 7, 9}, target 7 -> index 3`

**The idea:** The array MUST be sorted. Look at the middle element. Target is bigger -> search the right half. Smaller -> left half. Each step throws away half the array.

**Speed:** O(log n) Space : O(1)

**Interviewer may then ask:** "Why low + (high - low) / 2 and not (low + high) / 2?" -> low + high can overflow int for very large arrays.

```java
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
```

**How it works, step by step**

Find 7 in `{1,3,5,7,9}`: low 0, high 4, mid 2 holds 5 (too small) → low 3. mid 3 holds 7 → return 3.

### Q25. Reverse a Number, Sum of Digits, Palindrome Number

**The problem:** Without converting to a String: reverse the digits of a number, add up its digits, and check whether it is a palindrome.

**Example:** `1234 -> reverse 4321, digit sum 10. 121 is a palindrome number.`

**The idea:** number % 10 gives the LAST digit. number / 10 removes it.

**Interviewer may then ask:** "What about overflow when reversing?" -> Use long or check the limit before multiplying by 10.

```java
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
```

**How it works, step by step**

Reverse 1234: 4 → 43 → 432 → 4321. Digit sum: 4+3+2+1 = 10. A palindrome number equals its own reverse.

### Q26. Count Vowels and Consonants

**The problem:** Count how many vowels and how many consonants a sentence has, ignoring spaces, digits and symbols.

**Example:** `"Hello World" -> 3 vowels, 7 consonants`

**The idea:** Look at every letter. If it is in "aeiou" it is a vowel.

**Interviewer may then ask:** "How are upper case letters handled?" -> The text is lower cased first.

```java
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
```

**How it works, step by step**

`"Hello World"`: e, o, o are vowels (3); H, l, l, W, r, l, d are consonants (7). `Character.isLetter` skips the space. The two counts come back together in an array.

### Q27. Rotate Array to the Right by k

**The problem:** Rotate an array to the right by k positions. k may be larger than the length of the array.

**Example:** `{1,2,3,4,5,6,7}, k = 3 -> {5,6,7,1,2,3,4}`

**The idea:** The element at index i moves to index (i + k) % length. % also handles k bigger than the array length.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Can it be done in place?" -> Reverse the whole array, then reverse each of the two parts.

```java
static int[] rotateRight(int[] numbers, int k) {
    int n = numbers.length;
    int[] result = new int[n];
    for (int i = 0; i < n; i++) {
        result[(i + k) % n] = numbers[i];
    }
    return result;
}
```

**How it works, step by step**

Length 7, k=3: index 0 → 3, 4 → `(4+3)%7 = 0`. So 5,6,7 wrap to the front → `{5,6,7,1,2,3,4}`.

### Q28. Leaders in an Array (bigger than everything on its right)

**The problem:** An element is a leader if it is greater than every element to its right. Return all leaders in their original order.

**Example:** `{16, 17, 4, 3, 5, 2} -> [17, 5, 2]`

**The idea:** Walk from the RIGHT. Remember the biggest number seen so far. A number bigger than that is a leader.

**Interviewer may then ask:** "Is the last element a leader?" -> Yes, nothing is to its right.

```java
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
```

**How it works, step by step**

From the right: 2 is a leader, 5 is bigger (leader), 3 no, 4 no, 17 leader, 16 no. Collected `[2,5,17]`, reversed `[17,5,2]`.

### Q29. Reverse a Linked List (asked in almost every Java interview)

**The problem:** Given the head of a singly linked list, reverse the list in place and return the new head. Do not create new nodes.

**Example:** `1 -> 2 -> 3 -> null becomes 3 -> 2 -> 1 -> null`

**The idea:** Walk the list. For each node, point its "next" backwards to the previous node. Keep three variables: previous, current, nextNode.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "Recursive version?" -> Possible, but it uses O(n) stack space.

```java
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
```

**How it works, step by step**

Start `1→2→3`, previous = null.

| saved nextNode | current now points to | previous | current |
|---|---|---|---|
| 2 | null | 1 | 2 |
| 3 | 1 | 2 | 3 |
| null | 2 | 3 | null |

Result `3→2→1`. Saving `nextNode` first matters: once you change `current.next` the rest of the list would be lost.

### Q30. Bubble Sort

**The problem:** Implement bubble sort for an integer array, and stop early if the array is already sorted.

**Example:** `{5, 2, 9, 1} -> {1, 2, 5, 9}`

**The idea:** Repeatedly compare neighbours and swap if they are in the wrong order. The biggest value "bubbles" to the end each round. If a full round has no swap, the array is already sorted - stop.

**Speed:** O(n^2) worst, O(n) best Space : O(1)

**Interviewer may then ask:** "Which sort does Arrays.sort use?" -> Dual-pivot Quicksort for primitives, TimSort (merge-based) for objects.

```java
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
```

**How it works, step by step**

`{5,2,9,1}` round 1: 2,5,1,9. Round 2: 2,1,5,9. Round 3: 1,2,5,9. `temp` holds one value during a swap.

### Q31. Common Elements of Two Arrays

**The problem:** Given two arrays, return the values present in both. Each common value must appear only once.

**Example:** `{1,2,3,4} and {3,4,5,6} -> [3, 4]`

**The idea:** Put the first array in a Set. Check each element of the second.

**Speed:** O(n + m) Space : O(n)

**Interviewer may then ask:** "What if both arrays are sorted?" -> Use two pointers with no extra set.

```java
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
```

**How it works, step by step**

Set of first = {1,2,3,4}. Walking the second, 3 and 4 are found. The result is also a set, so repeats are recorded once.

### Q32. Find Duplicates in an Array

**The problem:** Find every value that appears more than once in an array. Report each one only once.

**Example:** `{4, 3, 2, 4, 3, 5} -> [4, 3]`

**The idea:** Remember what you have seen. If you see it again, it is a duplicate. Set.add() returns false when the value is already present.

**Interviewer may then ask:** "How does Set.add help?" -> It returns false when the value is already there.

```java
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
```

**How it works, step by step**

`{4,3,2,4,3,5}`: the second 4 and second 3 make `add` return false → `[4,3]`. `!` means "not".

### Q33. Compress a String

**The problem:** Compress a string by writing each character followed by the number of times it repeats in a row.

**Example:** `"aaabbc" -> "a3b2c1"`

**The idea:** Count how many times the same letter repeats in a row. When the letter changes, write the letter and its count.

**Interviewer may then ask:** "What if the result is longer than the input?" -> Return the original string instead.

```java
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
```

**How it works, step by step**

The loop goes one step past the end (`i <= length`) so that the last run gets written too. `aaabbc` → `a3`, `b2`, `c1`.

### Q34. Longest Common Prefix

**The problem:** Given an array of words, find the longest starting part that all of them share. Return "" if there is none.

**Example:** `2).`

**Example:** `{"flower", "flow", "flight"} -> "fl"`

**The idea:** Take the first word as the prefix. While another word does not start with it, cut the last letter off the prefix.

**Interviewer may then ask:** "Another way?" -> Compare column by column and stop at the first mismatch.

```java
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
```

**How it works, step by step**

Prefix `flower`. `flow` does not start with it → `flowe` → `flow` ✓. `flight` → `flo` → `fl` ✓ → answer `fl`.

### Q35. LRU Cache (7 years experience favourite - "design a cache")

**The problem:** Design a cache with a fixed capacity. When it is full, adding a new entry must remove the one that was used least recently. get and put should be O(1).

**Example:** `capacity 2: put 1, put 2, get 1, put 3 -> key 2 is removed LRU = Least Recently Used. When the cache is full, remove the item that was used the longest time ago.`

**The idea:** LinkedHashMap can keep items in ACCESS order (third constructor argument = true). removeEldestEntry is called after every put; returning true removes the oldest item.

**Speed:** O(1) for get and put

**Interviewer may then ask:** "How would you build it without LinkedHashMap?" -> HashMap + doubly linked list. The map gives O(1) lookup, the list gives O(1) move-to-front and remove-last.

```java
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
```

**How it works, step by step**

`extends LinkedHashMap` means the class gets all map abilities and changes one rule. After put 1, put 2, the oldest is 1. `get(1)` makes 1 the newest. `put(3)` exceeds capacity 2, so the eldest, key 2, is removed → `{1=A, 3=C}`. `<K, V>` lets it hold any key and value types.

### Q36. Group Anagrams

**The problem:** Given a list of words, group together those that are made of exactly the same letters.

**Example:** `{"eat","tea","tan","ate","nat","bat"} -> [[eat,tea,ate],[tan,nat],[bat]]`

**The idea:** Words that are anagrams become the SAME word when their letters are sorted ("eat" -> "aet"). Use the sorted word as a map key.

**Speed:** O(n * k log k) (k = word length)

**Interviewer may then ask:** "Complexity?" -> O(n x k log k) for n words of length k.

```java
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
```

**How it works, step by step**

`eat`, `tea`, `ate` sort to `aet`. If the key is new, create an empty list; then add the word. Result `[[eat,tea,ate],[tan,nat],[bat]]`.

### Q37. Print a Pyramid Pattern (TCS / Wipro love pattern questions)

**The problem:** Print a centred pyramid of stars with the given number of rows. TCS and Wipro often ask pattern questions.

**Example:** `rows = 3 -> 1, 3 and 5 stars * *** *****`

**The idea:** For row i: (rows - i) spaces, then (2 * i - 1) stars.

**Interviewer may then ask:** "How would you print it upside down?" -> Run the row loop from rows down to 1.

```java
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
```

**How it works, step by step**

rows=3: row 1 is 2 spaces + 1 star; row 2 is 1 space + 3 stars; row 3 is 0 spaces + 5 stars.

### Q38. Swap Two Numbers Without a Third Variable

**The problem:** Swap the values of two integer variables without using a third variable.

**Example:** `a = 5, b = 9 -> a = 9, b = 5`

**The idea:** a = a + b; b = a - b; a = a - b.

**Interviewer may then ask:** "Any risk?" -> a + b can overflow, but Java wraps around so the result is still right. XOR also works.

```java
static int[] swapWithoutTemp(int a, int b) {
    a = a + b;
    b = a - b;
    a = a - b;
    return new int[]{a, b};
}
```

**How it works, step by step**

a=5, b=9: a=14, b=14−9=5, a=14−5=9.

### Q39. Check if Two Strings Are Rotations of Each Other

**The problem:** Check whether the second string can be obtained by rotating the first one.

**Example:** `"abcd" and "cdab" -> true`

**The idea:** If you write the first string twice ("abcdabcd"), every rotation of it is hiding inside.

**Interviewer may then ask:** "Why check the lengths?" -> Otherwise any substring would be accepted.

```java
static boolean isRotation(String first, String second) {
    return first.length() == second.length() && (first + first).contains(second);
}
```

**How it works, step by step**

`"abcd"+"abcd" = "abcdabcd"`, which contains `cdab` → true. Without the length check, `"ab"` would also be accepted.

### Q40. Transpose a Matrix

**The problem:** Given an m x n matrix, return its transpose, an n x m matrix where rows become columns.

**Example:** `{{1,2,3},{4,5,6}} -> {{1,4},{2,5},{3,6}}`

**The idea:** Row and column swap places: result[col][row] = matrix[row][col].

**Interviewer may then ask:** "Can it be done in place?" -> Only for a square matrix, by swapping across the diagonal.

```java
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
```

**How it works, step by step**

A 2×3 matrix becomes 3×2. The value at row 0, column 2 (3) moves to row 2, column 0.

### Q41. Best Time to Buy and Sell Stock

**The problem:** You are given daily stock prices. You may buy once and sell once on a later day. Return the maximum profit, or 0 if no profit is possible.

**Example:** `{7, 1, 5, 3, 6, 4} -> 5 (buy at 1, sell at 6)`

**The idea:** Remember the cheapest price so far. For each day, check the profit if we sell today, and keep the best one.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "What if you can trade many times?" -> Add every upward step between days.

```java
static int maxProfit(int[] prices) {
    int cheapest = Integer.MAX_VALUE;
    int best = 0;
    for (int price : prices) {
        cheapest = Math.min(cheapest, price);     // best day to have bought
        best = Math.max(best, price - cheapest);  // profit if sold today
    }
    return best;
}
```

**How it works, step by step**

`{7,1,5,3,6,4}`: cheapest becomes 1 on day 2; profits then are 4, 2, **5**, 3. Best 5.

### Q42. Product of Array Except Self

**The problem:** For every position in an array, return the product of all the other elements. You may not use division.

**Example:** `{1, 2, 3, 4} -> {24, 12, 8, 6}`

**The idea:** answer = (product of everything on the left) x (everything on the right). First pass fills the left part, second pass multiplies the right part.

**Speed:** O(n) Space : O(1) extra (not counting the result)

**Interviewer may then ask:** "Why no division?" -> A zero in the array would break it.

```java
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
```

**How it works, step by step**

`{1,2,3,4}`: first pass stores left products `[1,1,2,6]`. Second pass from the right multiplies by 1, 4, 12, 24 → `[24,12,8,6]`.

### Q43. Longest Consecutive Sequence

**The problem:** Given an unsorted array, find the length of the longest run of consecutive integers. Aim for O(n).

**Example:** `{100, 4, 200, 1, 3, 2} -> 4 (1, 2, 3, 4)`

**The idea:** Put all numbers in a Set. Start counting only at the beginning of a run (when number - 1 is not in the set).

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Why is it O(n) with a loop inside a loop?" -> The inner loop only runs from the start of a run.

```java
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
```

**How it works, step by step**

Set {100,4,200,1,3,2}. 100: no 99, run length 1. 4: 3 exists, skip. 1: no 0, so count 1,2,3,4 → **4**.

### Q44. Merge Overlapping Intervals

**The problem:** You are given intervals such as meeting times. Merge all those that overlap and return the result.

**Example:** `[1,3] [2,6] [8,10] [15,18] -> [1,6] [8,10] [15,18]`

**The idea:** Sort by start. If the next interval starts before the current one ends, stretch the current one. Otherwise begin a new one.

**Speed:** O(n log n) Space : O(n)

**Interviewer may then ask:** "Do touching intervals merge?" -> Here yes, because <= is used.

```java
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
```

**How it works, step by step**

Sorted: [1,3] [2,6] [8,10] [15,18]. 2 ≤ 3, so stretch to [1,6]. 8 > 6, new interval. `clone()` copies the outer array so sorting does not reorder the caller's.

### Q45. Trapping Rain Water

**The problem:** Given bar heights, calculate how many units of rain water are trapped between the bars.

**Example:** `{0,1,0,2,1,0,1,3,2,1,2,1} -> 6`

**The idea:** Water above a bar = smaller of (tallest left, tallest right) - height. Two pointers: always move the side whose tallest wall is lower.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "Simpler version?" -> Precompute left and right maximum arrays using O(n) space.

```java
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
```

**How it works, step by step**

Picture the heights as walls. At each step the side with the smaller maximum is safe to settle, because the other side is known to be at least as tall. Water there = that maximum − the bar height. The example totals 6.

### Q46. Top K Frequent Elements

**The problem:** Return the k values that occur most frequently in an array.

**Example:** `{1,1,1,2,2,3}, k = 2 -> [1, 2]`

**The idea:** Count with a map, sort the keys by count (high to low), take k.

**Speed:** O(n log n) Space : O(n)

**Interviewer may then ask:** "Faster than sorting?" -> A heap gives O(n log k), bucket sort O(n).

```java
static List<Integer> topKFrequent(int[] numbers, int k) {
    Map<Integer, Integer> count = new HashMap<>();
    for (int number : numbers) {
        count.merge(number, 1, Integer::sum);     // add 1 to the count
    }
    List<Integer> keys = new ArrayList<>(count.keySet());
    keys.sort((a, b) -> count.get(b) - count.get(a));
    return new ArrayList<>(keys.subList(0, Math.min(k, keys.size())));
}
```

**How it works, step by step**

`{1,1,1,2,2,3}`: counts 1→3, 2→2, 3→1. `count.merge(n, 1, Integer::sum)` means "put 1, or add 1 to what is there". Sorted by count: 1, 2, 3 → first two `[1,2]`.

### Q47. Kth Largest Element

**The problem:** Find the kth largest element in an unsorted array without fully sorting it.

**Example:** `{3,2,1,5,6,4}, k = 2 -> 5`

**The idea:** Keep a min-heap of only k numbers. The smallest of those k (the top) is the kth largest.

**Speed:** O(n log k) Space : O(k)

**Interviewer may then ask:** "Another option?" -> Quickselect, O(n) on average.

```java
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
```

**How it works, step by step**

k=2, `{3,2,1,5,6,4}`: the heap keeps the two biggest seen: {2,3} → {2,3} → {3,5} → {5,6} → {5,6}. The top (smallest of them) is **5**.

### Q48. Detect a Cycle in a Linked List

**The problem:** Given the head of a linked list, detect whether it contains a loop, using no extra memory.

**Example:** `1 -> 2 -> 3 -> back to 2 => true`

**The idea:** Slow moves 1 step, fast moves 2 steps. In a loop they must meet.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "How to find where the loop starts?" -> Move one pointer to head, then step both by one until they meet.

```java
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
```

**How it works, step by step**

In the list 1→2→3→back to 2, both pointers start at 1. Move 1: slow 2, fast 3. Move 2: slow 3, fast 3 → they meet → true. In a straight list, `fast` falls off the end.

### Q49. Middle of a Linked List

**The problem:** Return the middle node of a linked list without counting its length first.

**Example:** `1 -> 2 -> 3 -> 4 -> 5 -> 3`

**The idea:** When the fast pointer reaches the end, the slow one is in the middle. For an even length this returns the second middle node.

**Speed:** O(n) Space : O(1)

**Interviewer may then ask:** "To get the first middle for even length?" -> Loop while fast.next and fast.next.next are not null.

```java
static Node middleNode(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

**How it works, step by step**

1..5: slow 2, fast 3; then slow 3, fast 5. `fast.next` is null, so stop: middle is **3**.

### Q50. Merge Two Sorted Linked Lists

**The problem:** Given two sorted linked lists, merge them into one sorted list by re-linking the existing nodes.

**Example:** `1->3->5 and 2->4->6 => 1->2->3->4->5->6`

**The idea:** A dummy node starts the result. Keep attaching the smaller node.

**Speed:** O(n + m) Space : O(1)

**Interviewer may then ask:** "What if one list is empty?" -> The other one is returned as it is.

```java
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
```

**How it works, step by step**

`dummy` is a fake first node so you never need a special case for the empty result; `dummy.next` is the real head. Nodes are re-linked, not copied.

### Q51. Queue Using Two Stacks

**The problem:** Implement a first-in first-out queue using only stack operations.

**Example:** `add 1, 2, 3 then remove -> 1`

**The idea:** New items go to 'in'. To remove, pour 'in' into 'out' (this flips the order), but only when 'out' is empty.

**Speed:** O(1) on average for add and remove

**Interviewer may then ask:** "Why amortised O(1)?" -> Each item moves between the stacks only once.

```java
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
```

**How it works, step by step**

Add 1,2,3 → `in` has 3 on top. First remove pours into `out`, which now has 1 on top → returns **1**.

### Q52. Next Greater Element

**The problem:** For each element, find the first element to its right that is larger than it. Use -1 if there is none.

**Example:** `{4, 5, 2, 25} -> {5, 25, 25, -1}`

**The idea:** Keep a stack of positions still waiting for a bigger number.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Why is it O(n)?" -> Each index is pushed and popped at most once.

```java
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
```

**How it works, step by step**

`{4,5,2,25}`: push 4. 5 answers 4. Push 5, push 2. 25 answers 2, then 5. 25 is never answered → `-1`. Result `{5,25,25,-1}`.

### Q53. Binary Tree Traversals (Inorder and Level Order)

**The problem:** Given a binary tree, return its inorder traversal, and also its values level by level.

**Example:** `root 50, children 30 and 70 -> level order [[50], [30, 70]]`

**The idea:** Inorder = left, root, right (recursion). For a binary search tree this gives sorted output. Level order uses a queue (BFS).

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Preorder and postorder?" -> Visit the root before or after both children.

```java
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
```

**How it works, step by step**

Inserting 50,30,70,20,40,60,80 builds:
```
        50
     30     70
   20  40  60  80
```
Inorder gives 20 30 40 50 60 70 80. Level order reads each row: the `for` loop takes exactly the nodes that were in the queue at the start of the row.

### Q54. Height of a Tree and Validate a BST

**The problem:** Find the height of a binary tree, and verify whether it satisfies the binary search tree rule for every node.

**Example:** `root 50, children 30 and 70 -> height 2, valid BST`

**The idea:** Height = 1 + the taller of the two sides. In a BST every node must lie inside a (min, max) range.

**Speed:** O(n) Space : O(height)

**Interviewer may then ask:** "Why is comparing only with the parent wrong?" -> A deeper node can break a rule set by an ancestor.

```java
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
```

**How it works, step by step**

Height of the tree above is 3 (three rows). For validity, going left lowers the allowed maximum to the parent's value and going right raises the minimum.

### Q55. Search in a Rotated Sorted Array

**The problem:** A sorted array of distinct numbers was rotated at an unknown point. Find the index of a target in O(log n).

**Example:** `{4,5,6,7,0,1,2}, target 0 -> index 4`

**The idea:** In binary search, one half is always properly sorted. Check whether the target lies in that half; if not, go to the other half.

**Speed:** O(log n) Space : O(1)

**Interviewer may then ask:** "With duplicates?" -> The worst case becomes O(n).

```java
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
```

**How it works, step by step**

Find 0 in `{4,5,6,7,0,1,2}`: mid is 7. The left half 4..7 is sorted and 0 is not in it → go right. mid is 1; left part 0..1 is sorted and contains 0 → go left → index **4**.

### Q56. Count Subarrays With Sum K

**The problem:** Count the continuous subarrays whose elements add up to exactly k. The array may contain negative numbers.

**Example:** `{1, 1, 1}, k = 2 -> 2`

**The idea:** If (runningSum - k) was seen before, the part in between adds to k. Keep a map of running sum -> how many times it happened.

**Speed:** O(n) Space : O(n)

**Interviewer may then ask:** "Why not a sliding window?" -> It fails with negative numbers.

```java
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
```

**How it works, step by step**

`{1,1,1}`, k=2. seen={0:1}. sum=1: need −1, none. sum=2: need 0, seen once → count 1. sum=3: need 1, seen once → count **2**.

### Q57. Coin Change (Dynamic Programming)

**The problem:** Given coin values with unlimited supply, find the minimum number of coins that make a given amount, or -1.

**Example:** `coins {1, 2, 5}, amount 11 -> 3 (5 + 5 + 1)`

**The idea:** best[a] = 1 + the smallest best[a - coin] over all coins.

**Interviewer may then ask:** "Why not always take the biggest coin?" -> Coins {1,3,4}, amount 6: greedy gives 4+1+1 (3 coins), answer is 3+3 (2).

**Speed:** O(amount x coins) Space : O(amount)

```java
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
```

**How it works, step by step**

Coins {1,2,5}: best[1]=1, best[2]=1, best[3]=2, best[4]=2, best[5]=1, ... best[11]=**3**. `amount + 1` is used as "impossible", since no real answer can be that large.

### Q58. Thread-Safe Singleton

**The problem:** Implement a singleton class that stays a single object even when many threads ask for it at once.

**Example:** `two calls to getInstance() return the same object`

**The idea:** A static inner class is loaded only when first used, and the JVM loads a class safely. So it is lazy and thread-safe without locks.

**Interviewer may then ask:** "Other ways?" -> enum singleton, or double-checked locking with a volatile field.

```java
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
```

**How it works, step by step**

The constructor is `private`, so no other class can write `new Singleton()`. `getInstance()` is the only door and always returns the same object.

### Q59. Producer and Consumer

**The problem:** Two threads share data: one produces items and the other consumes them. Implement this safely.

**Example:** `count = 5 -> consumer total is 15`

**The idea:** Use a BlockingQueue. put() waits when the queue is full and take() waits when it is empty, so no wait/notify code is needed.

**Interviewer may then ask:** "Without BlockingQueue?" -> synchronized with wait() and notifyAll() inside a while loop.

```java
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
```

**How it works, step by step**

The producer thread puts 1..5 into a queue of size 2 and waits whenever it is full. The main thread takes and adds → 15. `join()` waits for the producer to finish.

### Q60. Print Odd and Even Numbers Using Two Threads

**The problem:** Using two threads, one printing odd and one printing even numbers, print 1 to n in the correct order.

**Example:** `n = 6 -> 1 2 3 4 5 6`

**The idea:** Two semaphores act as turns. Each thread waits for its turn, prints, then gives the turn to the other thread.

**Interviewer may then ask:** "Without semaphores?" -> Use a shared lock with wait() and notify().

```java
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
```

**How it works, step by step**

`oddTurn` starts with 1 permit and `evenTurn` with 0, so odd goes first. `acquire` takes a permit (or waits); `release` gives one to the other thread. They alternate: 1 2 3 4 5 6.

### Q61. Can Place Flowers

**The problem:** You have a flowerbed where 1 means planted and 0 means empty. No two flowers may be adjacent. Return whether n new flowers can be planted.

**Example:** `{1,0,0,0,1}, n = 1 -> true, n = 2 -> false`

**The idea:** Plant in every empty spot whose left and right are also empty. Planting as early as possible never reduces the total.

**Speed:** O(n) Space : O(n) (we copy, so the input is not changed)

**Interviewer may then ask:** "What about the first and last spot?" -> There is no neighbour outside the bed, so treat it as empty.

```java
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
```

**How it works, step by step**

`{1,0,0,0,1}`: only the middle spot (index 2) has empty neighbours, so one flower fits. n=1 true, n=2 false.

### Q62. Cheapest Flight With At Most K Stops

**The problem:** There are several cities connected by one-way flights with prices. Find the cheapest fare from source to destination using at most k stops, or -1.

**Example:** `0->1 (100), 1->2 (100), 0->2 (500) from 0 to 2: k = 1 -> 200, k = 0 -> 500`

**The idea:** Bellman-Ford. At most k stops means at most k + 1 flights, so improve the prices k + 1 times. Each round reads last round's copy, so one round can add only one flight.

**Speed:** O(k x flights) Space : O(cities)

**Interviewer may then ask:** "Why not plain Dijkstra?" -> It keeps only the cheapest way to a city, which may use too many stops.

```java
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
```

**How it works, step by step**

k=1 allows 2 flights. Round 1: city 1 costs 100, city 2 costs 500. Round 2: city 2 improves to 100+100 = **200**. With k=0 only round 1 runs → 500.

## Section 2: Stream drills

These use a smaller list of six employees (no Karan).

### S1. Names of employees with salary above 75000

**The problem:** You have a list of employees. Return the names of those whose salary is above 75,000.

**Example:** `Result: [Amit, Neha, John, Priya] filter = keep matching, map = take only the name.`

**Interviewer may then ask:** "Does filter or map come first?" -> filter, because after map the salary is gone.

```java
List<String> richNames = employees.stream()
        .filter(e -> e.getSalary() > 75000)
        .map(e -> e.getName())
        .collect(Collectors.toList());
print("S1  salary > 75000", richNames);
```

**How it works, step by step**

Keep employees earning over 75000, then swap each for the name: `[Amit, Neha, John, Priya]`.

### S2. Square of every number, then sum

**The problem:** Given a list of integers, square each number and return the total of the squares.

**Example:** `[1,2,3] -> 14`

**Interviewer may then ask:** "What is the difference between map and forEach?" map returns a new stream; forEach is a final step that returns nothing.

```java
int sumOfSquares = numbers.stream()
        .map(n -> n * n)
        .mapToInt(n -> n)
        .sum();
print("S2  sum of squares", sumOfSquares);
```

**How it works, step by step**

`map` squares each number, `mapToInt` switches to a number stream, `sum` adds. For the list: 25+9+64+9+81+1+25+49+4+64 = 331.

### S3. Only even numbers, sorted, no duplicates

**The problem:** From a list with repeated values, return only the even numbers, each once, in ascending order.

**Example:** `[8,2,8,5] -> [2,8]`

**Interviewer may then ask:** "Why distinct before sorted?" -> Fewer items need sorting.

```java
List<Integer> evens = numbers.stream()
        .filter(n -> n % 2 == 0)
        .distinct()
        .sorted()
        .collect(Collectors.toList());
print("S3  even, distinct, sorted", evens);
```

**How it works, step by step**

Keep even (8,2,8), remove repeat (8,2), sort → `[2,8]`.

### S4. Maximum, minimum, count, average

**The problem:** Find the largest value, smallest value, number of elements and average of a list of integers.

**Example:** `[2,4,6] -> max 6, min 2, count 3, avg 4.0`

**Interviewer may then ask:** "All in one pass?" -> summaryStatistics().

```java
print("S4  max", numbers.stream().max(Integer::compare).get());
print("S4  min", numbers.stream().min(Integer::compare).get());
print("S4  count", numbers.stream().count());
print("S4  average", numbers.stream().mapToInt(n -> n).average().getAsDouble());
```

**How it works, step by step**

Four separate streams over the same list. `Integer::compare` is the ordering rule. Answers: max 9, min 1, count 10, average 5.1.

### S5. Group employees by department

**The problem:** Group all employees by the department they work in.

**Example:** `{IT=[...], HR=[...], Finance=[...]} groupingBy gives a Map<department, list of employees>.`

**Interviewer may then ask:** "SQL equivalent?" -> GROUP BY department.

```java
Map<String, List<Employee>> byDepartment = employees.stream()
        .collect(Collectors.groupingBy(e -> e.getDepartment()));
print("S5  group by department", byDepartment);
```

**How it works, step by step**

One bucket per department, each holding its employees.

### S6. Count of employees in each department

**The problem:** Count how many employees work in each department.

**Example:** `{Finance=2, HR=2, IT=2}`

**Interviewer may then ask:** "Why Long values?" -> counting() returns Long.

```java
Map<String, Long> countByDepartment = employees.stream()
        .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.counting()));
print("S6  count per department", countByDepartment);
```

**How it works, step by step**

Same buckets, replaced by their sizes: 2 each.

### S7. Average salary of each department

**The problem:** Find the average salary paid in each department.

**Example:** `IT: (90000 + 120000) / 2 = 105000`

**Interviewer may then ask:** "What is the second argument of groupingBy?" -> The downstream collector.

```java
Map<String, Double> avgSalary = employees.stream()
        .collect(Collectors.groupingBy(e -> e.getDepartment(),
                Collectors.averagingDouble(e -> e.getSalary())));
print("S7  average salary", avgSalary);
```

**How it works, step by step**

Average each bucket: IT 105000, HR 57500, Finance 80000.

### S8. Highest salary in the company (very common)

**The problem:** Find the employee who earns the highest salary in the company.

**Example:** `Result: Neha`

**Interviewer may then ask:** "Why Optional?" -> The stream could be empty.

```java
Employee highest = employees.stream()
        .max(Comparator.comparingDouble(e -> e.getSalary()))
        .get();
print("S8  highest paid", highest);
```

**How it works, step by step**

`max` by salary → Neha. `get()` opens the Optional.

### S9. SECOND highest salary (very common)

**The problem:** Find the second highest salary. A salary shared by two people counts only once.

**Example:** `120000, 90000, ... -> 90000 Steps: take salaries -> remove duplicates -> sort high to low -> skip the first -> take the next one.`

**Interviewer may then ask:** "Why distinct()?" -> A repeated top salary would be returned again.

```java
double secondHighest = employees.stream()
        .map(e -> e.getSalary())
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .get();
print("S9  second highest salary", secondHighest);
```

**How it works, step by step**

Salaries, no repeats, high to low (120000, 90000, ...), skip one → **90000** (no Karan in this smaller list).

### S10. Sort employees by salary, high to low

**The problem:** Sort all employees by salary from highest to lowest.

**Example:** `Neha comes first, Ravi last`

**Interviewer may then ask:** "Why write (Employee e)?" -> Java cannot infer the type before reversed().

```java
List<Employee> sortedBySalary = employees.stream()
        .sorted(Comparator.comparingDouble((Employee e) -> e.getSalary()).reversed())
        .collect(Collectors.toList());
print("S10 sorted by salary desc", sortedBySalary);
```

**How it works, step by step**

Sort by salary then `reversed()`. `(Employee e)` tells Java the type, which it cannot guess here.

### S11. Split into two groups: age above 30 and not above 30

**The problem:** Split employees into two groups: older than 30, and 30 or younger.

**Example:** `{true=[...], false=[...]} partitioningBy always gives exactly two groups: true and false.`

**Interviewer may then ask:** "groupingBy vs partitioningBy?" -> partitioningBy always has both keys.

```java
Map<Boolean, List<Employee>> partition = employees.stream()
        .collect(Collectors.partitioningBy(e -> e.getAge() > 30));
print("S11 age > 30", partition.get(true));
print("S11 age <= 30", partition.get(false));
```

**How it works, step by step**

Two buckets: `true` for age > 30 (Amit, Neha, Sara, John), `false` for the rest (Ravi, Priya).

### S12. Join names into one string

**The problem:** Produce one string with all employee names separated by commas.

**Example:** `"Amit, Neha, Ravi"`

**Interviewer may then ask:** "Why not + in a loop?" -> It creates a new String each time.

```java
String allNames = employees.stream()
        .map(e -> e.getName())
        .collect(Collectors.joining(", "));
print("S12 joined names", allNames);
```

**How it works, step by step**

Take names, join with `", "`.

### S13. Find duplicate numbers in a list

**The problem:** Find all numbers that occur more than once in a list, listing each only once.

**Example:** `[5,3,5,3,9] -> [3,5] Count each number; keep those that appear more than once.`

**Interviewer may then ask:** "Another way?" -> Set.add() returning false, but avoid it in parallel.

```java
Map<Integer, Long> numberCount = numbers.stream()
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
List<Integer> duplicates = numberCount.entrySet().stream()
        .filter(entry -> entry.getValue() > 1)
        .map(entry -> entry.getKey())
        .collect(Collectors.toList());
print("S13 duplicates", duplicates);
```

**How it works, step by step**

First count every number into a map, then keep the keys whose count exceeds 1.

### S14. Character frequency of a string

**The problem:** Count the occurrences of every character in a word, keeping first-seen order.

**Example:** `"aab" -> {a=2, b=1} chars() gives int codes; mapToObj changes them back to Character.`

**Interviewer may then ask:** "What does chars() return?" -> An IntStream, so cast to char.

```java
Map<Character, Long> letterCount = "programming".chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
print("S14 letter count", letterCount);
```

**How it works, step by step**

Turn letter codes into characters, then group and count in first-seen order.

### S15. First non-repeating character using streams

**The problem:** Find the first character that occurs exactly once in a string.

**Example:** `"programming" -> p`

**Interviewer may then ask:** "Why LinkedHashMap?" -> It keeps the order of first appearance.

```java
Character firstUnique = letterCount.entrySet().stream()
        .filter(entry -> entry.getValue() == 1)
        .map(entry -> entry.getKey())
        .findFirst()
        .get();
print("S15 first non-repeating", firstUnique);
```

**How it works, step by step**

Uses the map from S14: first letter with count 1 is `p`.

### S16. Flatten a list of lists into one list

**The problem:** Convert a list of lists into a single flat list.

**Example:** `[[1,2],[3]] -> [1,2,3] map would give a stream of lists. flatMap opens each list.`

**Interviewer may then ask:** "map vs flatMap?" -> map is one to one, flatMap one to many.

```java
List<List<Integer>> listOfLists = Arrays.asList(
        Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5));
List<Integer> flat = listOfLists.stream()
        .flatMap(list -> list.stream())
        .collect(Collectors.toList());
print("S16 flatMap", flat);
```

**How it works, step by step**

Opens each inner list and merges: `[1,2,3,4,5]`.

### S17. Check conditions on all items

**The problem:** Check whether any employee earns over 100,000, whether all earn over 40,000, and that none is under 20.

**Example:** `All three are true`

**Interviewer may then ask:** "Do they read the whole stream?" -> No, they short-circuit.

```java
print("S17 anyMatch salary > 100000", employees.stream().anyMatch(e -> e.getSalary() > 100000));
print("S17 allMatch salary > 40000", employees.stream().allMatch(e -> e.getSalary() > 40000));
print("S17 noneMatch age < 20", employees.stream().noneMatch(e -> e.getAge() < 20));
```

**How it works, step by step**

`anyMatch`: at least one; `allMatch`: every one; `noneMatch`: not a single one. All three are true here.

### S18. Convert list to map (name -> salary)

**The problem:** Convert a list of employees into a map of name to salary.

**Example:** `{Amit=90000.0, ...} If two keys are the same, toMap throws IllegalStateException unless you give a "merge" rule as a third argument.`

**Interviewer may then ask:** "Duplicate names?" -> IllegalStateException unless a merge function is given.

```java
Map<String, Double> nameToSalary = employees.stream()
        .collect(Collectors.toMap(e -> e.getName(), e -> e.getSalary()));
print("S18 name -> salary", nameToSalary);
```

**How it works, step by step**

Name becomes the key, salary the value. Duplicate names would need a third argument.

### S19. Top 3 highest paid employees

**The problem:** Return the three highest paid employees, highest first.

**Example:** `[Neha, Amit, ...]`

**Interviewer may then ask:** "Fewer than three?" -> limit() returns what exists.

```java
List<Employee> top3 = employees.stream()
        .sorted(Comparator.comparingDouble((Employee e) -> e.getSalary()).reversed())
        .limit(3)
        .collect(Collectors.toList());
print("S19 top 3", top3);
```

**How it works, step by step**

Sort high to low and keep three: Neha, Amit, then one of the 80000 earners (John, who comes first).

### S20. Palindrome, factorial, prime using streams

**The problem:** Using Java 8 features, check a palindrome, compute a factorial and test a number for being prime.

**Example:** `madam -> true, 5! = 120, 29 -> true`

**Interviewer may then ask:** "What is the reduce identity for multiply?" -> 1.

```java
String word = "madam";
boolean isPal = word.equals(new StringBuilder(word).reverse().toString());
print("S20 palindrome(madam)", isPal);

int factorial5 = IntStream.rangeClosed(1, 5).reduce(1, (a, b) -> a * b);
print("S20 factorial(5)", factorial5);

int candidate = 29;
boolean prime = candidate > 1
        && IntStream.rangeClosed(2, (int) Math.sqrt(candidate)).noneMatch(i -> candidate % i == 0);
print("S20 isPrime(29)", prime);
```

**How it works, step by step**

Palindrome: compare with the reversed text. Factorial: `reduce(1, a*b)` = 120. Prime: no number from 2 to √29 divides it.

### S21. Word count in a sentence

**The problem:** Given a sentence, count how many times each word appears.

**Example:** `"a b a" -> {a=2, b=1}`

**Interviewer may then ask:** "Ignore case?" -> Lower case the sentence first.

```java
String sentence = "java is fun and java is powerful";
Map<String, Long> wordCount = Arrays.stream(sentence.split(" "))
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
print("S21 word count", wordCount);
```

**How it works, step by step**

Split on spaces, group identical words, count.

### S22. Highest paid employee in EACH department

**The problem:** For each department, find its highest paid employee.

**Example:** `IT -> Neha maxBy gives an Optional because a group could be empty in theory.`

**Interviewer may then ask:** "Can Optional be avoided?" -> toMap with BinaryOperator.maxBy.

```java
Map<String, Optional<Employee>> topPerDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
topPerDepartment.forEach((dept, emp) -> print("S22 top in " + dept, emp.get().getName()));
```

**How it works, step by step**

`maxBy` picks the top earner inside each bucket. The result is wrapped in Optional, so `get()` is used when printing.

### S23. Nth highest salary (here N = 3). Same idea as S9, but skip(N - 1).

**The problem:** Write a pipeline that gives the Nth highest salary, for example the 3rd.

**Example:** `N = 3 -> 80000`

**Interviewer may then ask:** "N too large?" -> findFirst() is empty and get() throws.

```java
int rank = 3;
double nthSalary = employees.stream()
        .map(e -> e.getSalary())
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(rank - 1)
        .findFirst()
        .get();
print("S23 3rd highest salary", nthSalary);
```

**How it works, step by step**

Like S9 with `skip(rank - 1)`: 120000, 90000, **80000**.

### S24. Total salary of each department

**The problem:** Find the total salary paid in each department.

**Example:** `IT: 90000 + 120000 = 210000`

**Interviewer may then ask:** "Other collector?" -> toMap with Double::sum.

```java
Map<String, Double> totalPerDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.summingDouble(Employee::getSalary)));
print("S24 total salary per dept", totalPerDepartment);
```

**How it works, step by step**

Sum per bucket: IT 210000, HR 115000, Finance 160000.

### S25. Sort by department (A-Z), and inside a department by salary (high to low)

**The problem:** Sort employees by department name, and within a department by salary from high to low.

**Example:** `Finance, then HR, then IT`

**Interviewer may then ask:** "Why not reversed() at the end?" -> It would also reverse the departments.

```java
List<Employee> twoLevelSort = employees.stream()
        .sorted(Comparator.comparing(Employee::getDepartment)
                .thenComparing(Employee::getSalary, Comparator.reverseOrder()))
        .collect(Collectors.toList());
print("S25 dept asc, salary desc", twoLevelSort);
```

**How it works, step by step**

Department alphabetical first; salary high to low breaks ties.

### S26. Min, max, sum, average, count in ONE call

**The problem:** Get the minimum, maximum, sum, average and count of a list of numbers in one operation.

**Example:** `[1,2,3] -> min 1, max 3, sum 6`

**Interviewer may then ask:** "Empty stream?" -> min is Integer.MAX_VALUE.

```java
IntSummaryStatistics stats = numbers.stream().mapToInt(n -> n).summaryStatistics();
print("S26 statistics", stats);
```

**How it works, step by step**

One object with count, sum, min, average and max.

### S27. Names of employees in each department

**The problem:** List the employee names under each department.

**Example:** `{HR=[Ravi, Sara], ...} mapping = "after grouping, change each employee into just the name".`

**Interviewer may then ask:** "What does mapping() do?" -> Transforms items before collecting.

```java
Map<String, List<String>> namesPerDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.mapping(Employee::getName, Collectors.toList())));
print("S27 names per dept", namesPerDepartment);
```

**How it works, step by step**

`mapping` turns each employee into a name before it is stored in the bucket.

### S28. String list practice

**The problem:** Given a list of fruit names: list them without repeats sorted by length, upper case them, and find the longest.

**Example:** `longest of apple, banana, date -> banana`

**Interviewer may then ask:** "Sort rule for equal length?" -> thenComparing natural order.

```java
List<String> fruits = Arrays.asList("banana", "apple", "cherry", "apple", "date");
print("S28 unique, short first", fruits.stream()
        .distinct()
        .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
        .collect(Collectors.toList()));
print("S28 upper case", fruits.stream().map(String::toUpperCase).collect(Collectors.toList()));
print("S28 longest fruit", fruits.stream().max(Comparator.comparingInt(String::length)).get());
```

**How it works, step by step**

Unique fruit sorted by length, then upper-cased copies, then the longest (`banana`, found before `cherry`).

### S29. Numbers that start with digit 1 (convert to String first)

**The problem:** Find the numbers in a list whose first digit is 1.

**Example:** `[10,15,8] -> [10,15]`

**Interviewer may then ask:** "Why map to String?" -> To use startsWith().

```java
List<Integer> mixed = Arrays.asList(10, 15, 8, 49, 25, 98, 32);
print("S29 start with 1", mixed.stream()
        .map(String::valueOf)
        .filter(s -> s.startsWith("1"))
        .collect(Collectors.toList()));
```

**How it works, step by step**

Convert to text and keep those starting with `"1"`: `[10, 15]`.

### S30. Reverse every word in a sentence (keep word order)

**The problem:** Reverse the letters of each word in a sentence while keeping the word order.

**Example:** `"java is" -> "avaj si"`

**Interviewer may then ask:** "Reverse the word order instead?" -> Collect to a list and call Collections.reverse.

```java
print("S30 reverse each word", Arrays.stream(sentence.split(" "))
        .map(w -> new StringBuilder(w).reverse().toString())
        .collect(Collectors.joining(" ")));
```

**How it works, step by step**

Reverse each word's letters and glue them with spaces.

### S31. Generate a sequence: 1, 2, 4, 8 ... (iterate needs limit, or it runs forever)

**The problem:** Generate the first 8 powers of two using a stream.

**Example:** `1, 2, 4 ... 128`

**Interviewer may then ask:** "Without limit()?" -> The stream never ends.

```java
print("S31 powers of 2", Stream.iterate(1, x -> x * 2).limit(8).collect(Collectors.toList()));
```

**How it works, step by step**

Start at 1 and keep doubling; `limit(8)` gives 1..128.

### S32. Total of all salaries, and a parallel sum

**The problem:** Add up all salaries, and calculate the sum of 1 to 1000 using a parallel stream.

**Example:** `Sum of 1..1000 = 500500 mapToDouble avoids boxing, so it is faster than map + reduce.`

**Interviewer may then ask:** "When to avoid parallel?" -> Small data, blocking calls or shared state.

```java
print("S32 total salary", employees.stream().mapToDouble(Employee::getSalary).sum());
print("S32 parallel sum 1..1000", IntStream.rangeClosed(1, 1000).parallel().sum());
```

**How it works, step by step**

`mapToDouble(...).sum()` totals salaries (485000). The parallel sum of 1..1000 is 500500.

### S33. peek() is only for debugging - it shows the pipeline is LAZY and runs

**The problem:** Demonstrate that streams are lazy and process one element through all steps at a time.

**Example:** `Output alternates between the two peek messages one element at a time through all steps.`

**Interviewer may then ask:** "What triggers execution?" -> The terminal operation.

```java
List<Integer> lazyDemo = Arrays.asList(1, 2, 3, 4);
lazyDemo.stream()
        .peek(x -> System.out.println("S33 before filter: " + x))
        .filter(x -> x % 2 == 0)
        .peek(x -> System.out.println("S33 after filter : " + x))
        .collect(Collectors.toList());
```

**How it works, step by step**

`peek` shows that each item goes through the whole pipeline before the next starts: before 1, before 2, after 2, before 3, before 4, after 4.

### S34. Youngest and oldest employee

**The problem:** Find the youngest and the oldest employee.

**Example:** `Priya and John`

**Interviewer may then ask:** "Which method compares ages?" -> Comparator.comparingInt.

```java
print("S34 youngest", employees.stream().min(Comparator.comparingInt(Employee::getAge)).get().getName());
print("S34 oldest", employees.stream().max(Comparator.comparingInt(Employee::getAge)).get().getName());
```

**How it works, step by step**

`min`/`max` by age: Priya and John.

### S35. Department with the highest average salary

**The problem:** Which department has the highest average salary?

**Example:** `Result: IT First build department -> average, then take the biggest entry.`

**Interviewer may then ask:** "How many passes?" -> One to build the map, one over its entries.

```java
String bestPaidDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)))
        .entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .get()
        .getKey();
print("S35 best paid department", bestPaidDepartment);
```

**How it works, step by step**

Average per department, then take the largest entry: IT.

### S36. Give a 10% raise without changing the originals

**The problem:** Show each employee's salary after a 10 percent raise without modifying the Employee objects.

**Example:** `Amit=99000 A good stream does not modify the source, so we only build new text.`

**Interviewer may then ask:** "Why not a setter in forEach?" -> It changes the source data.

```java
print("S36 after raise", employees.stream()
        .map(e -> e.getName() + "=" + Math.round(e.getSalary() * 1.10))
        .collect(Collectors.toList()));
```

**How it works, step by step**

Builds text such as `Amit=99000`; the objects keep their old salaries.

### S37. Group into a sorted map

**The problem:** Group employee names by salary, with the salaries in ascending order.

**Example:** `{50000.0=[Ravi], ...} TreeMap::new keeps the keys sorted.`

**Interviewer may then ask:** "Why TreeMap::new?" -> It keeps keys sorted.

```java
print("S37 names by salary", employees.stream()
        .collect(Collectors.groupingBy(Employee::getSalary, TreeMap::new,
                Collectors.mapping(Employee::getName, Collectors.toList()))));
```

**How it works, step by step**

Salary is the key in a sorted map, names are the values; 80000 has two names.

### S38. First repeated character

**The problem:** Find the first character in a string that is seen for a second time.

**Example:** `"programming" -> r add() returns false for a repeat. This uses outside state, so it must NOT be run as a parallel stream.`

**Interviewer may then ask:** "Safe in parallel?" -> No, it relies on outside state.

```java
Set<Character> seenLetters = new HashSet<>();
print("S38 first repeated", "programming".chars()
        .mapToObj(c -> (char) c)
        .filter(c -> !seenLetters.add(c))
        .findFirst()
        .get());
```

**How it works, step by step**

`seenLetters.add(c)` returns false for a repeat, so `!add` lets through only repeats; the first is `r`.

### S39. Group anagrams with streams

**The problem:** Group words that are anagrams of each other using streams.

**Example:** `eat, tea, ate form one group`

**Interviewer may then ask:** "What is the key?" -> The sorted letters.

```java
print("S39 anagrams", Stream.of("eat", "tea", "tan", "ate", "nat", "bat")
        .collect(Collectors.groupingBy(w -> w.chars().sorted()
                        .mapToObj(c -> String.valueOf((char) c))
                        .collect(Collectors.joining()),
                LinkedHashMap::new, Collectors.toList()))
        .values());
```

**How it works, step by step**

The key is the word's letters sorted; words sharing a key are grouped.

### S40. Merge two lists

**The problem:** Merge two lists, remove duplicates and sort the result.

**Example:** `[5,1,3] + [4,3] -> [1,3,4,5]`

**Interviewer may then ask:** "Does concat remove duplicates?" -> No, distinct() does.

```java
print("S40 merged", Stream.concat(Stream.of(5, 1, 3), Stream.of(4, 3, 2))
        .distinct()
        .sorted()
        .collect(Collectors.toList()));
```

**How it works, step by step**

`concat` joins two streams, `distinct` removes the duplicate 3, `sorted` orders them: `[1,2,3,4,5]`.

### S41. Sum of digits

**The problem:** Add up the digits of a number using a stream.

**Example:** `987 -> 24 Each char is '0'..'9', so subtracting '0' gives the digit.`

**Interviewer may then ask:** "Why subtract '0'?" -> To turn a character code into its digit.

```java
print("S41 sum of digits", String.valueOf(987654).chars().map(c -> c - '0').sum());
```

**How it works, step by step**

`"987654".chars()` gives character codes. Subtracting `'0'` turns the code for `'9'` into 9. Sum: 39.

### S42. Fibonacci with a stream

**The problem:** Generate the first 10 Fibonacci numbers using Stream.iterate.

**Example:** `0 1 1 2 3 ... 34 Carry a pair {current, next} and keep only the first value.`

**Interviewer may then ask:** "Why a two element array?" -> To carry the current and next values.

```java
print("S42 fibonacci", Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
        .limit(10)
        .map(f -> f[0])
        .collect(Collectors.toList()));
```

**How it works, step by step**

Pairs `{current,next}` slide forward; keep the first of each.

### S43. Word count that keeps the word order

**The problem:** Count the words of a sentence and keep the order in which they first appear.

**Example:** `"b a b" -> {b=2, a=1} toMap needs a merge rule for repeated keys, and a map type.`

**Interviewer may then ask:** "What are the toMap arguments?" -> Key, value, merge rule, map type.

```java
print("S43 ordered word count", Arrays.stream(sentence.split(" "))
        .collect(Collectors.toMap(Function.identity(), w -> 1, Integer::sum, LinkedHashMap::new)));
```

**How it works, step by step**

`toMap(word, 1, Integer::sum, LinkedHashMap::new)`: start each word at 1, add when repeated, keep order.

### S44. Second highest paid in each department

**The problem:** Find the second highest salary inside each department.

**Example:** `HR -> 50000 collectingAndThen = group first, then process each group's list. Finance is empty here: both people there earn the same salary.`

**Interviewer may then ask:** "What if both salaries are equal?" -> The result is empty.

```java
print("S44 second highest per dept", employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList(), list -> list.stream()
                        .map(Employee::getSalary)
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst()))));
```

**How it works, step by step**

Inside each bucket: distinct salaries, sorted high to low, skip the first. Finance is empty.

### S45. Departments that have a senior employee

**The problem:** List the departments that have at least one employee older than 35.

**Example:** `Result: [IT, Finance]`

**Interviewer may then ask:** "Why distinct()?" -> A department could appear twice.

```java
print("S45 has someone over 35", employees.stream()
        .filter(e -> e.getAge() > 35)
        .map(Employee::getDepartment)
        .distinct()
        .collect(Collectors.toList()));
```

**How it works, step by step**

Keep people over 35 (Neha, John), take their departments, remove repeats: `[IT, Finance]`.

## Section 3: Theory

- **Collection vs Stream:** one stores data, the other processes it.
- **groupingBy vs partitioningBy:** many groups vs exactly two.
- **Optional:** a box that may be empty; prefer `orElse` to `get`.
- **HashMap inside:** `hashCode()` chooses a bucket (a drawer), `equals()` finds the key inside it. A crowded bucket becomes a tree.
- **equals and hashCode together:** equal objects must have equal hash codes, or the map looks in the wrong drawer.
- **ArrayList vs LinkedList:** fast access by position vs cheap adding and removing at the ends.
- **HashMap vs ConcurrentHashMap:** only the second is safe with many threads.
- **volatile:** other threads see the change, but `count++` is still not safe; use `AtomicInteger`.
- **Functional interface:** one abstract method, so a lambda fits (`Predicate`, `Function`, `Consumer`, `Supplier`).

---

# Part 4: Medium online-test problems

## 4.1 How these differ

Here your program must **read input from the keyboard** and **print only the answer**, as in an online test. A `Scanner` reads it: `sc.nextInt()` reads a number, `sc.next()` reads a word.

```bash
javac YourFile.java && java YourFile
```

Type the problem number (1 to 60), press Enter, then type the input. For problem 2 (M02):

```
2
3
1 1 1
2
```

Output: `2`. In the sample inputs inside the file, `/` means "new line".

`main` keeps all 60 methods in a list and runs the one whose number you typed.

**Picking an approach:** if `n` can be 100,000, then O(n²) is too slow. Think of a HashMap, two pointers, sorting or a heap.

Three small helpers are used throughout: `readInts` reads n numbers, and `join` prints numbers separated by spaces.

```java
static int[] readInts(Scanner sc, int n) {
    int[] numbers = new int[n];
    for (int i = 0; i < n; i++) {
        numbers[i] = sc.nextInt();
    }
    return numbers;
}

static String join(int[] numbers) {
    return Arrays.stream(numbers).mapToObj(String::valueOf).collect(Collectors.joining(" "));
}

static String join(List<?> list) {
    return list.stream().map(String::valueOf).collect(Collectors.joining(" "));
}
```

### M01. Longest Substring Without Repeating Characters

**Input:** `one string Sample: abcabcbb`

**Output:** `length of the longest part with all different letters -> 3`

**The idea:** Sliding window. Move the right end. If the letter is already in the window, move the left end forward until it is gone.

**Speed:** O(n)

```java
static void longestUniqueSubstring(Scanner sc) {
    String text = sc.next();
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
    System.out.println(longest);
}
```

**How it works, step by step**

`left` and `right` mark a window of different letters. `right` moves forward one letter at a time. If that letter is already inside, drop letters from the left until it is not. On `abcabcbb` the widest window is `abc` → 3.

### M02. Subarray Sum Equals K

**Input:** `n, the array, then k Sample: 3 / 1 1 1 / 2`

**Output:** `number of continuous parts whose sum is k -> 2`

**The idea:** Prefix sum. If (prefix now - k) was seen before, then the part between that point and now sums to k. Count how often it was seen. Works with negative numbers too (sliding window does not).

**Speed:** O(n) Space : O(n)

```java
static void countSubarraysWithSumK(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    long k = sc.nextLong();
    Map<Long, Integer> seen = new HashMap<>();
    seen.put(0L, 1);                         // empty prefix
    long prefix = 0;
    long count = 0;
    for (int number : numbers) {
        prefix += number;
        count += seen.getOrDefault(prefix - k, 0);
        seen.put(prefix, seen.getOrDefault(prefix, 0) + 1);
    }
    System.out.println(count);
}
```

**How it works, step by step**

A **prefix sum** is the total of everything so far. If now the total is 3 and k is 2, any earlier moment where the total was 1 marks the start of a piece summing to 2. The map remembers how often each total occurred; `{0:1}` stands for "nothing taken yet". For `1 1 1`, k=2 → 2.

### M03. Longest Palindromic Substring

**Input:** `one string Sample: babad`

**Output:** `the longest palindrome (first one found) -> bab`

**The idea:** Every palindrome has a centre. Try each position as a centre (odd length) and each gap between letters (even length) and expand outward while both sides match.

**Speed:** O(n^2)

```java
static void longestPalindromicSubstring(Scanner sc) {
    String text = sc.next();
    int bestStart = 0;
    int bestLength = 1;
    for (int centre = 0; centre < text.length(); centre++) {
        for (int type = 0; type < 2; type++) {          // 0 = odd length, 1 = even length
            int left = centre;
            int right = centre + type;
            while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
                left--;
                right++;
            }
            int length = right - left - 1;              // loop went one step too far
            if (length > bestLength) {
                bestLength = length;
                bestStart = left + 1;
            }
        }
    }
    System.out.println(text.substring(bestStart, bestStart + bestLength));
}
```

**How it works, step by step**

A palindrome mirrors around its middle. For each centre, `type` 0 starts both fingers on one letter (odd length) and `type` 1 on two neighbours (even length). They move outward while letters match. In `babad`, centre at the first `a` expands to `bab`.

### M04. Merge Intervals

**Input:** `n, then n lines "start end" Sample: 4 / 1 3 / 2 6 / 8 10 / 15 18`

**Output:** `merged intervals, one per line -> 1 6 / 8 10 / 15 18`

**The idea:** Sort by start. If the next interval starts before the current one ends, they overlap - stretch the end. Otherwise start a new one.

**Speed:** O(n log n)

```java
static void mergeIntervals(Scanner sc) {
    int n = sc.nextInt();
    int[][] intervals = new int[n][2];
    for (int i = 0; i < n; i++) {
        intervals[i][0] = sc.nextInt();
        intervals[i][1] = sc.nextInt();
    }
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    int start = intervals[0][0];
    int end = intervals[0][1];
    for (int i = 1; i < n; i++) {
        if (intervals[i][0] <= end) {
            end = Math.max(end, intervals[i][1]);       // overlap - extend
        } else {
            System.out.println(start + " " + end);
            start = intervals[i][0];
            end = intervals[i][1];
        }
    }
    System.out.println(start + " " + end);
}
```

**How it works, step by step**

Sorting by start means overlapping intervals are neighbours. Keep the current `start` and `end`; extend `end` while the next interval begins inside it, otherwise print and begin again. The last one is printed after the loop.

### M05. 3Sum

**Input:** `n, then the array Sample: 6 / -1 0 1 2 -1 -4`

**Output:** `every UNIQUE triplet with sum 0, one per line, sorted -> -1 -1 2 / -1 0 1 (print NONE if there is none)`

**The idea:** Sort. Fix the first number, then use two pointers (left, right) on the rest. Skip equal numbers so triplets are not repeated.

**Speed:** O(n^2)

```java
static void threeSum(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    Arrays.sort(numbers);
    boolean found = false;
    for (int i = 0; i < n - 2; i++) {
        if (i > 0 && numbers[i] == numbers[i - 1]) {
            continue;                                    // same first number again
        }
        int left = i + 1;
        int right = n - 1;
        while (left < right) {
            int sum = numbers[i] + numbers[left] + numbers[right];
            if (sum == 0) {
                System.out.println(numbers[i] + " " + numbers[left] + " " + numbers[right]);
                found = true;
                left++;
                right--;
                while (left < right && numbers[left] == numbers[left - 1]) {
                    left++;
                }
                while (left < right && numbers[right] == numbers[right + 1]) {
                    right--;
                }
            } else if (sum < 0) {
                left++;                                  // need a bigger sum
            } else {
                right--;                                 // need a smaller sum
            }
        }
    }
    if (!found) {
        System.out.println("NONE");
    }
}
```

**How it works, step by step**

Sorted: `-4 -1 -1 0 1 2`. Fix -1: left `-1`, right `2` → sum 0, record `-1 -1 2`. Move both: `0` and `1` → `-1 0 1`. The `while` loops and the `continue` skip repeated values.

### M06. Container With Most Water

**Input:** `n, then n heights Sample: 9 / 1 8 6 2 5 4 8 3 7`

**Output:** `biggest area between two lines (width x shorter height) -> 49`

**The idea:** Start with the widest container. The shorter line limits the height, so move the SHORTER side inward - moving the taller one can never help.

**Speed:** O(n)

```java
static void containerWithMostWater(Scanner sc) {
    int n = sc.nextInt();
    int[] heights = readInts(sc, n);
    int left = 0;
    int right = n - 1;
    long best = 0;
    while (left < right) {
        long area = (long) (right - left) * Math.min(heights[left], heights[right]);
        best = Math.max(best, area);
        if (heights[left] < heights[right]) {
            left++;
        } else {
            right--;
        }
    }
    System.out.println(best);
}
```

**How it works, step by step**

Area = distance × shorter height. Heights `1 8 6 2 5 4 8 3 7`: the lines 8 (position 1) and 7 (position 8) give `7 × 7 = 49`. Moving the shorter line is the only way the height can improve as width shrinks.

### M07. Product of Array Except Self (without division)

**Input:** `n, then the array Sample: 4 / 1 2 3 4`

**Output:** `for each index, product of all OTHER numbers -> 24 12 8 6`

**The idea:** answer[i] = (product of everything left of i) x (everything right of i). Do one pass left-to-right and one pass right-to-left.

**Speed:** O(n)

```java
static void productExceptSelf(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    long[] answer = new long[n];
    long leftProduct = 1;
    for (int i = 0; i < n; i++) {
        answer[i] = leftProduct;
        leftProduct *= numbers[i];
    }
    long rightProduct = 1;
    for (int i = n - 1; i >= 0; i--) {
        answer[i] *= rightProduct;
        rightProduct *= numbers[i];
    }
    StringBuilder line = new StringBuilder();
    for (int i = 0; i < n; i++) {
        line.append(answer[i]).append(i < n - 1 ? " " : "");
    }
    System.out.println(line);
}
```

**How it works, step by step**

`answer[i]` first gets the product of everything before `i`, then is multiplied by the product of everything after. `1 2 3 4` → `[1,1,2,6]` → `[24,12,8,6]`.

### M08. Group Anagrams

**Input:** `n, then n words Sample: 6 / eat tea tan ate nat bat`

**Output:** `each group on a line. Words inside a group sorted, groups sorted by their first word. -> ate eat tea / bat / nat tan`

**The idea:** Sorted letters are the same for anagrams ("eat" -> "aet"). Use that as the map key.

```java
static void groupAnagrams(Scanner sc) {
    int n = sc.nextInt();
    Map<String, List<String>> groups = new HashMap<>();
    for (int i = 0; i < n; i++) {
        String word = sc.next();
        char[] letters = word.toCharArray();
        Arrays.sort(letters);
        groups.computeIfAbsent(new String(letters), key -> new ArrayList<>()).add(word);
    }
    List<List<String>> all = new ArrayList<>(groups.values());
    for (List<String> group : all) {
        Collections.sort(group);
    }
    all.sort((a, b) -> a.get(0).compareTo(b.get(0)));
    for (List<String> group : all) {
        System.out.println(String.join(" ", group));
    }
}
```

**How it works, step by step**

`computeIfAbsent(key, ...)` returns the list for that key, creating it first if needed. After grouping, each group is sorted and the groups are ordered by their first word.

### M09. Top K Frequent Elements

**Input:** `n, the array, then k Sample: 6 / 1 1 1 2 2 3 / 2`

**Output:** `the k most frequent numbers (tie: smaller number first) -> 1 2`

**The idea:** Count with a map, sort the entries by (count desc, number asc).

**Speed:** O(n log n) (a heap gives O(n log k))

```java
static void topKFrequentElements(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int k = sc.nextInt();
    Map<Integer, Integer> count = new HashMap<>();
    for (int number : numbers) {
        count.put(number, count.getOrDefault(number, 0) + 1);
    }
    List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(count.entrySet());
    entries.sort((a, b) -> {
        if (!a.getValue().equals(b.getValue())) {
            return b.getValue() - a.getValue();         // higher count first
        }
        return a.getKey() - b.getKey();                 // then smaller number
    });
    List<Integer> top = new ArrayList<>();
    for (int i = 0; i < k && i < entries.size(); i++) {
        top.add(entries.get(i).getKey());
    }
    System.out.println(join(top));
}
```

**How it works, step by step**

Count into a map, copy the pairs into a list, sort with a two-level rule (bigger count first, then smaller number), print the first k.

### M10. Rotate Matrix 90 Degrees Clockwise

**Input:** `n, then an n x n matrix Sample: 3 / 1 2 3 / 4 5 6 / 7 8 9`

**Output:** `rotated matrix -> 7 4 1 / 8 5 2 / 9 6 3`

**The idea:** The cell at (row, col) moves to (col, n - 1 - row).

```java
static void rotateMatrixClockwise(Scanner sc) {
    int n = sc.nextInt();
    int[][] matrix = new int[n][n];
    for (int r = 0; r < n; r++) {
        matrix[r] = readInts(sc, n);
    }
    int[][] rotated = new int[n][n];
    for (int r = 0; r < n; r++) {
        for (int c = 0; c < n; c++) {
            rotated[c][n - 1 - r] = matrix[r][c];
        }
    }
    for (int[] row : rotated) {
        System.out.println(join(row));
    }
}
```

**How it works, step by step**

Row 0 `1 2 3` becomes the **last column**. Cell (0,0) moves to (0,2). A new grid is used so nothing is overwritten before it is read.

### M11. Kth Largest Element

**Input:** `n, the array, then k Sample: 6 / 3 2 1 5 6 4 / 2`

**Output:** `the kth largest number -> 5`

**The idea:** Keep a MIN-heap of size k. The smallest of the k biggest numbers sits on top - that is the answer.

**Speed:** O(n log k)

```java
static void kthLargestElement(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int k = sc.nextInt();
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    for (int number : numbers) {
        minHeap.add(number);
        if (minHeap.size() > k) {
            minHeap.poll();                 // remove the smallest
        }
    }
    System.out.println(minHeap.peek());
}
```

**How it works, step by step**

The heap holds only the k biggest so far, smallest on top. Anything pushed out is too small to matter. `3 2 1 5 6 4`, k=2 → 5.

### M12. Number of Islands

**Input:** `rows cols, then the grid of 0 (water) and 1 (land) Sample: 4 5 / 1 1 0 0 0 / 1 1 0 0 0 / 0 0 1 0 0 / 0 0 0 1 1`

**Output:** `number of islands (groups of connected land, up/down/left/right) -> 3`

**The idea:** Find a land cell, count one island, then flood-fill (BFS) all connected land and mark it as water so it is not counted again.

**Speed:** O(rows * cols)

```java
static void numberOfIslands(Scanner sc) {
    int rows = sc.nextInt();
    int cols = sc.nextInt();
    int[][] grid = new int[rows][cols];
    for (int r = 0; r < rows; r++) {
        grid[r] = readInts(sc, cols);
    }
    int[][] moves = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    int islands = 0;
    for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {
            if (grid[row][col] == 1) {
                islands++;
                grid[row][col] = 0;
                Deque<int[]> queue = new ArrayDeque<>();
                queue.add(new int[]{row, col});
                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    for (int[] move : moves) {
                        int nextRow = cell[0] + move[0];
                        int nextCol = cell[1] + move[1];
                        if (nextRow >= 0 && nextRow < rows && nextCol >= 0 && nextCol < cols
                                && grid[nextRow][nextCol] == 1) {
                            grid[nextRow][nextCol] = 0;
                            queue.add(new int[]{nextRow, nextCol});
                        }
                    }
                }
            }
        }
    }
    System.out.println(islands);
}
```

**How it works, step by step**

`moves` lists the four directions as (row change, column change). On finding a 1, count it, set it to 0 and queue it. Then take cells from the queue and do the same for each land neighbour inside the grid.

### M13. Search in a Rotated Sorted Array

**Input:** `n, the array (distinct), then the target Sample: 7 / 4 5 6 7 0 1 2 / 0`

**Output:** `index of the target, or -1 -> 4`

**The idea:** Binary search. In any split, ONE half is always properly sorted. Check if the target lies inside the sorted half; if yes go there, otherwise go to the other half.

**Speed:** O(log n)

```java
static void searchInRotatedArray(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int target = sc.nextInt();
    int low = 0;
    int high = n - 1;
    int answer = -1;
    while (low <= high) {
        int mid = low + (high - low) / 2;
        if (numbers[mid] == target) {
            answer = mid;
            break;
        }
        if (numbers[low] <= numbers[mid]) {                       // left half is sorted
            if (target >= numbers[low] && target < numbers[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        } else {                                                  // right half is sorted
            if (target > numbers[mid] && target <= numbers[high]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
    }
    System.out.println(answer);
}
```

**How it works, step by step**

Compare the middle with the left end to learn which half is in order, then check whether the target's value falls inside that half's range.

### M14. Longest Increasing Subsequence

**Input:** `n, then the array Sample: 8 / 10 9 2 5 3 7 101 18`

**Output:** `length of the longest strictly increasing subsequence -> 4 (2 3 7 18)`

**The idea:** tails[len] = smallest possible last number of an increasing subsequence of length len+1. For each number, binary search where it fits and overwrite - it keeps the tails as small as possible.

**Speed:** O(n log n) (the simple dp[i] version is O(n^2))

```java
static void longestIncreasingSubsequence(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int[] tails = new int[n];
    int size = 0;
    for (int number : numbers) {
        int low = 0;
        int high = size;
        while (low < high) {                      // find first tail >= number
            int mid = (low + high) / 2;
            if (tails[mid] < number) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        tails[low] = number;
        if (low == size) {
            size++;                               // the sequence got longer
        }
    }
    System.out.println(size);
}
```

**How it works, step by step**

For `10 9 2 5 3 7 101 18`, `tails` changes: [10] → [9] → [2] → [2,5] → [2,3] → [2,3,7] → [2,3,7,101] → [2,3,7,18]. Its **length** 4 is the answer. The array itself need not be a real subsequence.

### M15. Coin Change - Number of Ways

**Input:** `n coins, the coins, then the amount Sample: 3 / 1 2 5 / 5`

**Output:** `number of different combinations that make the amount -> 4`

**The idea:** ways[a] = number of ways to make amount a. For each coin (outer loop) add ways[a - coin]. Coins in the OUTER loop means 1+2 and 2+1 are counted once (combinations, not permutations).

```java
static void coinChangeWays(Scanner sc) {
    int n = sc.nextInt();
    int[] coins = readInts(sc, n);
    int amount = sc.nextInt();
    long[] ways = new long[amount + 1];
    ways[0] = 1;
    for (int coin : coins) {
        for (int a = coin; a <= amount; a++) {
            ways[a] += ways[a - coin];
        }
    }
    System.out.println(ways[amount]);
}
```

**How it works, step by step**

Coins 1,2,5, amount 5. After coin 1: every amount has 1 way. After coin 2: ways = 1,1,2,2,3,3. After coin 5: ways[5] = 4.

### M16. Longest Common Subsequence

**Input:** `two strings Sample: abcde ace`

**Output:** `length of the longest common subsequence -> 3 ("ace")`

**The idea:** dp[i][j] = answer for the first i letters of A and first j of B. Letters match -> 1 + dp[i-1][j-1]. Else max(dp[i-1][j], dp[i][j-1]).

```java
static void longestCommonSubsequence(Scanner sc) {
    String a = sc.next();
    String b = sc.next();
    int[][] dp = new int[a.length() + 1][b.length() + 1];
    for (int i = 1; i <= a.length(); i++) {
        for (int j = 1; j <= b.length(); j++) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }
    System.out.println(dp[a.length()][b.length()]);
}
```

**How it works, step by step**

The table has one extra row and column of zeros, meaning "empty word". For `abcde` and `ace`, matches at a, c and e each add 1 diagonally → 3.

### M17. Edit Distance

**Input:** `two strings Sample: horse ros`

**Output:** `minimum insert / delete / replace operations to turn A into B -> 3`

**The idea:** dp[i][j] = cost for first i letters of A -> first j letters of B. Same letter: copy dp[i-1][j-1]. Different: 1 + min(replace, delete, insert).

```java
static void editDistance(Scanner sc) {
    String a = sc.next();
    String b = sc.next();
    int[][] dp = new int[a.length() + 1][b.length() + 1];
    for (int i = 0; i <= a.length(); i++) {
        dp[i][0] = i;                              // delete all i letters
    }
    for (int j = 0; j <= b.length(); j++) {
        dp[0][j] = j;                              // insert all j letters
    }
    for (int i = 1; i <= a.length(); i++) {
        for (int j = 1; j <= b.length(); j++) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                dp[i][j] = dp[i - 1][j - 1];
            } else {
                dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
    }
    System.out.println(dp[a.length()][b.length()]);
}
```

**How it works, step by step**

`horse` → `ros`: replace h with r, delete r, delete e: 3 steps. The first row and column are filled with 0,1,2,... because turning a word into nothing takes one step per letter.

### M18. House Robber

**Input:** `n, then the money in each house Sample: 4 / 1 2 3 1`

**Output:** `most money without robbing two neighbouring houses -> 4 (1 + 3)`

**The idea:** For each house choose: skip it (keep best so far) or rob it (money + best from two houses back).

```java
static void houseRobber(Scanner sc) {
    int n = sc.nextInt();
    int[] money = readInts(sc, n);
    long twoBack = 0;      // best up to house i-2
    long oneBack = 0;      // best up to house i-1
    for (int house : money) {
        long best = Math.max(oneBack, twoBack + house);
        twoBack = oneBack;
        oneBack = best;
    }
    System.out.println(oneBack);
}
```

**How it works, step by step**

`1 2 3 1`: best goes 1, 2, 4, 4. `twoBack` and `oneBack` are all the memory needed.

### M19. 0/1 Knapsack

**Input:** `n and W, then n weights, then n values Sample: 3 50 / 10 20 30 / 60 100 120`

**Output:** `maximum value that fits in capacity W -> 220`

**The idea:** best[w] = max value with capacity w. For each item go through w from HIGH to LOW so the same item is not used twice.

**Speed:** O(n * W)

```java
static void zeroOneKnapsack(Scanner sc) {
    int n = sc.nextInt();
    int capacity = sc.nextInt();
    int[] weights = readInts(sc, n);
    int[] values = readInts(sc, n);
    int[] best = new int[capacity + 1];
    for (int item = 0; item < n; item++) {
        for (int w = capacity; w >= weights[item]; w--) {
            best[w] = Math.max(best[w], best[w - weights[item]] + values[item]);
        }
    }
    System.out.println(best[capacity]);
}
```

**How it works, step by step**

Items (10,60), (20,100), (30,120), capacity 50. Taking the last two weighs 50 and is worth **220**. Looping `w` downward means `best[w - weight]` still describes the world without this item.

### M20. Minimum Path Sum in a Grid

**Input:** `rows cols, then the grid Sample: 3 3 / 1 3 1 / 1 5 1 / 4 2 1`

**Output:** `smallest sum from top-left to bottom-right moving only right or down -> 7`

**The idea:** cost[r][c] = grid[r][c] + min(cost from above, cost from left).

```java
static void minimumPathSum(Scanner sc) {
    int rows = sc.nextInt();
    int cols = sc.nextInt();
    int[][] grid = new int[rows][cols];
    for (int r = 0; r < rows; r++) {
        grid[r] = readInts(sc, cols);
    }
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (r == 0 && c == 0) {
                continue;
            }
            int fromAbove = r > 0 ? grid[r - 1][c] : Integer.MAX_VALUE;
            int fromLeft = c > 0 ? grid[r][c - 1] : Integer.MAX_VALUE;
            grid[r][c] += Math.min(fromAbove, fromLeft);
        }
    }
    System.out.println(grid[rows - 1][cols - 1]);
}
```

**How it works, step by step**

The grid is overwritten with "cheapest cost to reach here". The top row can only come from the left, the first column only from above; `MAX_VALUE` marks the missing side.

### M21. Word Break

**Input:** `the string, n, then n dictionary words Sample: leetcode / 2 / leet code`

**Output:** `YES if the string can be split into dictionary words, else NO -> YES`

**The idea:** canBreak[i] = the first i letters can be split. canBreak[i] is true if some earlier point j is true and s[j..i] is a dictionary word.

```java
static void wordBreak(Scanner sc) {
    String text = sc.next();
    int n = sc.nextInt();
    Set<String> dictionary = new HashSet<>();
    for (int i = 0; i < n; i++) {
        dictionary.add(sc.next());
    }
    boolean[] canBreak = new boolean[text.length() + 1];
    canBreak[0] = true;
    for (int i = 1; i <= text.length(); i++) {
        for (int j = 0; j < i; j++) {
            if (canBreak[j] && dictionary.contains(text.substring(j, i))) {
                canBreak[i] = true;
                break;
            }
        }
    }
    System.out.println(canBreak[text.length()] ? "YES" : "NO");
}
```

**How it works, step by step**

`leetcode`: `canBreak[0]` is true, `canBreak[4]` becomes true because `leet` is a word, and `canBreak[8]` because position 4 is true and `code` is a word.

### M22. Decode Ways  (A=1, B=2 ... Z=26)

**Input:** `a string of digits Sample: 226`

**Output:** `number of ways to decode it -> 3 (2 2 6, 22 6, 2 26)`

**The idea:** Like climbing stairs. ways[i] = (last 1 digit is valid ? ways[i-1]) + (last 2 digits are 10..26 ? ways[i-2]).

```java
static void decodeWays(Scanner sc) {
    String digits = sc.next();
    int n = digits.length();
    long[] ways = new long[n + 1];
    ways[0] = 1;
    ways[1] = digits.charAt(0) != '0' ? 1 : 0;
    for (int i = 2; i <= n; i++) {
        if (digits.charAt(i - 1) != '0') {
            ways[i] += ways[i - 1];
        }
        int twoDigits = Integer.parseInt(digits.substring(i - 2, i));
        if (twoDigits >= 10 && twoDigits <= 26) {
            ways[i] += ways[i - 2];
        }
    }
    System.out.println(ways[n]);
}
```

**How it works, step by step**

`226`: ways for "2" = 1, for "22" = 2 (`2 2`, `22`), for "226" = 2 (ending in 6) + 1 (ending in 26) = 3.

### M23. Generate Parentheses

**Input:** `n Sample: 3`

**Output:** `all valid strings with n pairs, in dictionary order -> ((())) / (()()) / (())() / ()(()) / ()()()`

**The idea:** Add '(' if we still have some left. Add ')' only if it would not close more than we opened.

```java
static void validParenthesesCombinations(Scanner sc) {
    int n = sc.nextInt();
    generateParentheses(0, 0, n, new StringBuilder());
}

static void generateParentheses(int open, int close, int n, StringBuilder current) {
    if (current.length() == 2 * n) {
        System.out.println(current);
        return;
    }
    if (open < n) {
        current.append('(');
        generateParentheses(open + 1, close, n, current);
        current.deleteCharAt(current.length() - 1);        // undo
    }
    if (close < open) {
        current.append(')');
        generateParentheses(open, close + 1, n, current);
        current.deleteCharAt(current.length() - 1);        // undo
    }
}
```

**How it works, step by step**

For n=2: `(` → `((` → `(())`. Undo back to `(` → `()` → `()()`. `deleteCharAt` is the undo step.

### M24. All Subsets (Power Set)

**Input:** `n, then n distinct numbers Sample: 3 / 1 2 3`

**Output:** `all subsets, each as [a, b], in this order -> [] / [1] / [1, 2] / [1, 2, 3] / [1, 3] / [2] / [2, 3] / [3]`

**The idea:** At each step add the current subset to the answer, then try adding each remaining number one by one (and remove it again after).

```java
static void allSubsets(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    Arrays.sort(numbers);
    List<List<Integer>> result = new ArrayList<>();
    collectSubsets(0, numbers, new ArrayList<>(), result);
    for (List<Integer> subset : result) {
        System.out.println(subset);
    }
}

static void collectSubsets(int start, int[] numbers, List<Integer> current, List<List<Integer>> result) {
    result.add(new ArrayList<>(current));                  // copy - current keeps changing
    for (int i = start; i < numbers.length; i++) {
        current.add(numbers[i]);
        collectSubsets(i + 1, numbers, current, result);
        current.remove(current.size() - 1);                // undo
    }
}
```

**How it works, step by step**

Numbers 1,2,3: record [], add 1 record [1], add 2 [1,2], add 3 [1,2,3], undo, undo, add 3 [1,3], and so on. `new ArrayList<>(current)` saves a **copy**, because `current` keeps changing.

### M25. Distinct Permutations of a String

**Input:** `a string (letters may repeat) Sample: aab`

**Output:** `every different arrangement, in dictionary order -> aab / aba / baa`

**The idea:** Sort the letters. Pick an unused letter for each position. Skip a letter if it equals the previous letter and that one is not used (this avoids the same arrangement twice).

```java
static void distinctPermutations(Scanner sc) {
    char[] letters = sc.next().toCharArray();
    Arrays.sort(letters);
    permute(letters, new boolean[letters.length], new StringBuilder());
}

static void permute(char[] letters, boolean[] used, StringBuilder current) {
    if (current.length() == letters.length) {
        System.out.println(current);
        return;
    }
    for (int i = 0; i < letters.length; i++) {
        if (used[i]) {
            continue;
        }
        if (i > 0 && letters[i] == letters[i - 1] && !used[i - 1]) {
            continue;                                      // duplicate arrangement
        }
        used[i] = true;
        current.append(letters[i]);
        permute(letters, used, current);
        current.deleteCharAt(current.length() - 1);        // undo
        used[i] = false;
    }
}
```

**How it works, step by step**

`aab`: the two `a`s are identical, so the rule "do not use the second `a` before the first" prevents printing each result twice.

The tree problems use this node class:

```java
static class TreeNode {
    int value;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        this.value = value;
    }
}
```

### M26. Binary Search Tree: height, inorder, level order

**Input:** `n, then n numbers inserted one by one into a BST (duplicates ignored) Sample: 6 / 4 2 6 1 3 5`

**Output:** `line 1: height (number of EDGES on the longest root-to-leaf path) -> 2 line 2: inorder traversal (left, root, right) -> 1 2 3 4 5 6 line 3: level order (row by row) -> 4 2 6 1 3 5`

**The idea:** Smaller goes left, bigger goes right. Inorder of a BST is sorted. Level order uses a queue (BFS).

```java
static void binarySearchTreeTraversals(Scanner sc) {
    int n = sc.nextInt();
    TreeNode root = null;
    for (int i = 0; i < n; i++) {
        root = insertIntoBst(root, sc.nextInt());
    }
    System.out.println(treeHeight(root));

    List<Integer> inorder = new ArrayList<>();
    collectInorder(root, inorder);
    System.out.println(join(inorder));

    List<Integer> levelOrder = new ArrayList<>();
    Deque<TreeNode> queue = new ArrayDeque<>();
    queue.add(root);
    while (!queue.isEmpty()) {
        TreeNode node = queue.poll();
        levelOrder.add(node.value);
        if (node.left != null) {
            queue.add(node.left);
        }
        if (node.right != null) {
            queue.add(node.right);
        }
    }
    System.out.println(join(levelOrder));
}

static TreeNode insertIntoBst(TreeNode root, int value) {
    if (root == null) {
        return new TreeNode(value);
    }
    if (value < root.value) {
        root.left = insertIntoBst(root.left, value);
    } else if (value > root.value) {
        root.right = insertIntoBst(root.right, value);
    }
    return root;
}

static int treeHeight(TreeNode node) {
    if (node == null) {
        return -1;                                          // empty tree has height -1 (edges)
    }
    return 1 + Math.max(treeHeight(node.left), treeHeight(node.right));
}

static void collectInorder(TreeNode node, List<Integer> out) {
    if (node == null) {
        return;
    }
    collectInorder(node.left, out);
    out.add(node.value);
    collectInorder(node.right, out);
}
```

**How it works, step by step**

The first number becomes the root; each later one walks down left or right until it finds an empty place. Height uses -1 for an empty tree so a single node has height 0.

### M27. Queue Using Two Stacks (HackerRank classic)

**Input:** `q, then q queries: "1 x" enqueue x, "2" dequeue, "3" print the front Sample: 10 / 1 42 / 2 / 1 14 / 3 / 1 28 / 3 / 1 60 / 1 78 / 2 / 2`

**Output:** `for every "3" query print the front element -> 14 / 14`

**The idea:** "in" stack receives new items. When we need the front and "out" is empty, pour everything from "in" into "out" (this reverses the order, so the oldest item ends on top). Each item moves only once, so every operation is O(1) on average.

```java
static void queueUsingTwoStacks(Scanner sc) {
    int q = sc.nextInt();
    Deque<Integer> in = new ArrayDeque<>();
    Deque<Integer> out = new ArrayDeque<>();
    for (int i = 0; i < q; i++) {
        int type = sc.nextInt();
        if (type == 1) {
            in.push(sc.nextInt());
            continue;
        }
        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }
        if (type == 2) {
            out.pop();
        } else {
            System.out.println(out.peek());
        }
    }
}
```

**How it works, step by step**

Command 1 pushes onto `in`. For 2 or 3, refill `out` only if it is empty; 2 removes the top of `out`, 3 prints it.

### M28. Shortest Path - Dijkstra (weighted, no negative weights)

**Input:** `n m, then m lines "u v w" (undirected edge), then the source node Sample: 4 4 / 1 2 1 / 2 3 2 / 1 3 5 / 3 4 1 / 1`

**Output:** `shortest distance from the source to nodes 1..n (-1 if unreachable) -> 0 1 3 4`

**The idea:** Always take the nearest unfinished node from a min-heap, then try to improve the distance of its neighbours.

**Speed:** O((n + m) log n)

```java
static void dijkstraShortestPath(Scanner sc) {
    int n = sc.nextInt();
    int m = sc.nextInt();
    List<List<int[]>> graph = new ArrayList<>();
    for (int i = 0; i <= n; i++) {
        graph.add(new ArrayList<>());
    }
    for (int i = 0; i < m; i++) {
        int u = sc.nextInt(), v = sc.nextInt(), w = sc.nextInt();
        graph.get(u).add(new int[]{v, w});
        graph.get(v).add(new int[]{u, w});
    }
    int source = sc.nextInt();

    long[] distance = new long[n + 1];
    Arrays.fill(distance, Long.MAX_VALUE);
    distance[source] = 0;
    PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
    heap.add(new long[]{0, source});
    while (!heap.isEmpty()) {
        long[] top = heap.poll();
        long dist = top[0];
        int node = (int) top[1];
        if (dist > distance[node]) {
            continue;                                    // old, worse entry - ignore
        }
        for (int[] edge : graph.get(node)) {
            long newDist = dist + edge[1];
            if (newDist < distance[edge[0]]) {
                distance[edge[0]] = newDist;
                heap.add(new long[]{newDist, edge[0]});
            }
        }
    }
    StringBuilder line = new StringBuilder();
    for (int i = 1; i <= n; i++) {
        line.append(distance[i] == Long.MAX_VALUE ? -1 : distance[i]);
        line.append(i < n ? " " : "");
    }
    System.out.println(line);
}
```

**How it works, step by step**

Start: distance to node 1 is 0, others unknown. From 1: node 2 = 1, node 3 = 5. From 2: node 3 improves to 3. From 3: node 4 = 4. Output `0 1 3 4`.

### M29. Connected Components (Union-Find / DSU)

**Input:** `n m, then m lines "a b" (friends) Sample: 6 3 / 1 2 / 2 3 / 4 5`

**Output:** `number of groups and size of the biggest group -> 3 3`

**The idea:** Each person starts alone. For every pair, UNION their groups. find() returns the group leader. Path compression keeps it fast.

```java
static void connectedComponents(Scanner sc) {
    int n = sc.nextInt();
    int m = sc.nextInt();
    int[] parent = new int[n + 1];
    int[] size = new int[n + 1];
    for (int i = 1; i <= n; i++) {
        parent[i] = i;
        size[i] = 1;
    }
    for (int i = 0; i < m; i++) {
        int a = findLeader(parent, sc.nextInt());
        int b = findLeader(parent, sc.nextInt());
        if (a != b) {
            parent[b] = a;                 // join group b into group a
            size[a] += size[b];
        }
    }
    int groups = 0;
    int biggest = 0;
    for (int i = 1; i <= n; i++) {
        if (findLeader(parent, i) == i) {  // i is a leader
            groups++;
            biggest = Math.max(biggest, size[i]);
        }
    }
    System.out.println(groups + " " + biggest);
}

static int findLeader(int[] parent, int x) {
    while (parent[x] != x) {
        parent[x] = parent[parent[x]];     // path compression
        x = parent[x];
    }
    return x;
}
```

**How it works, step by step**

`parent[x] = x` means x leads its own group. Joining sets one leader's parent to the other and adds the sizes. For pairs 1-2, 2-3, 4-5 with 6 people: groups {1,2,3}, {4,5}, {6} → `3 3`.

### M30. Course Schedule - Topological Sort

**Input:** `n courses, m rules, then m lines "a b" meaning take b BEFORE a Sample: 4 3 / 2 1 / 3 1 / 4 2`

**Output:** `a valid order (smallest course number first when there is a choice), or IMPOSSIBLE if there is a cycle -> 1 2 3 4`

**The idea:** Kahn's algorithm. Count how many prerequisites each course has. Take courses with 0 prerequisites, "finish" them and reduce the count of the courses that depend on them. If not all courses get taken, there is a cycle.

```java
static void courseSchedule(Scanner sc) {
    int n = sc.nextInt();
    int m = sc.nextInt();
    List<List<Integer>> next = new ArrayList<>();
    for (int i = 0; i <= n; i++) {
        next.add(new ArrayList<>());
    }
    int[] prerequisites = new int[n + 1];
    for (int i = 0; i < m; i++) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        next.get(b).add(a);                  // b -> a
        prerequisites[a]++;
    }
    PriorityQueue<Integer> ready = new PriorityQueue<>();
    for (int course = 1; course <= n; course++) {
        if (prerequisites[course] == 0) {
            ready.add(course);
        }
    }
    List<Integer> order = new ArrayList<>();
    while (!ready.isEmpty()) {
        int course = ready.poll();
        order.add(course);
        for (int dependent : next.get(course)) {
            prerequisites[dependent]--;
            if (prerequisites[dependent] == 0) {
                ready.add(dependent);
            }
        }
    }
    System.out.println(order.size() == n ? join(order) : "IMPOSSIBLE");
}
```

**How it works, step by step**

Rules `2 1` mean take 1 before 2. Course 1 has no prerequisite, so take it, which frees 2 and 3; taking 2 frees 4. A `PriorityQueue` picks the smallest available number.

### M31. Sliding Window Maximum

**Input:** `n and k, then the array Sample: 8 3 / 1 3 -1 -3 5 3 6 7`

**Output:** `the maximum of every window of size k -> 3 3 5 5 6 7`

**The idea:** Keep a deque of INDEXES whose values are in decreasing order. The front is always the maximum of the current window.

**Speed:** O(n)

```java
static void slidingWindowMaximum(Scanner sc) {
    int n = sc.nextInt();
    int k = sc.nextInt();
    int[] numbers = readInts(sc, n);
    Deque<Integer> indexes = new ArrayDeque<>();
    List<Integer> result = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        if (!indexes.isEmpty() && indexes.peekFirst() <= i - k) {
            indexes.pollFirst();                         // front left the window
        }
        while (!indexes.isEmpty() && numbers[indexes.peekLast()] <= numbers[i]) {
            indexes.pollLast();                          // smaller numbers can never be max again
        }
        indexes.addLast(i);
        if (i >= k - 1) {
            result.add(numbers[indexes.peekFirst()]);
        }
    }
    System.out.println(join(result));
}
```

**How it works, step by step**

`1 3 -1 -3 5 3 6 7`, k=3. Before adding a number, remove smaller ones from the back: they can never be the maximum while the new, larger, later number is present. Output `3 3 5 5 6 7`.

### M32. Longest Substring With At Most K Distinct Characters

**Input:** `the string, then k Sample: eceba 2`

**Output:** `length of the longest part using at most k different letters -> 3 ("ece")`

**The idea:** Sliding window with a count map. If the map has more than k letters, shrink from the left until it is k again.

```java
static void longestSubstringWithKDistinct(Scanner sc) {
    String text = sc.next();
    int k = sc.nextInt();
    Map<Character, Integer> count = new HashMap<>();
    int left = 0;
    int longest = 0;
    for (int right = 0; right < text.length(); right++) {
        char added = text.charAt(right);
        count.put(added, count.getOrDefault(added, 0) + 1);
        while (count.size() > k) {
            char removed = text.charAt(left);
            count.put(removed, count.get(removed) - 1);
            if (count.get(removed) == 0) {
                count.remove(removed);
            }
            left++;
        }
        longest = Math.max(longest, right - left + 1);
    }
    System.out.println(longest);
}
```

**How it works, step by step**

`eceba`, k=2: `ece` uses e and c (length 3). Adding `b` makes three letters, so drop from the left until only two remain.

### M33. Next Greater Element

**Input:** `n, then the array Sample: 4 / 4 5 2 25`

**Output:** `for each number, the first bigger number to its right (or -1) -> 5 25 25 -1`

**The idea:** Walk left to right with a stack of indexes still waiting for a bigger number. A new number answers every smaller number on the stack.

```java
static void nextGreaterElement(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int[] answer = new int[n];
    Arrays.fill(answer, -1);
    Deque<Integer> waiting = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
        while (!waiting.isEmpty() && numbers[waiting.peek()] < numbers[i]) {
            answer[waiting.pop()] = numbers[i];
        }
        waiting.push(i);
    }
    System.out.println(join(answer));
}
```

**How it works, step by step**

The stack holds positions still waiting. When a bigger number appears it answers them all. Each position is pushed and popped once.

### M34. Daily Temperatures

**Input:** `n, then the temperatures Sample: 8 / 73 74 75 71 69 72 76 73`

**Output:** `for each day, how many days until a warmer day (0 if never) -> 1 1 4 2 1 1 0 0`

**The idea:** Same monotonic-stack idea as M33, but store the distance in days.

```java
static void dailyTemperatures(Scanner sc) {
    int n = sc.nextInt();
    int[] temperatures = readInts(sc, n);
    int[] answer = new int[n];
    Deque<Integer> waiting = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
        while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[i]) {
            int earlierDay = waiting.pop();
            answer[earlierDay] = i - earlierDay;
        }
        waiting.push(i);
    }
    System.out.println(join(answer));
}
```

**How it works, step by step**

Day 0 (73) is answered by day 1 (74): wait 1. 75 on day 2 waits until 76 on day 6: wait 4. Days never answered stay 0.

### M35. Trapping Rain Water

**Input:** `n, then the bar heights Sample: 12 / 0 1 0 2 1 0 1 3 2 1 2 1`

**Output:** `units of water trapped -> 6`

**The idea:** Water above a bar = min(tallest bar on left, tallest on right) - bar. Two pointers: always move the side with the smaller tallest-so-far, because that side decides the water level.

**Speed:** O(n) Space : O(1)

```java
static void trappingRainWater(Scanner sc) {
    int n = sc.nextInt();
    int[] heights = readInts(sc, n);
    int left = 0;
    int right = n - 1;
    int leftMax = 0;
    int rightMax = 0;
    long water = 0;
    while (left < right) {
        if (heights[left] < heights[right]) {
            leftMax = Math.max(leftMax, heights[left]);
            water += leftMax - heights[left];
            left++;
        } else {
            rightMax = Math.max(rightMax, heights[right]);
            water += rightMax - heights[right];
            right--;
        }
    }
    System.out.println(water);
}
```

**How it works, step by step**

`leftMax` and `rightMax` are the tallest walls seen from each side. Process the side with the shorter current bar; the water above it is its side's maximum minus its height.

The cache problem uses this class:

```java
static class LruCache extends LinkedHashMap<Integer, Integer> {
    private final int capacity;

    LruCache(int capacity) {
        super(capacity, 0.75f, true);          // true = keep items in order of last use
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
        return size() > capacity;
    }
}
```

### M36. LRU Cache

**Input:** `capacity and q, then q commands "PUT key value" or "GET key" Sample: 2 7 / PUT 1 1 / PUT 2 2 / GET 1 / PUT 3 3 / GET 2 / PUT 4 4 / GET 1`

**Output:** `for each GET print the value, or -1 if it is not in the cache -> 1 / -1 / -1`

**The idea:** See LruCache above. When it is full, the least recently used key is removed. GET also counts as "use".

```java
static void lruCacheCommands(Scanner sc) {
    int capacity = sc.nextInt();
    int q = sc.nextInt();
    LruCache cache = new LruCache(capacity);
    for (int i = 0; i < q; i++) {
        String command = sc.next();
        if (command.equals("PUT")) {
            cache.put(sc.nextInt(), sc.nextInt());
        } else {
            System.out.println(cache.getOrDefault(sc.nextInt(), -1));
        }
    }
}
```

**How it works, step by step**

Capacity 2: PUT 1, PUT 2, GET 1 → 1, PUT 3 evicts 2, GET 2 → -1, PUT 4 evicts 1, GET 1 → -1.

### M37. Frequency Queries (HackerRank medium classic)

**Input:** `q, then q queries: "1 x" add x, "2 x" remove ONE x (if present), "3 f" is there any number that appears exactly f times? Sample: 8 / 1 5 / 1 6 / 3 2 / 1 10 / 1 10 / 1 6 / 2 5 / 3 2`

**Output:** `for every type-3 query print 1 (yes) or 0 (no) -> 0 / 1`

**The idea:** Keep TWO maps: count[x] = how many times x appears, and howManyHave[f] = how many numbers appear exactly f times. Update both on every add/remove. A type-3 answer is then O(1).

```java
static void frequencyQueries(Scanner sc) {
    int q = sc.nextInt();
    Map<Integer, Integer> count = new HashMap<>();
    Map<Integer, Integer> howManyHave = new HashMap<>();
    StringBuilder output = new StringBuilder();
    for (int i = 0; i < q; i++) {
        int type = sc.nextInt();
        int value = sc.nextInt();
        if (type == 1) {
            int old = count.getOrDefault(value, 0);
            changeFrequency(howManyHave, old, -1);
            count.put(value, old + 1);
            changeFrequency(howManyHave, old + 1, +1);
        } else if (type == 2) {
            int old = count.getOrDefault(value, 0);
            if (old > 0) {
                changeFrequency(howManyHave, old, -1);
                count.put(value, old - 1);
                changeFrequency(howManyHave, old - 1, +1);
            }
        } else {
            output.append(howManyHave.getOrDefault(value, 0) > 0 ? 1 : 0).append("\n");
        }
    }
    System.out.print(output);
}

static void changeFrequency(Map<Integer, Integer> howManyHave, int frequency, int change) {
    if (frequency > 0) {                       // frequency 0 means "not present" - not tracked
        howManyHave.put(frequency, howManyHave.getOrDefault(frequency, 0) + change);
    }
}
```

**How it works, step by step**

When 5's count goes from 1 to 2, `howManyHave[1]` drops by one and `howManyHave[2]` rises by one. `changeFrequency` ignores frequency 0.

### M38. Largest Rectangle in a Histogram (HackerRank classic)

**Input:** `n, then the bar heights Sample: 6 / 2 1 5 6 2 3`

**Output:** `area of the biggest rectangle -> 10 (bars 5 and 6, height 5, width 2)`

**The idea:** Monotonic stack of increasing heights. When a shorter bar arrives, every taller bar on the stack ends here - compute its rectangle: height x (distance between this bar and the new top of the stack).

**Speed:** O(n)

```java
static void largestRectangleInHistogram(Scanner sc) {
    int n = sc.nextInt();
    int[] heights = readInts(sc, n);
    Deque<Integer> stack = new ArrayDeque<>();
    long best = 0;
    for (int i = 0; i <= n; i++) {
        int current = (i == n) ? 0 : heights[i];       // extra 0 at the end empties the stack
        while (!stack.isEmpty() && heights[stack.peek()] >= current) {
            int height = heights[stack.pop()];
            int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
            long area = (long) height * (i - leftBoundary - 1);
            best = Math.max(best, area);
        }
        stack.push(i);
    }
    System.out.println(best);
}
```

**How it works, step by step**

For `2 1 5 6 2 3`: when the 2 at position 4 arrives, bar 6 gives 6×1 and bar 5 gives 5×2 = **10**.

### M39. Minimum Swaps 2 (HackerRank classic)

**Input:** `n, then a permutation of 1..n Sample: 4 / 4 3 1 2`

**Output:** `minimum swaps (any two positions) to sort it -> 3`

**The idea:** Number x belongs at index x - 1. While the number at position i is not i + 1, swap it into its correct place. Each swap fixes one number.

```java
static void minimumSwaps(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int swaps = 0;
    for (int i = 0; i < n; i++) {
        while (numbers[i] != i + 1) {
            int correctIndex = numbers[i] - 1;
            int temp = numbers[i];
            numbers[i] = numbers[correctIndex];
            numbers[correctIndex] = temp;
            swaps++;
        }
    }
    System.out.println(swaps);
}
```

**How it works, step by step**

`4 3 1 2`: put 4 in its place → `2 3 1 4`; put 2 → `3 2 1 4`; put 3 → `1 2 3 4`: 3 swaps.

### M40. Array Manipulation (HackerRank classic - needs a smart idea)

**Input:** `n and m, then m lines "a b k": add k to every element from a to b (1-indexed). The array starts as all zeros. Sample: 5 3 / 1 2 100 / 2 5 100 / 3 4 100`

**Output:** `the biggest value in the array after all operations -> 200`

**The idea:** Doing every addition one by one is O(n * m) = too slow. Difference array: add k at index a, subtract k at index b+1. The running (prefix) sum of that array gives the real values.

**Speed:** O(n + m). Use long - values get huge.

```java
static void arrayManipulation(Scanner sc) {
    int n = sc.nextInt();
    int m = sc.nextInt();
    long[] difference = new long[n + 2];
    for (int i = 0; i < m; i++) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        long k = sc.nextLong();
        difference[a] += k;
        difference[b + 1] -= k;
    }
    long running = 0;
    long best = Long.MIN_VALUE;
    for (int i = 1; i <= n; i++) {
        running += difference[i];
        best = Math.max(best, running);
    }
    System.out.println(best);
}
```

**How it works, step by step**

For `1 2 100`: +100 at index 1, -100 at index 3. After all three operations, the running total is 100, 200, 200, 200, 100. Maximum 200.

### M41. Sherlock and Anagrams (HackerRank classic)

**Input:** `a string Sample: abba`

**Output:** `number of pairs of substrings that are anagrams of each other -> 4`

**The idea:** For each substring length, sort every substring's letters and count how many substrings share the same sorted form. A group of c equal ones makes c * (c - 1) / 2 pairs.

```java
static void sherlockAndAnagrams(Scanner sc) {
    String text = sc.next();
    long pairs = 0;
    for (int length = 1; length < text.length(); length++) {
        Map<String, Integer> count = new HashMap<>();
        for (int start = 0; start + length <= text.length(); start++) {
            char[] letters = text.substring(start, start + length).toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            count.put(key, count.getOrDefault(key, 0) + 1);
        }
        for (int groupSize : count.values()) {
            pairs += (long) groupSize * (groupSize - 1) / 2;
        }
    }
    System.out.println(pairs);
}
```

**How it works, step by step**

`abba`: length 1: a×2 and b×2 give 1+1 pairs. Length 2: `ab` and `ba` match → 1. Length 3: `abb` and `bba` → 1. Total 4.

### M42. Maximum Product Subarray

**Input:** `n, then the array Sample: 4 / 2 3 -2 4`

**Output:** `biggest product of a continuous part -> 6`

**The idea:** A negative number can turn the smallest product into the biggest, so track BOTH the max and the min product ending at each position.

```java
static void maximumProductSubarray(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    long maxEnding = numbers[0];
    long minEnding = numbers[0];
    long best = numbers[0];
    for (int i = 1; i < n; i++) {
        long x = numbers[i];
        if (x < 0) {
            long temp = maxEnding;          // multiplying by a negative flips max and min
            maxEnding = minEnding;
            minEnding = temp;
        }
        maxEnding = Math.max(x, maxEnding * x);
        minEnding = Math.min(x, minEnding * x);
        best = Math.max(best, maxEnding);
    }
    System.out.println(best);
}
```

**How it works, step by step**

`2 3 -2 4`: max goes 2, 6, -2, 4; best stays 6. With `-2 3 -4`, two negatives give 24, which is why the minimum is tracked.

### M43. Jump Game II

**Input:** `n, then the array: from index i you can jump 1..array[i] steps Sample: 5 / 2 3 1 1 4`

**Output:** `minimum jumps to reach the last index -> 2`

**The idea:** Greedy. Track how far we can reach with the current number of jumps (currentEnd). When we pass it, we need one more jump, and the new reach is the farthest point seen so far.

```java
static void jumpGame(Scanner sc) {
    int n = sc.nextInt();
    int[] steps = readInts(sc, n);
    int jumps = 0;
    int currentEnd = 0;
    int farthest = 0;
    for (int i = 0; i < n - 1; i++) {
        farthest = Math.max(farthest, i + steps[i]);
        if (i == currentEnd) {
            jumps++;
            currentEnd = farthest;
        }
    }
    System.out.println(jumps);
}
```

**How it works, step by step**

`2 3 1 1 4`: from index 0 you reach 2 (jump 1). Scanning that range, index 1 reaches 4, the end (jump 2).

### M44. Meeting Rooms II

**Input:** `n, then n lines "start end" Sample: 3 / 0 30 / 5 10 / 15 20`

**Output:** `minimum number of rooms so no meetings overlap -> 2`

**The idea:** Sort all start times and all end times separately. Walk through the starts: if a meeting starts before the earliest one ends, we need a new room; otherwise a room was freed.

```java
static void meetingRooms(Scanner sc) {
    int n = sc.nextInt();
    int[] starts = new int[n];
    int[] ends = new int[n];
    for (int i = 0; i < n; i++) {
        starts[i] = sc.nextInt();
        ends[i] = sc.nextInt();
    }
    Arrays.sort(starts);
    Arrays.sort(ends);
    int rooms = 0;
    int maxRooms = 0;
    int endIndex = 0;
    for (int start : starts) {
        if (start < ends[endIndex]) {
            rooms++;                 // no room is free yet
        } else {
            endIndex++;              // a meeting ended - reuse its room
        }
        maxRooms = Math.max(maxRooms, rooms);
    }
    System.out.println(maxRooms);
}
```

**How it works, step by step**

Starts `0 5 15`, ends `10 20 30`. Start 0: new room. Start 5 < 10: new room. Start 15 ≥ 10: reuse. Maximum 2.

### M45. Longest Consecutive Sequence

**Input:** `n, then the array Sample: 6 / 100 4 200 1 3 2`

**Output:** `length of the longest run of consecutive numbers (1,2,3,4) -> 4`

**The idea:** Put everything in a Set. Only start counting from a number that has NO smaller neighbour (x - 1 is missing). That makes it O(n), not O(n log n) like sorting.

```java
static void longestConsecutiveSequence(Scanner sc) {
    int n = sc.nextInt();
    Set<Integer> numbers = new HashSet<>();
    for (int i = 0; i < n; i++) {
        numbers.add(sc.nextInt());
    }
    int longest = 0;
    for (int number : numbers) {
        if (!numbers.contains(number - 1)) {         // start of a run
            int length = 1;
            while (numbers.contains(number + length)) {
                length++;
            }
            longest = Math.max(longest, length);
        }
    }
    System.out.println(longest);
}
```

**How it works, step by step**

Count upward only from the first number of a run, so each number is visited a constant number of times.

### M46. Minimum Window Substring

**The problem:** Find the shortest part of s that contains every letter of t, including repeated letters. Print NONE if there is no such part.

**Input:** `s and t Sample: ADOBECODEBANC ABC`

**Output:** `the shortest window -> BANC`

**The idea:** Grow the window to the right until nothing is missing, then shrink it from the left while it is still valid.

**Speed:** O(n)

```java
static void minimumWindowSubstring(Scanner sc) {
    String text = sc.next();
    String wanted = sc.next();
    Map<Character, Integer> need = new HashMap<>();
    for (char c : wanted.toCharArray()) {
        need.put(c, need.getOrDefault(c, 0) + 1);
    }
    int missing = wanted.length();
    int left = 0;
    int bestStart = 0;
    int bestLength = Integer.MAX_VALUE;
    for (int right = 0; right < text.length(); right++) {
        char added = text.charAt(right);
        if (need.getOrDefault(added, 0) > 0) {
            missing--;
        }
        need.put(added, need.getOrDefault(added, 0) - 1);
        while (missing == 0) {
            if (right - left + 1 < bestLength) {
                bestLength = right - left + 1;
                bestStart = left;
            }
            char removed = text.charAt(left++);
            need.put(removed, need.get(removed) + 1);
            if (need.get(removed) > 0) {
                missing++;                          // window is no longer valid
            }
        }
    }
    System.out.println(bestLength == Integer.MAX_VALUE
            ? "NONE" : text.substring(bestStart, bestStart + bestLength));
}
```

**How it works, step by step**

`need` holds how many of each letter are still required; negative means a surplus. `missing` counts required letters not yet in the window. Once it is 0, shrink and record. Answer `BANC`.

### M47. Rotting Oranges

**The problem:** 0 = empty, 1 = fresh, 2 = rotten. Every minute a rotten orange rots its four neighbours. How many minutes until none is fresh?

**Input:** `rows cols, then the grid Sample: 3 3 / 2 1 1 / 1 1 0 / 0 1 1`

**Output:** `minutes, or -1 if impossible -> 4`

**The idea:** BFS starting from ALL rotten oranges at the same time. One BFS level is one minute.

**Speed:** O(rows * cols)

```java
static void rottingOranges(Scanner sc) {
    int rows = sc.nextInt();
    int cols = sc.nextInt();
    int[][] grid = new int[rows][cols];
    Deque<int[]> queue = new ArrayDeque<>();
    int fresh = 0;
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            grid[r][c] = sc.nextInt();
            if (grid[r][c] == 2) {
                queue.add(new int[]{r, c});
            } else if (grid[r][c] == 1) {
                fresh++;
            }
        }
    }
    int[][] moves = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    int minutes = 0;
    while (!queue.isEmpty() && fresh > 0) {
        for (int i = queue.size(); i > 0; i--) {
            int[] cell = queue.poll();
            for (int[] move : moves) {
                int r = cell[0] + move[0];
                int c = cell[1] + move[1];
                if (r >= 0 && r < rows && c >= 0 && c < cols && grid[r][c] == 1) {
                    grid[r][c] = 2;
                    fresh--;
                    queue.add(new int[]{r, c});
                }
            }
        }
        minutes++;
    }
    System.out.println(fresh == 0 ? minutes : -1);
}
```

**How it works, step by step**

Queue every rotten orange first. Process the queue one batch at a time; each batch is one minute. `fresh` counts what is left.

### M48. Koko Eating Bananas (binary search on the answer)

**The problem:** There are piles of bananas and h hours (h >= number of piles). Each hour Koko eats up to k from ONE pile. Find the smallest k that finishes in time.

**Input:** `n, the piles, then h Sample: 4 / 3 6 7 11 / 8`

**Output:** `smallest speed -> 4`

**The idea:** A faster speed never needs more hours, so binary search the speed.

**Speed:** O(n log max)

```java
static void kokoEatingBananas(Scanner sc) {
    int n = sc.nextInt();
    int[] piles = readInts(sc, n);
    long hoursAllowed = sc.nextLong();
    int low = 1;
    int high = Arrays.stream(piles).max().getAsInt();
    while (low < high) {
        int speed = low + (high - low) / 2;
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + (long) speed - 1) / speed;     // round up
        }
        if (hours <= hoursAllowed) {
            high = speed;                                   // try slower
        } else {
            low = speed + 1;
        }
    }
    System.out.println(low);
}
```

**How it works, step by step**

Piles `3 6 7 11`, 8 hours. Speed 4 needs 1+2+2+3 = 8 hours (fits); speed 3 needs 10. Answer 4.

### M49. First and Last Position in a Sorted Array

**The problem:** Find where the target starts and ends in a sorted array, in O(log n).

**Input:** `n, the array, then target Sample: 6 / 5 7 7 8 8 10 / 8`

**Output:** `first and last index -> 3 4 (-1 -1 if absent)`

**The idea:** Binary search for the first index >= target, then for the first index >= target + 1.

```java
static void firstAndLastPosition(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int target = sc.nextInt();
    int first = lowerBound(numbers, target);
    if (first == n || numbers[first] != target) {
        System.out.println("-1 -1");
        return;
    }
    System.out.println(first + " " + (lowerBound(numbers, target + 1L) - 1));
}

// First index whose value is >= target (array length if none).
static int lowerBound(int[] sorted, long target) {
    int low = 0;
    int high = sorted.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (sorted[mid] < target) {
            low = mid + 1;
        } else {
            high = mid;
        }
    }
    return low;
}
```

**How it works, step by step**

`5 7 7 8 8 10`, target 8: first index ≥ 8 is 3; first index ≥ 9 is 5; last = 5 − 1 = 4.

### M50. Combination Sum

**The problem:** Using distinct positive numbers any number of times, print every combination that adds up to the target.

**Input:** `n, the numbers, then target Sample: 4 / 2 3 6 7 / 7`

**Output:** `one combination per line -> 2 2 3 / 7`

**The idea:** Backtracking. Pick a number, go deeper with the smaller target, then remove it. Never go back to earlier numbers, so no repeats.

```java
static void combinationSum(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int target = sc.nextInt();
    Arrays.sort(numbers);
    findCombinations(0, target, numbers, new ArrayList<>());
}

static void findCombinations(int start, int remaining, int[] numbers, List<Integer> current) {
    if (remaining == 0) {
        System.out.println(join(current));
        return;
    }
    for (int i = start; i < numbers.length && numbers[i] <= remaining; i++) {
        current.add(numbers[i]);
        findCombinations(i, remaining - numbers[i], numbers, current);   // i: reuse allowed
        current.remove(current.size() - 1);                              // undo
    }
}
```

**How it works, step by step**

Target 7 with `2 3 6 7`: 2,2,2 leaves 1 (dead end); 2,2,3 works; 7 works. Sorting lets the loop stop once a number exceeds what remains.

### M51. N-Queens (count the solutions)

**The problem:** In how many ways can n queens be placed on an n x n board so that no two attack each other?

**Input:** `n Sample: 4`

**Output:** `number of solutions -> 2`

**The idea:** Place one queen per row. Remember used columns and both diagonals.

```java
static void nQueens(Scanner sc) {
    int n = sc.nextInt();
    System.out.println(placeQueens(0, n, new HashSet<>(), new HashSet<>(), new HashSet<>()));
}

static int placeQueens(int row, int n, Set<Integer> columns, Set<Integer> diagonals,
                       Set<Integer> antiDiagonals) {
    if (row == n) {
        return 1;
    }
    int solutions = 0;
    for (int col = 0; col < n; col++) {
        if (columns.contains(col) || diagonals.contains(row - col)
                || antiDiagonals.contains(row + col)) {
            continue;                                       // square is attacked
        }
        columns.add(col);
        diagonals.add(row - col);
        antiDiagonals.add(row + col);
        solutions += placeQueens(row + 1, n, columns, diagonals, antiDiagonals);
        columns.remove(col);                                // undo
        diagonals.remove(row - col);
        antiDiagonals.remove(row + col);
    }
    return solutions;
}
```

**How it works, step by step**

Try each column in the current row; if it is safe, mark it, go to the next row, then unmark. Reaching row n is one solution. n=4 has 2.

### M52. Word Ladder

**The problem:** Change one letter at a time to turn the start word into the end word. Every step must be a dictionary word. Find the shortest ladder.

**Input:** `start end, n, then n words (lower case) Sample: hit cog / 6 / hot dot dog lot log cog`

**Output:** `number of words in the ladder (0 if none) -> 5`

**The idea:** Shortest path with equal steps = BFS.

**Speed:** O(n x length^2 x 26)

```java
static void wordLadder(Scanner sc) {
    String start = sc.next();
    String end = sc.next();
    int n = sc.nextInt();
    Set<String> unused = new HashSet<>();
    for (int i = 0; i < n; i++) {
        unused.add(sc.next());
    }
    Deque<String> queue = new ArrayDeque<>();
    queue.add(start);
    int words = 1;
    while (!queue.isEmpty()) {
        for (int i = queue.size(); i > 0; i--) {
            String word = queue.poll();
            if (word.equals(end)) {
                System.out.println(words);
                return;
            }
            char[] letters = word.toCharArray();
            for (int position = 0; position < letters.length; position++) {
                char original = letters[position];
                for (char c = 'a'; c <= 'z'; c++) {
                    letters[position] = c;
                    String next = new String(letters);
                    if (unused.remove(next)) {              // visit each word once
                        queue.add(next);
                    }
                }
                letters[position] = original;
            }
        }
        words++;
    }
    System.out.println(0);
}
```

**How it works, step by step**

`hit → hot → dot → dog → cog` is 5 words. For each word, try all 26 letters in every position and keep those found in the dictionary; removing them prevents revisits.

### M53. Partition Equal Subset Sum

**The problem:** Can the positive numbers be split into two groups with equal sums?

**Input:** `n, then the array Sample: 4 / 1 5 11 5`

**Output:** `YES or NO -> YES`

**The idea:** Look for a subset that adds up to half of the total (0/1 knapsack).

**Speed:** O(n x sum)

```java
static void partitionEqualSubset(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    int total = Arrays.stream(numbers).sum();
    if (total % 2 != 0) {
        System.out.println("NO");
        return;
    }
    boolean[] reachable = new boolean[total / 2 + 1];
    reachable[0] = true;
    for (int number : numbers) {
        for (int sum = total / 2; sum >= number; sum--) {   // high to low: use once
            reachable[sum] |= reachable[sum - number];
        }
    }
    System.out.println(reachable[total / 2] ? "YES" : "NO");
}
```

**How it works, step by step**

`1 5 11 5` totals 22, half is 11, and `{11}` or `{1,5,5}` reaches it → YES.

### M54. Gas Station

**The problem:** Stations are in a circle. Station i gives gas[i] and it costs cost[i] to reach the next one. From which station can you complete a round?

**Input:** `n, the gas, then the cost Sample: 5 / 1 2 3 4 5 / 3 4 5 1 2`

**Output:** `start index, or -1 -> 3`

**The idea:** If total gas >= total cost an answer exists. Whenever the tank goes negative, restart from the next station.

**Speed:** O(n)

```java
static void gasStation(Scanner sc) {
    int n = sc.nextInt();
    int[] gas = readInts(sc, n);
    int[] cost = readInts(sc, n);
    long total = 0;
    long tank = 0;
    int start = 0;
    for (int i = 0; i < n; i++) {
        total += gas[i] - cost[i];
        tank += gas[i] - cost[i];
        if (tank < 0) {
            start = i + 1;
            tank = 0;
        }
    }
    System.out.println(total >= 0 ? start : -1);
}
```

**How it works, step by step**

`gas - cost` for `1 2 3 4 5` / `3 4 5 1 2` is -2 -2 -2 +3 +3. The tank goes negative at stations 0, 1, 2, so the start moves to 3.

### M55. Can Place Flowers

**The problem:** 1 = planted, 0 = empty. Flowers cannot be next to each other. Can n more flowers be planted?

**Input:** `size, the flowerbed, then n Sample: 5 / 1 0 0 0 1 / 1`

**Output:** `YES or NO -> YES`

**The idea:** Plant greedily wherever both neighbours are empty.

**Speed:** O(size)

```java
static void canPlaceFlowers(Scanner sc) {
    int size = sc.nextInt();
    int[] bed = readInts(sc, size);
    int n = sc.nextInt();
    int planted = 0;
    for (int i = 0; i < size; i++) {
        boolean leftEmpty = i == 0 || bed[i - 1] == 0;
        boolean rightEmpty = i == size - 1 || bed[i + 1] == 0;
        if (bed[i] == 0 && leftEmpty && rightEmpty) {
            bed[i] = 1;
            planted++;
        }
    }
    System.out.println(planted >= n ? "YES" : "NO");
}
```

**How it works, step by step**

Check each spot and its neighbours, and plant immediately so the next spot sees the new flower.

### M56. Cheapest Flight With At Most K Stops

**The problem:** Find the cheapest price from source to destination using at most k stops. Flights are one-way.

**Input:** `cities m, m lines "from to price", then source destination k Sample: 3 3 / 0 1 100 / 1 2 100 / 0 2 500 / 0 2 1`

**Output:** `price, or -1 -> 200`

**The idea:** Bellman-Ford, k + 1 rounds. Each round reads the previous round's copy so it adds only one flight.

**Speed:** O(k x m)

```java
static void cheapestFlightWithStops(Scanner sc) {
    int cities = sc.nextInt();
    int m = sc.nextInt();
    int[][] flights = new int[m][];
    for (int i = 0; i < m; i++) {
        flights[i] = readInts(sc, 3);
    }
    int source = sc.nextInt();
    int destination = sc.nextInt();
    int k = sc.nextInt();
    long[] cost = new long[cities];
    Arrays.fill(cost, Long.MAX_VALUE);
    cost[source] = 0;
    for (int round = 0; round <= k; round++) {
        long[] next = cost.clone();
        for (int[] flight : flights) {
            if (cost[flight[0]] != Long.MAX_VALUE) {
                next[flight[1]] = Math.min(next[flight[1]], cost[flight[0]] + flight[2]);
            }
        }
        cost = next;
    }
    System.out.println(cost[destination] == Long.MAX_VALUE ? -1 : cost[destination]);
}
```

**How it works, step by step**

Cities 0,1,2 and k=1: two rounds. 500 after round 1, then 200 through city 1.

### M57. Balanced Brackets (HackerRank classic)

**The problem:** For each string say whether every bracket is closed in the right order.

**Input:** `n, then n bracket strings Sample: 3 / {[()]} {[(])} {{[[(())]]}}`

**Output:** `YES or NO for each -> YES / NO / YES`

**The idea:** Push the closing bracket you expect; each closer must match the top.

```java
static void balancedBrackets(Scanner sc) {
    int n = sc.nextInt();
    for (int i = 0; i < n; i++) {
        Deque<Character> expected = new ArrayDeque<>();
        boolean balanced = true;
        for (char c : sc.next().toCharArray()) {
            if (c == '(') {
                expected.push(')');
            } else if (c == '[') {
                expected.push(']');
            } else if (c == '{') {
                expected.push('}');
            } else if (expected.isEmpty() || expected.pop() != c) {
                balanced = false;
                break;
            }
        }
        System.out.println(balanced && expected.isEmpty() ? "YES" : "NO");
    }
}
```

**How it works, step by step**

For `{[()]}` the stack of expected closers is `} ] )`; each closer matches the top. For `{[(])}`, `]` arrives when `)` is expected → NO.

### M58. Running Median (HackerRank classic)

**The problem:** Numbers arrive one at a time. After each one, print the median.

**Input:** `n, then n numbers Sample: 6 / 12 4 5 3 8 7`

**Output:** `median with one decimal -> 12.0 8.0 5.0 4.5 5.0 6.0 (one per line)`

**The idea:** A max-heap holds the smaller half and a min-heap the bigger half.

**Speed:** O(n log n)

```java
static void runningMedian(Scanner sc) {
    int n = sc.nextInt();
    PriorityQueue<Integer> smaller = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> bigger = new PriorityQueue<>();
    for (int i = 0; i < n; i++) {
        smaller.add(sc.nextInt());
        bigger.add(smaller.poll());             // keeps the halves in order
        if (bigger.size() > smaller.size()) {
            smaller.add(bigger.poll());         // keeps the sizes balanced
        }
        double median = smaller.size() > bigger.size()
                ? smaller.peek()
                : ((long) smaller.peek() + bigger.peek()) / 2.0;
        System.out.println(median);
    }
}
```

**How it works, step by step**

After 12: median 12. After 4: (4+12)/2 = 8. After 5: 5. Adding to `smaller`, moving its largest to `bigger`, then rebalancing keeps both halves correct.

### M59. Maximum Subarray (Kadane)

**The problem:** Find the largest sum of any continuous part of the array.

**Input:** `n, then the array Sample: 9 / -2 1 -3 4 -1 2 1 -5 4`

**Output:** `largest sum -> 6`

**The idea:** At each number, either extend the previous part or start again here.

**Speed:** O(n)

```java
static void maximumSubarray(Scanner sc) {
    int n = sc.nextInt();
    int[] numbers = readInts(sc, n);
    long current = numbers[0];
    long best = numbers[0];
    for (int i = 1; i < n; i++) {
        current = Math.max(numbers[i], current + numbers[i]);
        best = Math.max(best, current);
    }
    System.out.println(best);
}
```

**How it works, step by step**

`current = max(number, current + number)`: a negative history is dropped. The example's best piece is `4 -1 2 1` = 6.

### M60. Lowest Common Ancestor in a BST

**The problem:** Find the deepest node that has both values in its subtree.

**Input:** `n, the BST insert order, then two values that are in the tree Sample: 7 / 6 2 8 0 4 7 9 / 2 8`

**Output:** `the ancestor value -> 6`

**The idea:** Walk down from the root. The first node that lies between the two values (or equals one) is the answer.

**Speed:** O(height)

```java
static void lowestCommonAncestor(Scanner sc) {
    int n = sc.nextInt();
    TreeNode root = null;
    for (int i = 0; i < n; i++) {
        root = insertIntoBst(root, sc.nextInt());
    }
    int first = sc.nextInt();
    int second = sc.nextInt();
    TreeNode node = root;
    while (node != null) {
        if (first < node.value && second < node.value) {
            node = node.left;
        } else if (first > node.value && second > node.value) {
            node = node.right;
        } else {
            System.out.println(node.value);
            return;
        }
    }
}
```

**How it works, step by step**

Values 2 and 8 with root 6: one is smaller and one bigger, so the paths split at 6.

---

# Part 5: How to study this

1. Read Part 0 until the data structures and Big-O feel familiar.
2. Pick one question. Read only the problem, and try it on paper for 15 minutes.
3. Read the explanation here, then the code.
4. Trace the code with a small input, writing each variable's value line by line.
5. Close the file and write it yourself. Revisit after a few days.

**First ten to learn:** Part 1 Q1, Q11, Q14, then Part 3 Q2, Q8, Q14, Q23, Q24, Q29, and Part 2 Q37.

**Saying it in an interview:** state the simple solution and its cost, then the better idea, then edge cases (empty input, one item, negatives, very large values).
