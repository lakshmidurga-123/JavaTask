package org.example;

public class FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        // Phase 1: find intersection point in the "cycle"
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: find the entrance to the cycle (duplicate)
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2};
        int dup = findDuplicate(arr);
        System.out.println("Duplicate number is: " + dup);
    }
}
