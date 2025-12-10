package org.example;

import java.util.HashMap;
import java.util.Map;

public class CountSubarraysSumK {
    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);  // prefix sum 0 occurs once before we start

        int currentSum = 0;
        int count = 0;

        for (int num : nums) {
            currentSum += num;

            if (prefixCount.containsKey(currentSum - k)) {
                count += prefixCount.get(currentSum - k);
            }
            prefixCount.put(currentSum,
                    prefixCount.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1};
        int K = 2;
        int result = subarraySum(arr, K);
        System.out.println("Number of subarrays with sum = " + K + ": " + result);
    }
}
