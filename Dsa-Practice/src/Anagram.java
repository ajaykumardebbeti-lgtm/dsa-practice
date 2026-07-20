public class Anagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Anagram solution = new Anagram();

        // Example 1
        String s1 = "anagram";
        String t1 = "nagaram";
        System.out.println("Test 1: s=\"" + s1 + "\", t=\"" + t1 + "\"");
        System.out.println("Expected: true, Got: " + solution.isAnagram(s1, t1));
        System.out.println();

        // Example 2
        String s2 = "rat";
        String t2 = "car";
        System.out.println("Test 2: s=\"" + s2 + "\", t=\"" + t2 + "\"");
        System.out.println("Expected: false, Got: " + solution.isAnagram(s2, t2));
        System.out.println();

        // Extra test: different lengths
        String s3 = "abc";
        String t3 = "bac";
        System.out.println("Test 3: s=\"" + s3 + "\", t=\"" + t3 + "\"");
        System.out.println("Expected: true, Got: " + solution.isAnagram(s3, t3));
        System.out.println();

        // Extra test: empty strings
        String s4 = "";
        String t4 = "";
        System.out.println("Test 4: s=\"" + s4 + "\", t=\"" + t4 + "\"");
        System.out.println("Expected: true, Got: " + solution.isAnagram(s4, t4));
    }
}