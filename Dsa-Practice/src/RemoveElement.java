import java.util.Arrays;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int num : nums) {
            if (num != val) {
                nums[k++] = num;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        RemoveElement solution = new RemoveElement();

        // Example 1
        int[] nums1 = {3, 2, 2, 3};
        int val1 = 3;
        System.out.println("Test 1: Input=" + Arrays.toString(nums1) + ", val=" + val1);
        int k1 = solution.removeElement(nums1, val1);
        System.out.println("Expected k: 2, Got k: " + k1);
        System.out.println("First k elements: " + Arrays.toString(Arrays.copyOf(nums1, k1)));
        System.out.println();

        // Example 2
        int[] nums2 = {0, 1, 2, 2, 3, 0, 4, 2};
        int val2 = 2;
        System.out.println("Test 2: Input=" + Arrays.toString(nums2) + ", val=" + val2);
        int k2 = solution.removeElement(nums2, val2);
        System.out.println("Expected k: 5, Got k: " + k2);
        System.out.println("First k elements: " + Arrays.toString(Arrays.copyOf(nums2, k2)));
        System.out.println();

        // Extra test: val not present
        int[] nums3 = {1, 2, 3};
        int val3 = 5;
        System.out.println("Test 3: Input=" + Arrays.toString(nums3) + ", val=" + val3);
        int k3 = solution.removeElement(nums3, val3);
        System.out.println("Expected k: 3, Got k: " + k3);
        System.out.println("First k elements: " + Arrays.toString(Arrays.copyOf(nums3, k3)));
        System.out.println();

        // Extra test: all elements equal val
        int[] nums4 = {4, 4, 4};
        int val4 = 4;
        System.out.println("Test 4: Input=" + Arrays.toString(nums4) + ", val=" + val4);
        int k4 = solution.removeElement(nums4, val4);
        System.out.println("Expected k: 0, Got k: " + k4);
        System.out.println("First k elements: " + Arrays.toString(Arrays.copyOf(nums4, k4)));
        System.out.println();

        // Extra test: empty array
        int[] nums5 = {};
        int val5 = 1;
        System.out.println("Test 5: Input=" + Arrays.toString(nums5) + ", val=" + val5);
        int k5 = solution.removeElement(nums5, val5);
        System.out.println("Expected k: 0, Got k: " + k5);
        System.out.println("First k elements: " + Arrays.toString(Arrays.copyOf(nums5, k5)));
    }
}