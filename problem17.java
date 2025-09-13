import java.util.Scanner;

public class problem17 {

    static boolean isAnagram(String a, String b) {
        // Convert both strings to lowercase
        a = a.toLowerCase();
        b = b.toLowerCase();

        // If lengths differ, not anagrams
        if (a.length() != b.length()) {
            return false;
        }

        // Frequency arrays for 26 English letters
        int[] freq = new int[26];

        // Count characters from 'a'
        for (char c : a.toCharArray()) {
            freq[c - 'a']++;
        }

        // Subtract counts using 'b'
        for (char c : b.toCharArray()) {
            freq[c - 'a']--;
        }

        // If all counts are zero, strings are anagrams
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a = scan.next();
        String b = scan.next();
        scan.close();

        boolean ret = isAnagram(a, b);
        System.out.println(ret ? "Anagrams" : "Not Anagrams");
    }
}

