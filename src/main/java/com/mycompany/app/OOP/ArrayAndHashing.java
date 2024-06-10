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

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();
        int index = 0;
        for (int num : nums) {
            if (valueToIndex.containsKey(target - num)) {
                return new int[]{valueToIndex.get(target - num), index};
            } else {
                valueToIndex.put(num, index);
            }
            index++;
        }
        return null;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> dictionary = new HashMap<>();
        // iterate strs
        for (String str : strs) {
            // for each str, sort its char
            char[] sortedStrArr = str.toCharArray();
            Arrays.sort(sortedStrArr);
            String sortedStr = new String(sortedStrArr);
            // check if the sorted str is in the hashmap
            if (dictionary.containsKey(sortedStr)) {
                // if yes, add it to the existing entry
                dictionary.get(sortedStr).add(str);
            } else {
                // else, create new entry
                List<String> newGroupValues = new ArrayList<>();
                newGroupValues.add(str);
                dictionary.put(sortedStr, newGroupValues);
            }
        }

        List<List<String>> result = new ArrayList<>();


        for (Map.Entry<String, List<String>> entry : dictionary.entrySet()) {
            List<String> newGroupValues = new ArrayList<>();
            for (String str : entry.getValue()) {
                newGroupValues.add(str);
            }
            result.add(newGroupValues);
        }
        return result;
    }


    public int[] topKFrequent(int[] nums, int k) {
        // create freqTable
        Map<Integer, Integer> freqTable = new HashMap<>();
        for (int num : nums) {
            freqTable.put(num, freqTable.getOrDefault(num, 0) + 1);
        }

        // put freq inside a priority queue
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());
        for (Entry entry : freqTable.entrySet()) {
            pq.add(entry);
        }

        // take out k top element of freqTable
        int[] result = new int[k];
        for (int index = 0; index < k; index++) {
            result[index] = pq.poll().getKey();
        }
        return result;
    }
}
