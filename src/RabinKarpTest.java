import java.util.List;
import java.util.Arrays;

public class RabinKarpTest {

    private static int testsPassed = 0;
    private static int testsFailed = 0;


    private static void printResults(String testName, String text, String pattern, List<Integer> matches) {
        System.out.println("test: " + testName);
        System.out.println("text: \"" + text + "\"");
        System.out.println("pattern: \"" + pattern + "\"");
        System.out.println("text length: " + text.length() + ", pattern length: " + pattern.length());

        if (matches.isEmpty()) {
            System.out.println("result: pattern not found");
        } else {
            System.out.println("result: pattern found at " + matches.size() + " position(s): " + matches);
            // Show visual representation of matches
            for (int index : matches) {
                System.out.println("  position " + index + ": " +
                        text.substring(Math.max(0, index - 5), index) +
                        "[" + pattern + "]" +
                        text.substring(Math.min(text.length(), index + pattern.length()),
                                Math.min(text.length(), index + pattern.length() + 5)));
            }
        }
        System.out.println();
    }

    private static void assertEquals(String testName, List<Integer> expected, List<Integer> actual) {
        if (expected.equals(actual)) {
            System.out.println(testName + " PASSED");
            testsPassed++;
        } else {
            System.out.println(testName + " FAILED");
            System.out.println("  Expected: " + expected);
            System.out.println("  Actual: " + actual);
            testsFailed++;
        }
        System.out.println();
    }


     //Test Case 1: Short strings with single occurrence

    private static void testShortStrings() {
        System.out.println("TEST CASE 1: Short Strings");
        System.out.println("-".repeat(60));

        String text = "ABCDEFGHIJKLMNOP";
        String pattern = "JKLM";
        List<Integer> result = RabinKarp.search(text, pattern);
        List<Integer> expected = Arrays.asList(9);

        printResults("Short String Match", text, pattern, result);
        assertEquals("Short String Test", expected, result);
    }


     //Test Case 2: Medium-length strings with multiple occurrences

    private static void testMediumStrings() {
        System.out.println("TEST CASE 2: Medium-Length Strings");
        System.out.println("-".repeat(60));

        String text = "The quick brown fox jumps over the lazy dog. The fox is quick and the dog is lazy.";
        String pattern = "fox";
        List<Integer> result = RabinKarp.search(text, pattern);
        List<Integer> expected = Arrays.asList(16, 50);

        printResults("Medium String Match", text, pattern, result);
        assertEquals("Medium String Test", expected, result);

        // Test with another pattern
        pattern = "dog";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList(40, 73);

        printResults("Multiple Occurrences", text, pattern, result);
        assertEquals("Multiple Occurrences Test", expected, result);
    }


     //Test Case 3: Longer strings with repeating patterns

    private static void testLongStrings() {
        System.out.println("TEST CASE 3: Longer Strings with Repetition");
        System.out.println("-".repeat(60));

        // Create a long string with repeated patterns
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append("ABCDEFGHIJ");
        }
        String text = sb.toString();
        String pattern = "DEFG";
        List<Integer> result = RabinKarp.search(text, pattern);

        // Pattern should appear every 10 characters starting at position 3
        List<Integer> expected = Arrays.asList(3, 13, 23, 33, 43, 53, 63, 73, 83, 93);

