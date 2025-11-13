public class Main {

    public static void main(String[] args) {
        KMPMatcher matcher = new KMPMatcher();

        String t1 = "ababa";
        String p1 = "aba";
        System.out.println("Short Test: " + matcher.search(t1, p1));

        String t2 = "the quick brown fox jumps over the lazy dog";
        String p2 = "the";
        System.out.println("Medium Test: " + matcher.search(t2, p2));

        String t3 = "aaaaaabaaaaaabaaaaaaabaaaaaaaabaaaaaaabaaaaaabaaaaaabaaaaa";
        String p3 = "aaaaaab";
        System.out.println("Long Test: " + matcher.search(t3, p3));
    }
}
