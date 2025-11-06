package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Map.Entry;

public class ArrayAndHashing {
    public boolean containsDuplicate(int[] nums) {
        // have a set
        Set<Integer> set = new HashSet<>();
        // iterate
        for (int num : nums) {
            // if not in set, put in
            if (set.contains(num)) {
                return true;
            } else {
                set.add(num);
            }
            // else return True
        }
        // return False
        return false;
    }

    void isAnagramHelper(Map<Character,Integer> freqTable) {
        for (Map.Entry<Character, Integer> pair : freqTable.entrySet()) {
            System.out.println(pair.getKey() + ":" + pair.getValue());
        }
    }
// https://leetcode.com/problems/valid-anagram/description/
    public boolean isAnagram(String s, String t) {
        // freq table of S
        Map<Character, Integer> freqTabS = new HashMap<>();
        for (int index = 0; index < s.length(); index++) {
            freqTabS.put(s.charAt(index), freqTabS.getOrDefault(s.charAt(index), 0) + 1);
        }

        // freq table of T
        Map<Character, Integer> freqTabT = new HashMap<>();
        for (int index = 0; index < t.length(); index++) {
            freqTabT.put(t.charAt(index), freqTabT.getOrDefault(t.charAt(index), 0) + 1);
        }

        // if freqTabS.size() != freqTabT.size() return false
        // this eliminate the possibility of everything in s belong to t but some of char in T is not in S
        if (freqTabS.size() != freqTabT.size()) {
            return false;
        }

        // System.out.println("Freq Table S");
        // isAnagramHelper(freqTabS);
        // System.out.println("Freq Table T");
        // isAnagramHelper(freqTabT);

        // Integer test1 = 2000;
        // Integer test2 = 2000;
        // boolean result1 = test1.equals(test2); //true
        // boolean result2 = test1 == test2; //false but true if -128 < test1,test2 < 127
        // In Java, when the value of an Integer is between -128 and 127 (inclusive), the Integer object is cached by the JVM. This means that multiple Integer objects with the same value will actually refer to the same object in memory.

        // iterate through freqTabS
        for (Map.Entry<Character, Integer> pairS : freqTabS.entrySet()) {
            // if not in freqTabT return false
            if ((!freqTabT.containsKey(pairS.getKey())) || !freqTabT.get(pairS.getKey()).equals(pairS.getValue())) {
                return false;
            }
        }

        return true;
    }

    public boolean isAnagramImproved(String s, String t) {
        if (s.length() !=  t.length()) {
            return false;
        }
        Map<Character, Integer> freqTabS = new HashMap<>();
        for (int index = 0; index < s.length(); index++ ) {
            freqTabS.put(s.charAt(index), freqTabS.getOrDefault(s.charAt(index), 0) + 1);
        }

        for (int index = 0; index < t.length(); index++) {
            if (!freqTabS.containsKey(t.charAt(index))) {
                return false;
            }
            freqTabS.put(t.charAt(index), freqTabS.get(t.charAt(index)) - 1);
            if (freqTabS.get(t.charAt(index)) < 0) {
                return  false;
            }
        }
        // at this point it is guarantee that s.length = t.length
        // therefore if freqTabS have char that are not in t or if freqTabS have char that are in t but with frequence more than in t,  there will be char in t that are not in s and will be detected
        return true;
    }

