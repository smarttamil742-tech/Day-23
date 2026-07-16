//1493. Longest Subarray of 1's After Deleting One Element
public class longestSubarrayofAfterDeletingOneElement {

    public static int longestSubarray(int[] nums) {

        int left = 0;
        int zeroCount = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] == 0) {
                zeroCount++;
            }

            // Allow at most one zero in the window
            while (zeroCount > 1) {

                if (nums[left] == 0) {
                    zeroCount--;
                }

                left++;
            }

            // Delete one element (the zero if present, or one 1 if all are 1s)
            maxLength = Math.max(maxLength, right - left);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        // Example 1
        int[] nums = {1, 1, 0, 1};

        int result = longestSubarray(nums);

        System.out.println("Longest Subarray = " + result);
    }
}