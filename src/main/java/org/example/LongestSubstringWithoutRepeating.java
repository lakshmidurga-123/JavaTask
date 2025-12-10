package org.example;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating {
    public static int lengthOfLongestSubstring(String s){
        Map<Character, Integer> lastIndex = new HashMap<>();
        int maxLen = 0;
        int start = 0;  // start index of current window

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (lastIndex.containsKey(c)) {
                start = Math.max(start, lastIndex.get(c));
            }
            // current window length = i - start + 1
            maxLen = Math.max(maxLen, i - start + 1);
            // update the last index of c to i+1
            lastIndex.put(c, i + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        String input = "pwwkew";
        int result = lengthOfLongestSubstring(input);
        System.out.println("Length of longest substring without repeating characters: " + result);
    }
}
