package org.example;

public class FirstMissingPositive {

    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n
                    && nums[nums[i] - 1] != nums[i]) {
                // swap nums[i] with nums[ nums[i] - 1 ]
                int targetIndex = nums[i] - 1;
                int tmp = nums[targetIndex];
                nums[targetIndex] = nums[i];
                nums[i] = tmp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }

    public static void main(String[] args) {
        int[] input = {3, 4, -1, 1};
        int missing = firstMissingPositive(input);
        System.out.println("First missing positive: " + missing);
    }
}