    // https://leetcode.com/problems/two-sum/
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seenValueToIndex = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            if (!seenValueToIndex.containsKey(target - nums[index])) {
                seenValueToIndex.put(nums[index], index);
            }
            else {
                return new int[]{index, seenValueToIndex.get(target - nums[index])};
            }
        }
        return null;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> stringToAnagramGroup = new HashMap<String, List<String>>();
        for (String str : strs) {
            char[] charArrayOfStr = str.toCharArray();
            Arrays.sort(charArrayOfStr);
            String sortedString = new String(charArrayOfStr);
            if (stringToAnagramGroup.containsKey(sortedString)) {
                stringToAnagramGroup.get(sortedString).add(str);
            } else {
                List<String> anagramGroup = new ArrayList<>();
                anagramGroup.add(str);
                stringToAnagramGroup.put(sortedString,anagramGroup);
            }
        }
        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : stringToAnagramGroup.entrySet()) {
            List<String> anagramGroup = new ArrayList<>();
            for (String str : entry.getValue()) {
                anagramGroup.add(str);
            }
            result.add(anagramGroup);
        }
        return result;
    }


    public int[] topKFrequent(int[] nums, int k) {
        // create the freq table
        Map<Integer, Integer> freqTable = new HashMap<>();
        for (int num : nums) {
            freqTable.put(num, freqTable.getOrDefault(num, 0) + 1);
        }

        // create the Heap/Priority Queue
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((e1,e2) -> e1.getValue() - e2.getValue());
        for (Map.Entry<Integer, Integer> entry : freqTable.entrySet()) {
            pq.add(entry);
        }

        // take out the K top element
        int[] result = new int[k];
        int index = 0;
        while (index < k) {
            result[index] = pq.poll().getKey();
            index = index + 1;
        }
        return result;
    }


    // encode decode string
    // https://neetcode.io/problems/string-encode-and-decode?list=neetcode150
    public String encode(List<String> strs) {
        if (strs.size() == 0) {
            return null;
        }
        String encodedString = new String();

        for (int i = 0; i < strs.size(); i++) {
            encodedString = encodedString + strs.get(i).length() + "_" + strs.get(i);
        }
        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        if (str == null) {
            return result;
        }
        int index = 0;
        while (index < str.length()) {
            String wordLengthStr = new String();
            while (str.charAt(index) !=  '_') {
                wordLengthStr = wordLengthStr + str.charAt(index);
                index = index + 1;
            }
            int wordLength = Integer.parseInt(wordLengthStr);
            index = index + 1;
            String word = new String();
            int currentWordEnd = index + wordLength;
            for (; index < currentWordEnd; index++) {
                word = word + str.charAt(index);
            }
            result.add(word);
        }
        return result;
    }

    // product of array except self
    // https://leetcode.com/problems/product-of-array-except-self/
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int beforeProduct = 1;
        for (int index = 0; index < nums.length; index++) {
            result[index] = beforeProduct;
            beforeProduct = beforeProduct * nums[index];
        }
        int afterProduct = 1;
        for (int index = nums.length - 1; index > -1; index--) {
            result[index] = result[index] * afterProduct;
            afterProduct = afterProduct * nums[index];
        }
        return result;
    }

    // valid sudoku
    // https://leetcode.com/problems/valid-sudoku/
    public boolean isValidSudoku(char[][] board) {
        Set<Character> validChars = new HashSet<>(Arrays.asList('1','2','3','4','5','6','7','8','9','0'));
        for (int i = 0; i < board.length; i++){
            Set<Character> seenChars = new HashSet<>();
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != '.') {
                    if (!validChars.contains(board[i][j]) || seenChars.contains(board[i][j])) {
                        return false;
                    }
                    seenChars.add(board[i][j]);
                }
            }
        }
        for (int j = 0; j < board[0].length; j++){
            Set<Character> seenChars = new HashSet<>();
            for (int i = 0; i < board.length; i++) {
                if (board[i][j] != '.') {
                    if (!validChars.contains(board[i][j]) || seenChars.contains(board[i][j])) {
                        return false;
                    }
                    seenChars.add(board[i][j]);
                }
            }
        }
        // move by block of 3x3
        for (int i = 0; i < board.length; i = i + 3){
            for (int j = 0; j < board[0].length; j = j + 3) {
                // check inside the 3x3 block
                Set<Character> seenChars = new HashSet<>();
                for (int ii = i; ii < i + 3; ii++) {
                    for (int jj = j; jj < j + 3; jj++) {
                        if (board[ii][jj] != '.') {
                            if (!validChars.contains(board[ii][jj]) || seenChars.contains(board[ii][jj])) {
                                return false;
                            }
                        }
                        seenChars.add(board[ii][jj]);
                    }
                }
            }
        }
        return true;
    }

    // https://leetcode.com/problems/longest-consecutive-sequence/description/
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        Set<Integer> numsSet = new HashSet<>();
        for (int num : nums) {
            numsSet.add(num);
        }
        for (int num : numsSet) {
            // ignore if not start of seq
            if (numsSet.contains(num - 1)) {
                continue;
            }
            int currentLength = 0;
            int next = num;
            while (numsSet.contains(next)) {
                currentLength++;
                next++;
            }
            longest = (currentLength > longest) ? currentLength : longest;
        }
        return longest;
    }

}
