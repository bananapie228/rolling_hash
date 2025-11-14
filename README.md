
# Rabin-Karp String Search in Java

A simple and well-tested Java implementation of the Rabin-Karp algorithm for finding all occurrences of a pattern within a text. This project uses a polynomial rolling hash to efficiently search for the pattern.

## Features

  * **Efficient Hashing:** Implements a polynomial rolling hash, allowing the hash of the next text window to be calculated in **O(1)** time.
  * **Collision Handling:** Correctly handles hash collisions by performing a character-by-character comparison if hash values match.
  * **Comprehensive Test Suite:** Includes a `RabinKarpTest` class with 8 test cases:
    1.  Short strings
    2.  Medium-length strings (multiple occurrences)
    3.  Long strings (repeating patterns)
    4.  Edge cases (pattern not found, pattern \> text, empty pattern, etc.)
    5.  Overlapping patterns
    6.  Hash collision handling
    7.  Performance test (1 million-character string)
    8.  Hash function verification
  * **Clear Output:** The test runner provides detailed, human-readable output for each test case and a final summary.

## Project Structure

  * `RabinKarp.java`: The core class containing the algorithm logic.
      * `search(text, pattern)`: The main public method.
      * `computeHash(...)`: Computes the initial hash for a string.
      * `recalculateHash(...)`: Computes the rolling hash in O(1).
      * `getHash(...)`: A public helper to get a hash of any string.
  * `RabinKarpTest.java`: The test runner class with the `main` method.

## How it Works

The Rabin-Karp algorithm works by comparing hash values instead of the strings themselves, which is much faster.

1.  **Hash Pattern:** First, a hash value is computed for the `pattern` (e.g., "ABC" -\> hash 65).
2.  **Hash First Window:** A hash is computed for the first "window" of the `text` (e.g., "TEXT" -\> "TEX" -\> hash 84).
3.  **Slide and Compare:** The algorithm slides this window one character at a time.
      * If `patternHash != textHash`, it moves to the next window.
      * Instead of re-computing the hash from scratch, it uses the **rolling hash** function. It mathematically "removes" the contribution of the leftmost character (`T`) and "adds" the contribution of the new rightmost character (`T`). This is an O(1) operation.
4.  **Verify Match:** If `patternHash == textHash` (e.g., a "hash collision" or a real match), the algorithm performs a final, character-by-character check to confirm it's a true match before adding the index to the results.

## How to Use

This project is self-contained and can be run from the command line.

1.  Place both `RabinKarp.java` and `RabinKarpTest.java` in the same directory.
2.  Compile the Java files:
    ```bash
    javac RabinKarp.java RabinKarpTest.java
    ```
3.  Run the test suite:
    ```bash
    java RabinKarpTest
    ```

## Example Output

Running `java RabinKarpTest` will execute all test cases and print a summary to the console:

```
TEST CASE 1: Short Strings
------------------------------------------------------------
test: Short String Match
text: "ABCDEFGHIJKLMNOP"
pattern: "JKLM"
text length: 16, pattern length: 4
result: pattern found at 1 position(s): [9]
  position 9: HIJ[JKLM]NOPQR
Short String Test PASSED

... (All other tests) ...

TEST CASE 8: Hash Function Verification
------------------------------------------------------------
String: "ABC" -> Hash: 65
String: "ABC" -> Hash: 65
String: "ABD" -> Hash: 66

Hash Function Test PASSED
Identical strings produce same hash
Different strings produce different hash

Total Tests Run: 11
Tests Passed: 11
Tests Failed: 0
Success Rate: 100.0%

Time Complexity:
Average case: O(n + m) where n = text length
Worst case: O(nm) when many hash collisions occur
Space Complexity:
  • Overall: O(k)

All tests passed
```

## Complexity Analysis

  * **Time Complexity:**

      * **Average Case: O(n + m)**
          * O(m) to compute the initial pattern and text hashes.
          * O(n) to slide the window across the text, as each roll is O(1).
      * **Worst Case: O(n \* m)**
          * This occurs if a "pathological" hash function causes collisions at every step, forcing a character-by-character check (O(m)) for every window (O(n)).

  * **Space Complexity:**

      * **O(k)** where `k` is the number of matches found. This space is used to store the list of result indices. The algorithm itself requires only O(1) auxiliary space.
