//1456. Maximum Number of Vowels in a Substring of Given Length
public class maximumNumberofVowelsinaSubstringofGivenLength {

    // Function to check if a character is a vowel
    public static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u';
    }

    public static int maxVowels(String s, int k) {

        int count = 0;

        // Count vowels in the first window
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                count++;
            }
        }

        int maxCount = count;

        // Slide the window
        for (int i = k; i < s.length(); i++) {

            // Remove leftmost character
            if (isVowel(s.charAt(i - k))) {
                count--;
            }

            // Add new character
            if (isVowel(s.charAt(i))) {
                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }

    public static void main(String[] args) {

        // Example 1
        String s = "abciiidef";
        int k = 3;

        int result = maxVowels(s, k);

        System.out.println("Maximum Vowels = " + result);
    }
}