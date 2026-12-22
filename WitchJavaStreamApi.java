import java.time.LocalDate;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * JAVA STREAM API - coding questions and answers for a 7 years experience interview
 * (Wipro, Infosys, TCS, Cognizant, HCL and similar).
 *
 * Every question has:
 *   Question  : worded the way an interviewer asks it
 *   Example   : input and expected result
 *   Idea      : how to approach it (where it helps)
 *   Follow-up : the next thing the interviewer may ask, with a short answer
 * "Sample data" means the employee and order lists defined in this file.
 *
 * SECTION A : Numbers                 Q1  - Q15
 * SECTION B : Strings                 Q16 - Q30
 * SECTION C : Employees (most asked)  Q31 - Q55
 * SECTION D : flatMap and Orders      Q56 - Q63
 * SECTION E : Advanced (senior level) Q64 - Q75
 * SECTION F : Theory questions
 *
 * Works on Java 8 or newer.
 *
 * Run:  javac WitchJavaStreamApi.java && java WitchJavaStreamApi
 */
public class WitchJavaStreamApi {

    // =====================================================================
    // Sample data classes
    // =====================================================================

    static class Employee {
        private final int id;
        private final String name;
        private final String department;
        private final String gender;
        private final String city;
        private final double salary;
        private final int age;
        private final LocalDate joiningDate;

        Employee(int id, String name, String department, String gender, String city,
                 double salary, int age, LocalDate joiningDate) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.gender = gender;
            this.city = city;
            this.salary = salary;
            this.age = age;
            this.joiningDate = joiningDate;
        }

        int getId() { return id; }
        String getName() { return name; }
        String getDepartment() { return department; }
        String getGender() { return gender; }
        String getCity() { return city; }
        double getSalary() { return salary; }
        int getAge() { return age; }
        LocalDate getJoiningDate() { return joiningDate; }

