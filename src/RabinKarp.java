import java.util.ArrayList;
import java.util.List;

public class RabinKarp {

    // Prime number for hashing (large prime to reduce collisions)
    private static final int PRIME = 101;

    // Base for polynomial rolling hash (usually size of alphabet)
    private static final int BASE = 256;


    private static long computeHash(String str, int length) {
        long hash = 0;

        for (int i = 0; i < length; i++) {
            //  hash = (hash * BASE + character) % PRIME
            hash = (hash * BASE + str.charAt(i)) % PRIME;
        }

        return hash;
    }


    private static long recalculateHash(long oldHash, char oldChar, char newChar, long power) {
        // Remove contribution of leftmost character
        long newHash = oldHash - (oldChar * power) % PRIME;

        // Ensure non-negative value
        if (newHash < 0) {
            newHash += PRIME;
        }

        // Shift left and add new character
        newHash = (newHash * BASE + newChar) % PRIME;

        return newHash;
    }

    public static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();

        // Handle edge cases
        if (pattern == null || pattern.isEmpty()) {
            return matches;
        }
        if (text == null || text.isEmpty()) {
            return matches;
        }
        if (pattern.length() > text.length()) {
            return matches;
        }

        int n = text.length();
        int m = pattern.length();

        // Compute hash value for pattern
        long patternHash = computeHash(pattern, m);

        // Compute hash value for first window of text
        long textHash = computeHash(text, m);

        // Precompute BASE^(m-1) % PRIME for rolling hash
        long power = 1;
        for (int i = 0; i < m - 1; i++) {
            power = (power * BASE) % PRIME;
        }

        // Slide the pattern over text one character at a time
        for (int i = 0; i <= n - m; i++) {

            // If hash values match, verify character by character
            // (to avoid false positives from hash collisions)
            if (patternHash == textHash) {
                // Double-check by comparing actual characters
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    matches.add(i);
                }
            }

            // Calculate hash for next window using rolling hash
            // Remove first character, add next character
            if (i < n - m) {
                textHash = recalculateHash(
                        textHash,
                        text.charAt(i),
                        text.charAt(i + m),
                        power
                );
            }
        }

        return matches;
    }


    public static long getHash(String str) {
        return computeHash(str, str.length());
    }
}