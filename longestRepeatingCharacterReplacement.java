public class longestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {

        int[] count = new int[26];

        int left = 0;
        int maxCount = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            count[s.charAt(right) - 'A']++;

            // Maximum frequency of a single character in the current window
            maxCount = Math.max(maxCount, count[s.charAt(right) - 'A']);

            // If replacements needed are more than k, shrink the window
            while ((right - left + 1) - maxCount > k) {

                count[s.charAt(left) - 'A']--;
                left++;
            }

            // Update maximum window size
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        // Example 1
        String s = "ABAB";
        int k = 2;

        int result = characterReplacement(s, k);

        System.out.println("Longest Length = " + result);
    }
}