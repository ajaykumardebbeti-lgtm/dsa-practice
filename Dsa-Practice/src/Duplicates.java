import java.util.HashSet;
        import java.util.Set;

public class Duplicates {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Duplicates solution = new Duplicates();

        // Example 1
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("Test 1: nums=" + java.util.Arrays.toString(nums1));
        System.out.println("Expected: true, Got: " + solution.containsDuplicate(nums1));
        System.out.println();

        // Example 2
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 2: nums=" + java.util.Arrays.toString(nums2));
        System.out.println("Expected: false, Got: " + solution.containsDuplicate(nums2));
        System.out.println();

        // Example 3
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println("Test 3: nums=" + java.util.Arrays.toString(nums3));
        System.out.println("Expected: true, Got: " + solution.containsDuplicate(nums3));
        System.out.println();

        // Extra test: empty array
        int[] nums4 = {};
        System.out.println("Test 4: nums=" + java.util.Arrays.toString(nums4));
        System.out.println("Expected: false, Got: " + solution.containsDuplicate(nums4));
        System.out.println();

        // Extra test: single element
        int[] nums5 = {7};
        System.out.println("Test 5: nums=" + java.util.Arrays.toString(nums5));
        System.out.println("Expected: false, Got: " + solution.containsDuplicate(nums5));
    }
}