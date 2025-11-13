import java.util.*;

public class KMPMatcher {

    /*
     Computes the Longest Prefix Suffix array for the pattern.
      LPS[i] stores the length of the longest proper prefix of pattern[0..i]
      which is also a suffix of pattern[0..i]
     */
    public int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    /*
      Searches for all occurrences of the pattern in the text using the KMP algorithm.
      Returns a list of starting indices where the pattern appears in the text.
     */
    public List<Integer> search(String text, String pattern) {
        List<Integer> result = new ArrayList<>();

        if (pattern.length() == 0) return result;

        int[] lps = computeLPS(pattern);
        int i = 0;
        int j = 0;

        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                result.add(i - j);
                j = lps[j - 1];
            } else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return result;
    }
}