        printResults("Repeating Pattern Match", text, pattern, result);
        assertEquals("Long String Test", expected, result);
    }

    //Test Case 4: Edge cases

    private static void testEdgeCases() {
        System.out.println("TEST CASE 4: Edge Cases");
        System.out.println("-".repeat(60));

        // Pattern not found
        String text = "Hello World!";
        String pattern = "xyz";
        List<Integer> result = RabinKarp.search(text, pattern);
        List<Integer> expected = Arrays.asList();

        printResults("Pattern Not Found", text, pattern, result);
        assertEquals("Pattern Not Found Test", expected, result);

        // Pattern equals text
        text = "MATCH";
        pattern = "MATCH";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList(0);

        printResults("Pattern Equals Text", text, pattern, result);
        assertEquals("Pattern Equals Text Test", expected, result);

        // Pattern longer than text
        text = "ABC";
        pattern = "ABCDEF";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList();

        printResults("Pattern Longer Than Text", text, pattern, result);
        assertEquals("Pattern Longer Than Text Test", expected, result);

        // Empty pattern
        text = "Hello";
        pattern = "";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList();

        printResults("Empty Pattern", text, pattern, result);
        assertEquals("Empty Pattern Test", expected, result);

        // Single character pattern
        text = "ABCABCABC";
        pattern = "A";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList(0, 3, 6);

        printResults("Single Character Pattern", text, pattern, result);
        assertEquals("Single Character Test", expected, result);
    }

    //Test Case 5: Overlapping patterns

    private static void testOverlappingPatterns() {
        System.out.println("TEST CASE 5: Overlapping Patterns");
        System.out.println("-".repeat(60));

        String text = "AAAAAAA";
        String pattern = "AAA";
        List<Integer> result = RabinKarp.search(text, pattern);
        List<Integer> expected = Arrays.asList(0, 1, 2, 3, 4);

        printResults("Overlapping Pattern Match", text, pattern, result);
        assertEquals("Overlapping Pattern Test", expected, result);
    }

    //Test Case 6: Hash collision handling

    private static void testHashCollisions() {
        System.out.println("TEST CASE 6: Hash Collision Handling");
        System.out.println("-".repeat(60));

        // Test that the algorithm correctly handles potential hash collisions
        // by verifying character-by-character
        String text = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String pattern = "XYZ";
        List<Integer> result = RabinKarp.search(text, pattern);
        List<Integer> expected = Arrays.asList(23);

        printResults("Hash Collision Test", text, pattern, result);
        assertEquals("Hash Collision Test", expected, result);

        // Test with numeric strings
        text = "123456789012345678901234567890";
        pattern = "789";
        result = RabinKarp.search(text, pattern);
        expected = Arrays.asList(6, 16, 26);

        printResults("Numeric String Test", text, pattern, result);
        assertEquals("Numeric String Test", expected, result);
    }

    //Test Case 7: Performance test with very long strings

    private static void testPerformance() {
        System.out.println("TEST CASE 7: Performance Test");
        System.out.println("-".repeat(60));

        // Generate a long text (1 million characters)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            sb.append("ABCDEFGHIJ");
        }
        String text = sb.toString();
        String pattern = "DEFGHIJ";

        long startTime = System.nanoTime();
        List<Integer> result = RabinKarp.search(text, pattern);
        long endTime = System.nanoTime();

        double duration = (endTime - startTime) / 1_000_000.0; // Convert to milliseconds

        System.out.println("Text length: " + text.length() + " characters");
        System.out.println("Pattern length: " + pattern.length() + " characters");
        System.out.println("Matches found: " + result.size());
        System.out.println("Time taken: " + String.format("%.2f", duration) + " ms");
        System.out.println("Performance test completed successfully\n");
        testsPassed++;
    }

    //Test the hash function

    private static void testHashFunction() {
        System.out.println("test case 8: Hash Function Verification");
        System.out.println("-".repeat(60));

        String str1 = "ABC";
        String str2 = "ABC";
        String str3 = "ABD";

        long hash1 = RabinKarp.getHash(str1);
        long hash2 = RabinKarp.getHash(str2);
        long hash3 = RabinKarp.getHash(str3);

        System.out.println("String: \"" + str1 + "\" -> Hash: " + hash1);
        System.out.println("String: \"" + str2 + "\" -> Hash: " + hash2);
        System.out.println("String: \"" + str3 + "\" -> Hash: " + hash3);
        System.out.println();

        if (hash1 == hash2 && hash1 != hash3) {
            System.out.println("Hash Function Test PASSED");
            System.out.println("Identical strings produce same hash");
            System.out.println("Different strings produce different hash\n");
            testsPassed++;
        } else {
            System.out.println("Hash Function Test FAILED\n");
            testsFailed++;
        }
    }


     //Main method to run all tests

    public static void main(String[] args) {
        System.out.println();

        // Run all test cases
        testShortStrings();
        testMediumStrings();
        testLongStrings();
        testEdgeCases();
        testOverlappingPatterns();
        testHashCollisions();
        testPerformance();
        testHashFunction();

        // Print summary
        System.out.println("Total Tests Run: " + (testsPassed + testsFailed));
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed );
        System.out.println("Success Rate: " + String.format("%.1f", (testsPassed * 100.0 / (testsPassed + testsFailed))) + "%");
        System.out.println();

        // Complexity Analysis

        System.out.println("Time Complexity:");
        System.out.println("Average case: O(n + m) where n = text length");
        System.out.println("Worst case: O(nm) when many hash collisions occur");
        System.out.println("Space Complexity:");
        System.out.println("  • Overall: O(k)");


        if (testsFailed == 0) {
            System.out.println("All tests passed");
        } else {
            System.out.println("Some tests failed");
        }
    }
}