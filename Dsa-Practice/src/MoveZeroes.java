import java.util.Arrays;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int insertPos = 0;

        // Move all non-zero elements to the front, preserving order
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }

        // Fill the remaining positions with 0
        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes solution = new MoveZeroes();

        // Example 1
        int[] nums1 = {0, 1, 0, 3, 12};
        System.out.println("Test 1: Input=" + Arrays.toString(nums1));
        solution.moveZeroes(nums1);
        System.out.println("Expected: [1, 3, 12, 0, 0], Got: " + Arrays.toString(nums1));
        System.out.println();

        // Example 2
        int[] nums2 = {0};
        System.out.println("Test 2: Input=" + Arrays.toString(nums2));
        solution.moveZeroes(nums2);
        System.out.println("Expected: [0], Got: " + Arrays.toString(nums2));
        System.out.println();

        // Extra test: no zeros
        int[] nums3 = {1, 2, 3};
        System.out.println("Test 3: Input=" + Arrays.toString(nums3));
        solution.moveZeroes(nums3);
        System.out.println("Expected: [1, 2, 3], Got: " + Arrays.toString(nums3));
        System.out.println();

        // Extra test: all zeros
        int[] nums4 = {0, 0, 0};
        System.out.println("Test 4: Input=" + Arrays.toString(nums4));
        solution.moveZeroes(nums4);
        System.out.println("Expected: [0, 0, 0], Got: " + Arrays.toString(nums4));
        System.out.println();

        // Extra test: zeros already at the end
        int[] nums5 = {1, 2, 0, 0};
        System.out.println("Test 5: Input=" + Arrays.toString(nums5));
        solution.moveZeroes(nums5);
        System.out.println("Expected: [1, 2, 0, 0], Got: " + Arrays.toString(nums5));
    }
}