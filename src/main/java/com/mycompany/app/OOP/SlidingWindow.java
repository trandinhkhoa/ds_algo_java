package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class SlidingWindow {
    // https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
    public int maxProfit2(int[] prices) {
        int left = 0;
        int right = 0;
        int maxProfit = 0;
        while (right < prices.length) {
            int profit = prices[right] - prices[left];
            // if there is a loss, it means on that day the price is lower than the current "left"
            // which means, any future profits would be even bigger if we buy on that day instead of the current left
            // so we move left = right where day X is found
            if (profit < 0) {
                left = right;
            }
            maxProfit = profit > maxProfit ? profit : maxProfit;
            right = right + 1;
        }
        //whenever there is a price lower than "left", we always move "left" to this position,
        //therefore when right hit prices.length, "left" is guaranteed to be the smallest elem. no point continuing further
        return maxProfit;
    }

    // https://leetcode.com/problems/longest-substring-without-repeating-characters/description/
    public int lengthOfLongestSubstring2(String s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        Map<Character, Integer> seen = new HashMap<>();
        while (right < s.length()) {
            // System.out.println("---------");
            // System.out.println("seen = " + seen);
            // System.out.println("left = " + left);
            // System.out.println("right = " + right);
            if (!seen.containsKey(s.charAt(right))) {
                seen.put(s.charAt(right), right);
                maxLength = (right - left + 1) > maxLength ? right - left + 1 : maxLength;
            } else {
                int lastSeenIndex = seen.get(s.charAt(right));
                List<Map.Entry<Character, Integer>> entriesCopy = new ArrayList<>(seen.entrySet());
                for (Map.Entry<Character, Integer> entry : entriesCopy) {
                    if (entry.getValue() < lastSeenIndex) {
                        seen.remove(entry.getKey());
                    }
                }
                for (Map.Entry<Character, Integer> entry : entriesCopy) {
                    if (entry.getValue() < lastSeenIndex) {
                        seen.remove(entry.getKey());
                    }
                }
                left = lastSeenIndex + 1;
                seen.put(s.charAt(right), right);
                // System.out.println("repeat. move left = " + left);
            }
            right = right + 1;
        }
        return maxLength;
    }

    public int lengthOfLongestSubstring3(String s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        Map<Character, Integer> seen = new HashMap<>();
        while (right < s.length()) {
            if (!seen.containsKey(s.charAt(right)) || seen.get(s.charAt(right)) < left) {
                seen.put(s.charAt(right), right);
                maxLength = (right - left + 1) > maxLength ? right - left + 1 : maxLength;
            } else {
                int lastSeenIndex = seen.get(s.charAt(right));
                left = lastSeenIndex + 1;
                seen.put(s.charAt(right), right);
            }
            right = right + 1;
        }
        return maxLength;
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
    public int characterReplacement2(String s, int k) {
        int left = 0;
        int right = 0;
        Map<Character, Integer> frequencyTable = new HashMap<>();
        int highestFreq = 0;
        int maxLength = 0;
        while (right < s.length()) {
            int freq = frequencyTable.getOrDefault(s.charAt(right), 0) + 1;
            frequencyTable.put(s.charAt(right), freq);
            highestFreq = freq > highestFreq ? freq : highestFreq;
            int length = right - left + 1;
            // condition to shrink the window
            while (length - highestFreq > k) {
                frequencyTable.put(s.charAt(left), frequencyTable.get(s.charAt(left)) - 1);
                Iterator<Map.Entry<Character, Integer>> iterator = frequencyTable.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<Character, Integer> pair = iterator.next();
                    highestFreq = pair.getValue() > highestFreq ? pair.getValue() : highestFreq;
                }
                left = left + 1;
                length = right - left + 1;
            }
            maxLength = length > maxLength ? length : maxLength;
            // expand the window
            right = right + 1;
        }
        return maxLength;
    }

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
    Map<Character, Integer> getFreqTable(String s) {
        Map<Character, Integer> charFreqMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            charFreqMap.put(s.charAt(i), charFreqMap.getOrDefault(s.charAt(i), 0) + 1);
        }
        return charFreqMap;
    }

    boolean isSameMap(Map<Character, Integer> charFreqMap1, Map<Character, Integer> charFreqMap2) {
        if (charFreqMap1.size() != charFreqMap2.size()) {
            return false;
        }
        Iterator<Map.Entry<Character, Integer>> iter = charFreqMap1.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry<Character, Integer> pair = iter.next();
            if (!charFreqMap2.containsKey(pair.getKey())
                    || !(charFreqMap2.get(pair.getKey()).equals(pair.getValue()))) {
                return false;
            }
        }
        return true;
    }

    public boolean checkInclusion2(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        Map<Character, Integer> charFreqMap1 = getFreqTable(s1);
        int i = 0;
        Map<Character, Integer> charFreqMap2 = getFreqTable(s2.substring(i, i + s1.length()));
        if (isSameMap(charFreqMap1, charFreqMap2)) {
            return true;
        }
        charFreqMap2.put(s2.charAt(i), charFreqMap2.get(s2.charAt(i)) - 1);
        if (charFreqMap2.get(s2.charAt(i)) == 0) {
            charFreqMap2.remove(s2.charAt(i));
        }
        for (i = 1; i < s2.length() - s1.length() + 1; i++) {
            charFreqMap2.put(s2.charAt(i + s1.length() - 1),
                    charFreqMap2.getOrDefault(s2.charAt(i + s1.length() - 1), 0) + 1);
            if (isSameMap(charFreqMap1, charFreqMap2)) {
                return true;
            }
            charFreqMap2.put(s2.charAt(i), charFreqMap2.get(s2.charAt(i)) - 1);
            if (charFreqMap2.get(s2.charAt(i)) == 0) {
                charFreqMap2.remove(s2.charAt(i));
            }
        }
        return false;
    }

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