        @Override
        public String toString() {
            return name;
        }
    }

    static class Order {
        private final String customer;
        private final List<String> items;
        private final double amount;

        Order(String customer, double amount, String... items) {
            this.customer = customer;
            this.amount = amount;
            this.items = Arrays.asList(items);
        }

        String getCustomer() { return customer; }
        List<String> getItems() { return items; }
        double getAmount() { return amount; }
    }

    static List<Employee> employees() {
        return Arrays.asList(
                new Employee(1, "Amit", "IT", "M", "Pune", 90000, 32, LocalDate.of(2019, 3, 10)),
                new Employee(2, "Neha", "IT", "F", "Bangalore", 120000, 38, LocalDate.of(2016, 7, 1)),
                new Employee(3, "Ravi", "HR", "M", "Pune", 50000, 29, LocalDate.of(2022, 1, 15)),
                new Employee(4, "Sara", "HR", "F", "Chennai", 65000, 35, LocalDate.of(2018, 11, 20)),
                new Employee(5, "John", "Finance", "M", "Bangalore", 80000, 41, LocalDate.of(2015, 5, 5)),
                new Employee(6, "Priya", "Finance", "F", "Chennai", 80000, 27, LocalDate.of(2023, 8, 8)),
                new Employee(7, "Karan", "IT", "M", "Pune", 105000, 30, LocalDate.of(2021, 4, 12)));
    }

    // =====================================================================
    // SECTION A : Numbers
    // =====================================================================

    static void numberQuestions() {
        List<Integer> numbers = Arrays.asList(5, 3, 8, 3, 9, 1, 5, 7, 2, 8);

        // Q1. Question: You are given a list of integers. Using a single stream, separate
        //               it into two groups, even and odd, and keep the original order
        //               inside each group.
        //   Example  : [5,3,8,2] -> {false=[5,3], true=[8,2]}
        //   Idea     : partitioningBy always gives two groups: true and false.
        //   Follow-up: Why partitioningBy and not groupingBy? -> It always returns both
        //              keys, even if one group is empty.
        Map<Boolean, List<Integer>> evenAndOdd = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        print("Q1  even/odd", evenAndOdd);

        // Q2. Question: A list contains repeated numbers. Return a new list where each
        //               number appears only once, in the order it was first seen. Do not
        //               change the original list.
        //   Example  : [5,3,8,3,5] -> [5,3,8]
        //   Follow-up: How does distinct() compare items? -> With equals() and
        //              hashCode().
        List<Integer> distinctNumbers = numbers.stream().distinct().collect(Collectors.toList());
        print("Q2  distinct", distinctNumbers);

        // Q3. Question: Find every number that appears more than once in a list. Each
        //               duplicate must be reported only once.
        //   Example  : [5,3,8,3,5] -> [5,3]
        //   Idea     : Count every number, keep those seen more than once.
        //   Follow-up: Another way? -> filter(n -> !set.add(n)), but it relies on outside
        //              state and is unsafe in parallel.
        List<Integer> duplicateNumbers =
                numbers.stream()
                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                        .entrySet().stream()
                        .filter(e -> e.getValue() > 1)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());
        print("Q3  duplicates", duplicateNumbers);

        // Q4. Question: Find the largest and the smallest value in a list of integers
        //               using streams.
        //   Example  : [5,3,9,1] -> max 9, min 1
        //   Idea     : get() is safe only because we know the list is not empty.
        //   Follow-up: What if the list is empty? -> max() returns an empty Optional and
        //              get() throws NoSuchElementException.
        int maxNumber = numbers.stream().max(Comparator.naturalOrder()).get();
        print("Q4  max", maxNumber);
        int minNumber = numbers.stream().min(Comparator.naturalOrder()).get();
        print("Q4  min", minNumber);

        // Q5. Question: Calculate the total and the average of all numbers in a list.
        //   Example  : [2,4,6] -> sum 12, average 4.0
        //   Idea     : mapToInt avoids boxing and gives sum() and average().
        //   Follow-up: Why mapToInt? -> It avoids boxing and provides sum() and
        //              average().
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        print("Q5  sum", sum);
        double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        print("Q5  average", average);

        // Q6. Question: Sort a list of integers from small to large, and then from large
        //               to small, without modifying the input.
        //   Example  : [3,1,2] -> [1,2,3] and [3,2,1]
        //   Follow-up: Does sorted() sort the source list? -> No, it only orders the
        //              stream.
        List<Integer> ascending = numbers.stream().sorted().collect(Collectors.toList());
        print("Q6  ascending", ascending);
        List<Integer> descending = numbers.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
        print("Q6  descending", descending);

        // Q7. Question: Find the second highest number. The highest value may appear
        //               several times and must not be counted twice.
        //   Example  : [9,9,8,1] -> 8
        //   Follow-up: What if there is only one distinct value? -> findFirst() is empty,
        //              so orElse gives the fallback.
        Integer secondHighest =
                numbers.stream()
                        .distinct()
                        .sorted(Collections.reverseOrder())
                        .skip(1)
                        .findFirst()
                        .orElse(null);
        print("Q7  second highest", secondHighest);

        // Q8. Question: Return the three smallest and the three largest numbers from a
        //               list.
        //   Example  : [5,1,9,3,7] -> [1,3,5] and [9,7,5]
        //   Follow-up: Complexity? -> O(n log n) due to sorting. A heap of size 3 gives
        //              O(n log 3).
        List<Integer> threeSmallest = numbers.stream().sorted().limit(3).collect(Collectors.toList());
        print("Q8  three smallest", threeSmallest);
        List<Integer> threeLargest =
                numbers.stream()
                        .sorted(Collections.reverseOrder()).limit(3).collect(Collectors.toList());
        print("Q8  three largest", threeLargest);

        // Q9. Question: Take only the even numbers, square each one, and return the sum
        //               of the squares.
        //   Example  : [1,2,3,4] -> 4 + 16 = 20
        //   Follow-up: Does the order of filter and map matter? -> Filter first so fewer
        //              items are mapped.
        int evenSquaresSum =
                numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .mapToInt(n -> n * n)
                        .sum();
        print("Q9  even squares sum", evenSquaresSum);

        // Q10. Question: From a list of integers, pick all the numbers whose first digit
        //                is 1.
        //   Example  : [10,15,8,49,112] -> [10,15,112]
        //   Follow-up: How would you do it without Strings? -> Divide by 10 until one
        //              digit is left.
        List<String> startingWithOne =
                Stream.of(10, 15, 8, 49, 25, 98, 112)
                        .map(String::valueOf)
                        .filter(s -> s.startsWith("1"))
                        .collect(Collectors.toList());
        print("Q10 start with 1", startingWithOne);

        // Q11. Question: Multiply all the numbers in a list using reduce().
        //   Example  : [1,2,3,4,5] -> 120
        //   Idea     : reduce(identity, accumulator). The identity for multiply is 1.
        //   Follow-up: What is the identity value? -> The starting value that changes
        //              nothing: 1 for multiply, 0 for add.
        int product = Stream.of(1, 2, 3, 4, 5).reduce(1, (a, b) -> a * b);
        print("Q11 product", product);

        // Q12. Question: Print all the prime numbers between 1 and 50 using only streams,
        //                with no for loop.
        //   Example  : 2, 3, 5, 7, 11 ... 47
        //   Idea     : A number is prime if nothing from 2 to its square root divides it.
        //   Follow-up: Why only up to the square root? -> A larger factor always has a
        //              smaller partner.
        List<Integer> primes =
                IntStream.rangeClosed(2, 50)
                        .filter(n -> IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0))
                        .boxed()
                        .collect(Collectors.toList());
        print("Q12 primes", primes);

        // Q13. Question: Generate the first 10 Fibonacci numbers with a stream.
        //   Example  : 0 1 1 2 3 5 8 13 21 34
        //   Idea     : Carry a pair {current, next} and keep only the current value.
        //   Follow-up: Why is limit() needed? -> iterate() is infinite.
        List<Long> fibonacci =
                Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                        .limit(10)
                        .map(f -> f[0])
                        .collect(Collectors.toList());
        print("Q13 fibonacci", fibonacci);

        // Q14. Question: You have two integer arrays. Combine them into one sorted list
        //                with no repeated values.
        //   Example  : {5,1,3} + {4,3,2} -> [1,2,3,4,5]
        //   Follow-up: Why boxed()? -> Collectors need objects, and IntStream holds
        //              primitives.
        List<Integer> mergedNumbers =
                IntStream.concat(
                                Arrays.stream(new int[]{5, 1, 3}), Arrays.stream(new int[]{4, 3, 2}))
                        .distinct()
                        .sorted()
                        .boxed()
                        .collect(Collectors.toList());
        print("Q14 merge arrays", mergedNumbers);

        // Q15. Question: Given two lists, return the values present in both, each only
        //                once.
        //   Example  : [1,3,8] and [3,8,100] -> [3,8]
        //   Idea     : A Set makes contains() fast: O(1) instead of O(n).
        //   Follow-up: Why a Set for the second list? -> contains() is much faster than
        //              on a List.
        Set<Integer> other = new TreeSet<>(Arrays.asList(3, 8, 100));
        List<Integer> commonNumbers = numbers.stream().filter(other::contains).distinct().collect(Collectors.toList());
        print("Q15 common", commonNumbers);
    }

    // =====================================================================
    // SECTION B : Strings
    // =====================================================================

    // Turns "abc" into a Stream of 'a', 'b', 'c'. chars() alone gives int codes.
    static Stream<Character> letters(String text) {
        return text.chars().mapToObj(c -> (char) c);
    }

    // Counts each letter and keeps the order in which letters first appear.
    static Map<Character, Long> letterCount(String text) {
        return letters(text).collect(
                Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
    }

    static void stringQuestions() {
        String word = "programming";
        String sentence = "java is fun and java is powerful";
        List<String> fruits = Arrays.asList("banana", "apple", "cherry", "apple", "date");

        // Q16. Question: Given a word, count how many times each character occurs. Show
        //                characters in the order they first appear.
        //   Example  : "hello" -> {h=1, e=1, l=2, o=1}
        //   Follow-up: Why LinkedHashMap::new? -> A normal groupingBy gives a HashMap
        //              with no order.
        Map<Character, Long> charCount = letterCount(word);
        print("Q16 char count", charCount);

        // Q17. Question: Find the first character in a string that occurs exactly once.
        //   Example  : "swiss" -> w
        //   Follow-up: What if every character repeats? -> orElse(null) is returned.
        Character firstNonRepeating =
                letterCount(word).entrySet().stream()
                        .filter(e -> e.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);
        print("Q17 first non-repeating", firstNonRepeating);

        // Q18. Question: Find the first character, in order of appearance, that occurs
        //                more than once.
        //   Example  : "programming" -> r
        //   Follow-up: Note: this is the first letter that HAS a repeat, not the first
        //              second-occurrence.
        Character firstRepeating =
                letterCount(word).entrySet().stream()
                        .filter(e -> e.getValue() > 1)
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);
        print("Q18 first repeating", firstRepeating);

        // Q19. Question: Given a sentence, count how many times each word is used.
        //   Example  : "java is java" -> {java=2, is=1}
        //   Follow-up: How to ignore case and punctuation? -> Use toLowerCase() and
        //              split("\\W+").
        Map<String, Long> wordCount =
                Arrays.stream(sentence.split("\\s+"))
                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        print("Q19 word count", wordCount);

        // Q20. Question: Find the word that is used the most in a sentence.
        //   Example  : "a b a c" -> a
        //   Follow-up: What if two words tie? -> max() returns one of them; add a second
        //              comparator for a fixed rule.
        String mostRepeatedWord =
                Arrays.stream(sentence.split("\\s+"))
                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("");
        print("Q20 most repeated", mostRepeatedWord);

        // Q21. Question: Return the longest word in a sentence.
        //   Example  : "java is powerful" -> powerful
        //   Follow-up: How to get all words of that length? -> Group by length in a
        //              TreeMap and take the last entry.
        String longestWord =
                Arrays.stream(sentence.split("\\s+"))
                        .max(Comparator.comparingInt(String::length))
                        .orElse("");
        print("Q21 longest word", longestWord);

        // Q22. Question: Reverse the letters of each word but keep the words in their
        //                original positions.
        //   Example  : "I love Java" -> "I evol avaJ"
        //   Follow-up: Why StringBuilder? -> It has reverse(), String does not.
        String eachWordReversed =
                Arrays.stream(sentence.split(" "))
                        .map(w -> new StringBuilder(w).reverse().toString())
                        .collect(Collectors.joining(" "));
        print("Q22 reverse each word", eachWordReversed);

        // Q23. Question: Reverse the order of the words in a sentence, keeping each word
        //                unchanged.
        //   Example  : "I love Java" -> "Java love I"
        //   Idea     : Collect to a list, then reverse the list.
        //   Follow-up: What does collectingAndThen do? -> Runs one more step on the
        //              collected result.
        String wordOrderReversed =
                Arrays.stream(sentence.split(" "))
                        .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                            Collections.reverse(list);
                    return String.join(" ", list);
                }));
        print("Q23 reverse word order", wordOrderReversed);

        // Q24. Question: Check whether a string reads the same forwards and backwards,
        //                without creating a reversed copy.
        //   Example  : madam -> true, hello -> false
        //   Idea     : Compare the two ends, only up to the middle.
        //   Follow-up: Why allMatch? -> It stops at the first mismatch.
        String text = "madam";
        boolean isPalindrome =
                IntStream.range(0, text.length() / 2)
                        .allMatch(i -> text.charAt(i) == text.charAt(text.length() - 1 - i));
        print("Q24 palindrome", isPalindrome);

        // Q25. Question: Two strings are anagrams if they use exactly the same letters.
        //                Check this using streams.
        //   Example  : listen, silent -> true
        //   Follow-up: Faster way? -> Compare two letter-count maps, which is O(n).
        boolean isAnagram = sortLetters("listen").equals(sortLetters("silent"));
        print("Q25 anagram", isAnagram);

        // Q26. Question: You get a list of words. Put all words made of the same letters
        //                into one group.
        //   Example  : eat tea tan ate nat bat -> [[eat,tea,ate],[tan,nat],[bat]]
        //   Idea     : Anagrams give the same key after sorting their letters.
        //   Follow-up: What is the map key? -> The word with its letters sorted.
        Collection<List<String>> anagramGroups =
                Stream.of("eat", "tea", "tan", "ate", "nat", "bat")
                        .collect(Collectors.groupingBy(WitchJavaStreamApi::sortLetters,
                                LinkedHashMap::new, Collectors.toList()))
                        .values();
        print("Q26 anagram groups", anagramGroups);

        // Q27. Question: Count the total number of vowels in a string.
        //   Example  : "programming" -> 3
        //   Follow-up: What about capital letters? -> Convert the text to lower case
        //              first.
        long vowelCount = letters(word).filter(c -> "aeiou".indexOf(c) >= 0).count();
        print("Q27 vowels", vowelCount);

        // Q28. Question: Group a list of words by the number of letters in each word.
        //   Example  : date, apple, banana -> {4=[date], 5=[apple], 6=[banana]}
        //   Follow-up: What is the key type? -> Integer, taken from String::length.
        Map<Integer, List<String>> wordsByLength = fruits.stream().distinct().collect(Collectors.groupingBy(String::length));
        print("Q28 by length", wordsByLength);

        // Q29. Question: Sort words by length, shortest first. Words of equal length must
        //                be in alphabetical order.
        //   Example  : banana, date, apple -> [date, apple, banana]
        //   Follow-up: How do you add a second sort rule? -> thenComparing().
        List<String> sortedByLength =
                fruits.stream()
                        .distinct()
                        .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                        .collect(Collectors.toList());
        print("Q29 sort by length", sortedByLength);

        // Q30. Question: Join all words into one upper case string separated by commas
        //                and wrapped in square brackets.
        //   Example  : a, b -> [A, B]
        //   Follow-up: Why not + in a loop? -> Each step creates a new String.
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
    }

    // =====================================================================
    // SECTION C : Employees (asked in almost every interview)
    // =====================================================================

    static void employeeQuestions() {
        List<Employee> employees = employees();

        // Q31. Question: You have a list of employees. Return the names of those whose
        //                salary is above 75,000.
        //   Example  : Sample data -> [Amit, Neha, John, Priya, Karan]
        //   Follow-up: Does the order of filter and map matter? -> Yes, after map you no
        //              longer have the salary.
        List<String> highEarners =
                employees.stream()
                        .filter(e -> e.getSalary() > 75000)
                        .map(Employee::getName)
                        .collect(Collectors.toList());
        print("Q31 salary > 75000", highEarners);

        // Q32. Question: Find the employee who has the highest salary in the company.
        //   Example  : Sample data -> Neha
        //   Follow-up: Why does max() return Optional? -> The stream could be empty.
        Employee highestPaid =
                employees.stream()
                        .max(Comparator.comparingDouble(Employee::getSalary))
                        .get();
        print("Q32 highest paid", highestPaid);

        // Q33. Question: Find the second highest salary. If two employees share the top
        //                salary, it still counts once.
        //   Example  : 120000, 105000, ... -> 105000
        //   Idea     : distinct() matters: two people may share the top salary.
        //   Follow-up: What happens without distinct()? -> A repeated top salary is
        //              returned again.
        Optional<Double> secondHighestSalary = nthHighestSalary(employees, 2);
        print("Q33 second highest salary", secondHighestSalary);

        // Q34. Question: Write a reusable method that returns the Nth highest salary for
        //                any N.
        //   Example  : N=3 -> 90000, N=20 -> empty
        //   Idea     : It returns Optional, because N may be larger than the data.
        //   Follow-up: Why return Optional? -> N can be larger than the number of
        //              different salaries.
        Optional<Double> thirdHighestSalary = nthHighestSalary(employees, 3);
        print("Q34 3rd highest salary", thirdHighestSalary);
        Optional<Double> twentiethHighestSalary = nthHighestSalary(employees, 20);
        print("Q34 20th highest salary", twentiethHighestSalary);

        // Q35. Question: Several employees may earn the same amount. Return ALL employees
        //                who earn the second highest salary, not just one.
        //   Example  : Sample data -> [Karan]
        //   Idea     : Group by salary in reverse order, then take the second group.
        //   Follow-up: Why a TreeMap with reverseOrder? -> Groups come out from highest
        //              to lowest salary.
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

        // Q36. Question: Group all employees by the department they work in.
        //   Example  : {IT=[Amit,Neha,Karan], HR=[...], ...}
        //   Follow-up: What is the SQL equivalent? -> GROUP BY department.
        Map<String, List<Employee>> byDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));
        print("Q36 by department", byDepartment);

        // Q37. Question: Count how many employees work in each department.
        //   Example  : {Finance=2, HR=2, IT=3}
        //   Follow-up: Why is the value Long? -> Collectors.counting() returns Long.
        Map<String, Long> countByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        print("Q37 count per dept", countByDepartment);

        // Q38. Question: Find the average salary paid in each department.
        //   Example  : {Finance=80000.0, HR=57500.0, IT=105000.0}
        //   Follow-up: What is the second argument of groupingBy? -> The downstream
        //              collector applied to each group.
        Map<String, Double> averageByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)));
        print("Q38 average per dept", averageByDepartment);

        // Q39. Question: Find the total salary cost of each department.
        //   Example  : {Finance=160000.0, HR=115000.0, IT=315000.0}
        //   Follow-up: Which other collector can do this? -> toMap with Double::sum.
        Map<String, Double> totalByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.summingDouble(Employee::getSalary)));
        print("Q39 total per dept", totalByDepartment);

        // Q40. Question: For each department, find the employee with the highest salary.
        //                The result must not contain Optional.
        //   Example  : {Finance=John, HR=Sara, IT=Neha}
        //   Idea     : toMap with BinaryOperator.maxBy avoids the Optional that maxBy
        //              gives.
        //   Follow-up: What happens on a tie? -> This code keeps the first one seen.
        Map<String, Employee> topByDepartment =
                employees.stream()
                        .collect(Collectors.toMap(Employee::getDepartment, Function.identity(),
                                (a, b) -> a.getSalary() >= b.getSalary() ? a : b));
        print("Q40 top per dept", topByDepartment);

        // Q41. Question: For each department, find the second highest salary. Some
        //                departments may not have one.
        //   Example  : Finance -> empty, HR -> 50000, IT -> 105000
        //   Idea     : collectingAndThen = group first, then process each group.
        //              Optional.empty means the department has no second salary.
        //   Follow-up: Why is Finance empty? -> Both employees earn 80000.
        Map<String, Optional<Double>> secondSalaryByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.collectingAndThen(Collectors.toList(),
                                        list -> nthHighestSalary(list, 2))));
        print("Q41 2nd highest per dept", secondSalaryByDepartment);

        // Q42. Question: List the three highest paid employees, highest first.
        //   Example  : Sample data -> [Neha, Karan, Amit]
        //   Follow-up: What if there are fewer than 3? -> limit() returns what exists,
        //              with no error.
        List<Employee> topThree =
                employees.stream()
                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                        .limit(3)
                        .collect(Collectors.toList());
        print("Q42 top 3", topThree);

        // Q43. Question: Sort employees by department name A to Z. Inside the same
        //                department, sort by salary from high to low.
        //   Example  : Finance first, then HR, then IT
        //   Follow-up: Why not call reversed() at the end? -> It would reverse the
        //              department order too.
        List<Employee> sortedEmployees =
                employees.stream()
                        .sorted(Comparator.comparing(Employee::getDepartment)
                                .thenComparing(Employee::getSalary, Comparator.reverseOrder()))
                        .collect(Collectors.toList());
        print("Q43 two level sort", sortedEmployees);

        // Q44. Question: Which department has the highest average salary? Return only its
        //                name.
        //   Example  : Sample data -> IT
        //   Follow-up: How many streams are used? -> Two: one builds the map, one scans
        //              it.
        String bestPaidDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("");
        print("Q44 best paid dept", bestPaidDepartment);

        // Q45. Question: List the departments that have more than two employees.
        //   Example  : Sample data -> [IT]
        //   Idea     : Group first, then filter the map entries (like SQL HAVING).
        //   Follow-up: SQL equivalent? -> GROUP BY with HAVING COUNT(*) > 2.
        List<String> bigDepartments =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                        .entrySet().stream()
                        .filter(e -> e.getValue() > 2)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());
        print("Q45 dept size > 2", bigDepartments);

        // Q46. Question: For each department, count how many male and female employees it
        //                has.
        //   Example  : {IT={F=1, M=2}, ...}
        //   Idea     : A groupingBy inside a groupingBy gives a nested map.
        //   Follow-up: What is the result type? -> Map<String, Map<String, Long>>.
        Map<String, Map<String, Long>> genderByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment,
                                Collectors.groupingBy(Employee::getGender, Collectors.counting())));
        print("Q46 dept and gender", genderByDepartment);

        // Q47. Question: Find the average age of male employees and of female employees.
        //   Example  : {F=33.33, M=33.0}
        //   Follow-up: Return type of averagingInt? -> Double.
        Map<String, Double> averageAgeByGender =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getGender,
                                Collectors.averagingInt(Employee::getAge)));
        print("Q47 average age", averageAgeByGender);

        // Q48. Question: Find the youngest and the oldest employee in the company.
        //   Example  : Sample data -> Priya and John
        //   Follow-up: How to get both in one pass? -> Collectors.teeing in Java 12+, or
        //              summaryStatistics for ages only.
        Employee youngest = employees.stream().min(Comparator.comparingInt(Employee::getAge)).get();
        print("Q48 youngest", youngest);
        Employee oldest = employees.stream().max(Comparator.comparingInt(Employee::getAge)).get();
        print("Q48 oldest", oldest);

        // Q49. Question: Who has the most experience in the company, based on joining
        //                date?
        //   Example  : Sample data -> John (2015)
        //   Follow-up: Does LocalDate work with comparing()? -> Yes, it is Comparable.
        Employee mostSenior =
                employees.stream()
                        .min(Comparator.comparing(Employee::getJoiningDate))
                        .get();
        print("Q49 most senior", mostSenior);

        // Q50. Question: List the employees who joined after the year 2020.
        //   Example  : Sample data -> [Ravi, Priya, Karan]
        //   Follow-up: How to filter by an exact date? -> getJoiningDate().isAfter(date).
        List<Employee> recentJoiners =
                employees.stream()
                        .filter(e -> e.getJoiningDate().getYear() > 2020)
                        .collect(Collectors.toList());
        print("Q50 joined after 2020", recentJoiners);

        // Q51. Question: Group employee names by city, with the cities in alphabetical
        //                order.
        //   Example  : {Bangalore=[Neha,John], Chennai=[...], Pune=[...]}
        //   Idea     : TreeMap keeps keys sorted. mapping() turns Employee into name.
        //   Follow-up: What does mapping() do? -> Changes each item before it is
        //              collected.
        Map<String, List<String>> namesByCity =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getCity, TreeMap::new,
                                Collectors.mapping(Employee::getName, Collectors.toList())));
        print("Q51 by city", namesByCity);

        // Q52. Question: Convert the employee list into a Map from employee id to name.
        //   Example  : {1=Amit, 2=Neha, ...}
        //   Idea     : toMap throws IllegalStateException on a duplicate key unless you
        //              pass a merge function.
        //   Follow-up: What if two employees had the same id? -> IllegalStateException
        //              without a merge function.
        Map<Integer, String> namesById =
                employees.stream()
                        .collect(Collectors.toMap(Employee::getId, Employee::getName));
        print("Q52 id -> name", namesById);

        // Q53. Question: Get the minimum, maximum, total, average and count of salaries
        //                in a single pass.
        //   Example  : count=7, min=50000, max=120000
        //   Follow-up: Why is one pass better? -> The data is read once instead of five
        //              times.
        DoubleSummaryStatistics stats = employees.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));
        print("Q53 statistics", stats);

        // Q54. Question: Find the employees who earn more than the company average
        //                salary.
        //   Example  : Sample data -> [Amit, Neha, Karan]
        //   Idea     : Calculate the average once, not inside the filter.
        //   Follow-up: Why compute the average outside the filter? -> Inside, it would be
        //              recalculated for every employee: O(n^2).
        double average = employees.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        List<Employee> aboveAverage =
                employees.stream()
                        .filter(e -> e.getSalary() > average)
                        .collect(Collectors.toList());
        print("Q54 above average", aboveAverage);

        // Q55. Question: The company gives IT a 10 percent raise. Return each IT name
        //                with the new salary, without changing the Employee objects.
        //   Example  : Amit=99000, Neha=132000, Karan=115500
        //   Idea     : Streams should not modify the source, so build a new result.
        //   Follow-up: Why not use a setter in forEach? -> It changes the source data and
        //              is unsafe in parallel.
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
    }

    // =====================================================================
    // SECTION D : flatMap and Orders
    // =====================================================================

    static void flatMapQuestions() {
        List<Order> orders = Arrays.asList(
                new Order("Asha", 1200, "Laptop bag", "Mouse"),
                new Order("Vikram", 55000, "Laptop"),
                new Order("Asha", 700, "Mouse", "Keyboard"),
                new Order("Meera", 300, "Pen"));

        // Q56. Question: You have a list of lists of numbers. Convert it into one flat
        //                list.
        //   Example  : [[1,2],[3,4],[5]] -> [1,2,3,4,5]
        //   Idea     : map would give a stream of lists. flatMap opens each list.
        //   Follow-up: map vs flatMap? -> map gives a stream of lists, flatMap a stream
        //              of numbers.
        List<Integer> flattened =
                Stream.of(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5))
                        .flatMap(List::stream)
                        .collect(Collectors.toList());
        print("Q56 flatten", flattened);

        // Q57. Question: Each order contains several items. List every distinct item
        //                ordered by anyone, in alphabetical order.
        //   Example  : [Keyboard, Laptop, Laptop bag, Mouse, Pen]
        //   Follow-up: Why flatMap here? -> Each order holds a list of items.
        List<String> uniqueItems =
                orders.stream()
                        .flatMap(o -> o.getItems().stream())
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList());
        print("Q57 unique items", uniqueItems);

        // Q58. Question: A customer can place many orders. Find the total amount spent by
        //                each customer.
        //   Example  : Asha: 1200 + 700 = 1900
        //   Follow-up: Is HashMap order guaranteed? -> No.
        Map<String, Double> totalByCustomer =
                orders.stream()
                        .collect(Collectors.groupingBy(Order::getCustomer,
                                Collectors.summingDouble(Order::getAmount)));
        print("Q58 total per customer", totalByCustomer);

        // Q59. Question: Find the customer who has spent the most money across all their
        //                orders.
        //   Example  : Sample data -> Vikram
        //   Follow-up: Why not max() on the orders? -> That finds the biggest single
        //              order, not the biggest total.
        String topCustomer =
                orders.stream()
                        .collect(Collectors.toMap(Order::getCustomer, Order::getAmount, Double::sum))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("");
        print("Q59 top customer", topCustomer);

        // Q60. Question: For each customer, list the different items they bought, sorted
        //                by name.
        //   Example  : Asha -> [Keyboard, Laptop bag, Mouse]
        //   Idea     : flatten the (customer, item) pairs first, then group.
        //   Follow-up: Java 9 way? -> Collectors.flatMapping.
        Map<String, TreeSet<String>> itemsByCustomer =
                orders.stream()
                        .flatMap(o -> o.getItems().stream()
                                .map(item -> new AbstractMap.SimpleEntry<>(o.getCustomer(), item)))
                        .collect(Collectors.groupingBy(Map.Entry::getKey,
                                Collectors.mapping(Map.Entry::getValue, Collectors.toCollection(TreeSet::new))));
        print("Q60 items per customer", itemsByCustomer);

        // Q61. Question: Find the item that appears in the largest number of order lines.
        //   Example  : Sample data -> Mouse
        //   Follow-up: How to get the top 3? -> Sort entries by value in reverse and
        //              limit(3).
        String popularItem =
                orders.stream()
                        .flatMap(o -> o.getItems().stream())
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("");
        print("Q61 popular item", popularItem);

        // Q62. Question: You have a map of subject to marks. Sort it by marks from high
        //                to low.
        //   Example  : {Math=70, Science=90} -> {Science=90, Math=70}
        //   Idea     : A LinkedHashMap is needed to remember the sorted order.
        //   Follow-up: Why can't the result be a HashMap? -> It would lose the sorted
        //              order.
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

        // Q63. Question: Given an array, find all pairs of elements whose sum is 10. Do
        //                not pair an element with itself.
        //   Example  : {2,8,3,7} -> (2,8), (3,7)
        //   Idea     : j starts after i, so no pair is repeated.
        //   Follow-up: Complexity? -> O(n^2). A set of seen values can make it O(n).
        int[] values = {2, 8, 3, 7, 5, 5};
        List<String> pairs =
                IntStream.range(0, values.length)
                        .boxed()
                        .flatMap(i -> IntStream.range(i + 1, values.length)
                                .filter(j -> values[i] + values[j] == 10)
                                .mapToObj(j -> "(" + values[i] + "," + values[j] + ")"))
                        .collect(Collectors.toList());
        print("Q63 pairs for 10", pairs);
    }

    // =====================================================================
    // SECTION E : Advanced (senior level)
    // =====================================================================

    static void advancedQuestions() {
        List<Employee> employees = employees();

        // Q64. Question: The interviewer asks: what is printed here, and why are 3 and 4
        //                never read? Explain lazy evaluation.
        //   Example  : Only 1 and 2 are read
        //   Idea     : Nothing is printed until the terminal step, and each element goes
        //              through the whole pipeline before the next one starts.
        //   Follow-up: What starts the pipeline? -> The terminal operation, findFirst().
        Stream<Integer> pipeline = Stream.of(1, 2, 3, 4)
                .peek(x -> System.out.println("Q64 read " + x))
                .filter(x -> x % 2 == 0);
        System.out.println("Q64 pipeline built, nothing has run yet");
        pipeline.findFirst();        // stops after 2, so 3 and 4 are never read

        // Q65. Question: What happens if you call a terminal operation twice on the same
        //                stream?
        //   Example  : The second call throws IllegalStateException
        //   Idea     : It throws IllegalStateException.
        //   Follow-up: Fix? -> Create a new stream from the source.
        Stream<String> once = Stream.of("a", "b");
        once.count();
        try {
            once.count();
        } catch (IllegalStateException e) {
            print("Q65 reuse", "IllegalStateException");
        }

        // Q66. Question: You need to run the same pipeline more than once. How can you
        //                avoid rewriting it?
        //   Example  : count 3, first "a"
        //   Idea     : Use a Supplier: it creates a new stream on every get().
        //   Follow-up: Are the results cached? -> No, the work runs again on each get().
        Supplier<Stream<String>> supplier = () -> Stream.of("a", "b", "c");
        String supplierResult = supplier.get().count() + " and " + supplier.get().findFirst().get();
        print("Q66 supplier", supplierResult);

        // Q67. Question: Filter conditions are chosen at run time. Combine two conditions
        //                without writing one long lambda.
        //   Example  : IT AND salary > 100000 -> [Neha, Karan]
        //   Idea     : Predicates can be joined with and(), or(), negate().
        //   Follow-up: Other methods? -> or() and negate().
        Predicate<Employee> inIt = e -> "IT".equals(e.getDepartment());
        Predicate<Employee> wellPaid = e -> e.getSalary() > 100000;
        List<Employee> itAndWellPaid =
                employees.stream()
                        .filter(inIt.and(wellPaid))
                        .collect(Collectors.toList());
        print("Q67 IT and well paid", itAndWellPaid);

        // Q68. Question: Write a custom Collector that joins names with a pipe symbol,
        //                and explain its four parts.
        //   Example  : Amit|Neha|Ravi
        //   Idea     : A collector has: supplier, accumulator, combiner, finisher. The
        //              combiner is used by parallel streams.
        //   Follow-up: When is the combiner called? -> When a parallel stream merges
        //              partial results.
        Collector<String, ?, String> pipeJoin = Collector.of(
                StringBuilder::new,
                (builder, name) -> builder.append(builder.length() == 0 ? "" : "|").append(name),
                (left, right) -> left.length() == 0 ? right
                        : right.length() == 0 ? left : left.append('|').append(right),
                StringBuilder::toString);
        String joinedNames = employees.stream().map(Employee::getName).collect(pipeJoin);
        print("Q68 custom collector", joinedNames);

        // Q69. Question: Keep only one employee for each city, the first one found.
        //                distinct() cannot do this, explain why.
        //   Example  : Sample data -> [Amit, Neha, Sara]
        //   Idea     : distinct() uses equals() on the whole object, so use toMap
        //              instead.
        //   Follow-up: Alternative? -> Override equals/hashCode, but that changes
        //              equality everywhere.
        Collection<Employee> onePerCity =
                employees.stream()
                        .collect(Collectors.toMap(Employee::getCity, Function.identity(),
                                (first, second) -> first, LinkedHashMap::new))
                        .values();
        print("Q69 one per city", onePerCity);

        // Q70. Question: You must save 10 records in batches of 3. Split the list using
        //                streams.
        //   Example  : [[1,2,3],[4,5,6],[7,8,9],[10]]
        //   Idea     : Useful for bulk database inserts or API calls.
        //   Follow-up: Is subList a copy? -> No, it is a view of the original list.
        List<Integer> data = IntStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
        int size = 3;
        List<List<Integer>> batches =
                IntStream.range(0, (data.size() + size - 1) / size)
                        .mapToObj(i -> data.subList(i * size, Math.min((i + 1) * size, data.size())))
                        .collect(Collectors.toList());
        print("Q70 batches", batches);

        // Q71. Question: A list may contain null values. Process it without getting a
        //                NullPointerException.
        //   Example  : [a, null, b] -> [a, b]
        //   Follow-up: Java 9 helper? -> Stream.ofNullable for a single value that may be
        //              null.
        List<String> nonNullValues =
                Stream.of("a", null, "b")
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
        print("Q71 skip nulls", nonNullValues);

        // Q72. Question: Find an employee by id and return the city, or "not found",
        //                without calling get().
        //   Example  : id 99 -> not found
        //   Follow-up: orElse vs orElseGet? -> orElse always evaluates its argument,
        //              orElseGet only when empty.
        String city =
                employees.stream()
                        .filter(e -> e.getId() == 99)
                        .findFirst()
                        .map(Employee::getCity)
                        .orElse("not found");
        print("Q72 city of id 99", city);

        // Q73. Question: Sum the numbers from 1 to 1,000,000 in parallel, and group
        //                employees using a parallel stream.
        //   Example  : 500000500000
        //   Idea     : No shared changing data. reduce needs an associative operation.
        //   Follow-up: Why asLongStream()? -> The total does not fit in an int.
        long parallelSum = IntStream.rangeClosed(1, 1_000_000).parallel().asLongStream().sum();
        print("Q73 parallel sum", parallelSum);
        ConcurrentMap<String, List<Employee>> concurrent = employees.parallelStream()
                .collect(Collectors.groupingByConcurrent(Employee::getDepartment));
        Set<String> departmentNames = new TreeSet<>(concurrent.keySet());
        print("Q73 departments", departmentNames);

        // Q74. Question: All parallel streams share one common pool. How would you run a
        //                heavy one on a separate pool?
        //   Example  : 1..100 -> 5050
        //   Idea     : By default all parallel streams share the common ForkJoinPool, so
        //              one slow task can block others. This trick is widely used but is
        //              not a documented guarantee of the Stream API.
        //   Follow-up: Better option for blocking I/O? -> CompletableFuture with your own
        //              executor.
        ForkJoinPool pool = new ForkJoinPool(2);
        try {
            int poolSum =
                    pool.submit(() ->
                            IntStream.rangeClosed(1, 100).parallel().sum()).join();
            print("Q74 custom pool", poolSum);
        } finally {
            pool.shutdown();
        }

        // Q75. Question: Get count, sum, min, average and max of some numbers in one
        //                terminal operation.
        //   Example  : [4,9,1,7] -> count 4, sum 21
        //   Follow-up: What if the stream is empty? -> min is Integer.MAX_VALUE and max
        //              is Integer.MIN_VALUE.
        IntSummaryStatistics stats = IntStream.of(4, 9, 1, 7).summaryStatistics();
        print("Q75 summary", stats);
    }

    // =====================================================================
    // SECTION F : Theory questions
    // =====================================================================
    //
    // Q: What is a stream?
    // A: A pipeline that processes data: source -> intermediate steps -> terminal
    //    step. It does not store data.
    //
    // Q: Intermediate vs terminal operations?
    // A: Intermediate (filter, map, sorted) return a stream and are lazy.
    //    Terminal (collect, count, reduce, forEach) start the work.
    //
    // Q: Stateless vs stateful operations?
    // A: filter and map look at one item at a time. sorted and distinct must
    //    remember earlier items, so they cost more memory.
    //
    // Q: What are short-circuit operations?
    // A: They can stop early: findFirst, findAny, anyMatch, allMatch, noneMatch,
    //    limit.
    //
    // Q: map vs flatMap?
    // A: map is one to one. flatMap is one to many, joined into one stream.
    //
    // Q: reduce vs collect?
    // A: reduce combines values into a new value each step. collect adds into a
    //    mutable container such as a List or StringBuilder.
    //
    // Q: findFirst vs findAny?
    // A: findFirst respects order. findAny may return any match and can be faster
    //    in parallel.
    //
    // Q: When should you NOT use parallelStream?
    // A: Small data, blocking I/O (database, REST calls), order-dependent logic,
    //    shared mutable data, or sources that split badly such as LinkedList.
    //
    // Q: forEach vs forEachOrdered?
    // A: In a parallel stream forEach has no fixed order; forEachOrdered keeps
    //    the source order.
    //
    // Q: What changed in streams after Java 8?
    // A: Java 9: takeWhile, dropWhile, ofNullable. Java 10: toUnmodifiableList.
    //    Java 12: Collectors.teeing. Java 16: Stream.toList and mapMulti.

    // =====================================================================
    // RUNNER
    // =====================================================================

    private static void print(String label, Object value) {
        System.out.println(label + " => " + value);
    }

    public static void main(String[] args) {
        System.out.println("===== SECTION A : Numbers =====");
        numberQuestions();
        System.out.println("\n===== SECTION B : Strings =====");
        stringQuestions();
        System.out.println("\n===== SECTION C : Employees =====");
        employeeQuestions();
        System.out.println("\n===== SECTION D : flatMap and Orders =====");
        flatMapQuestions();
        System.out.println("\n===== SECTION E : Advanced =====");
        advancedQuestions();
    }
}
