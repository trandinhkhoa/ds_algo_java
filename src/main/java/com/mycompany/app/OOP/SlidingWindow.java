package com.mycompany.app.OOP;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SlidingWindow {
    // https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = left + 1;
        int maxProfit = 0;
        while (right < prices.length) {
           int profit = prices[right] - prices[left];
            if (profit > maxProfit) {
                maxProfit = profit;
            // if there is a loss, it means there is a day X where the price is lower than "left"
            // This means that, if we keep left where it is, even if we found another "right" that bring profit,
            // then it would still be more beneficial to buy on day X.
            // so we move left = right where day X is found
            } else if (profit < 0) {
                left = right;
            }
            right++;
        }
        //whenever there is a price lower than "left", we always move "left" to this position,
        //therefore when right hit prices.length, "left" is guaranteed to be the smallest elem. no point continuing further
        return maxProfit;
    }

    // https://leetcode.com/problems/longest-substring-without-repeating-characters/description/
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> seen = new HashMap<>();

        int left = 0;
        int right = left;
        String curString = "";
        int max = 0;

        while (right < s.length()) {
            // if s[right] is not seen yet, put it in the hash table and update currentString
            if (seen.getOrDefault(s.charAt(right), -1) == -1) {
                curString = curString + s.charAt(right);
                seen.put(s.charAt(right), right);
                if (curString.length() > max) {
                    max = curString.length();
                }
            } else {
                // "remove" from the hashtable char that appear before "right" in the curString
                for (int index = left; index < seen.get(s.charAt(right)); index++){
                    seen.put(s.charAt(index), -1);
                }
                // shrink the window by moving left to the latest occurence of the repetition + 1
                // this guarantee the newString does not have any repetition
                left = seen.get(s.charAt(right)) + 1;

                curString = s.substring(left, right+1);
                // update the index of the repeated char
                seen.put(s.charAt(right), right);
            }
            //expand the window
            right++;

        }
        return max;
    }

    // https://leetcode.com/problems/longest-repeating-character-replacement/description/
    public int characterReplacement(String s, int k) {

        Map<Character, Integer> freqTable = new HashMap<>();

        if (k >= s.length() - 1) {
            return s.length();
        }
        int left = 0;
        int right = k - 1;
        int maxLength = 0;
        int maxFreq = 0;
        for (int i = 0; i <= right; i++) {
            freqTable.put(s.charAt(i), freqTable.getOrDefault(s.charAt(i), 0) + 1);
            if (freqTable.get(s.charAt(i)) > maxFreq) {
                maxFreq = freqTable.get(s.charAt(i));
            }
        }
        right++;
        while (right < s.length()) {
            freqTable.put(s.charAt(right), freqTable.getOrDefault(s.charAt(right), 0) + 1);
            if (freqTable.get(s.charAt(right)) > maxFreq) {
                maxFreq = freqTable.get(s.charAt(right));
            }


            while (right - left + 1 > maxFreq + k) {
                freqTable.put(s.charAt(left), freqTable.get(s.charAt(left)) - 1);
                left++;
                int newMaxFreq = 0;
                for (Map.Entry<Character,Integer> entry : freqTable.entrySet()) {
                    if (entry.getValue() > newMaxFreq) {
                        newMaxFreq = entry.getValue();
                    }
                }
                maxFreq = newMaxFreq;
            }
            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
            }
            right++;
        }

        return maxLength;
    }

    // https://leetcode.com/problems/permutation-in-string/description/
    public boolean checkInclusion(String s1, String s2) {
        // efficiency can be improved by using freqTable instead
        int left = 0;
        int right = s1.length();

        // sort s1
        StringBuilder sortedS1Builder = new StringBuilder();
        char[] s1CharArray = s1.toCharArray();
        Arrays.sort(s1CharArray);
        sortedS1Builder.append(s1CharArray);
        String sortedS1 = sortedS1Builder.toString();

        while (right <= s2.length()) {
            String subString = s2.substring(left, right);
            // sort s2 substring
            StringBuilder sortedSubStringBuilder = new StringBuilder();
            char[] subStringCharArray = subString.toCharArray();
            Arrays.sort(subStringCharArray);
            sortedSubStringBuilder.append(subStringCharArray);
            String sortedSubString = sortedSubStringBuilder.toString();

            if (sortedSubString.equals(sortedS1)) {
                return true;
            }
            right++;
        }
        return false;
    }
}