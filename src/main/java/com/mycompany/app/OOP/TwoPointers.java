package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TwoPointers {
    // https://leetcode.com/problems/valid-palindrome/
    public boolean isPalindrome(String s) {
        String cleanStr = s.replaceAll("[^0-9A-Za-z]", "");
        cleanStr = cleanStr.toLowerCase();
        int leftPointer = 0;
        int rightPointer = cleanStr.length()-1;
        while (leftPointer < rightPointer) {
            if (cleanStr.charAt(leftPointer) != cleanStr.charAt(rightPointer)) {
                return false;
            }
            leftPointer++;
            rightPointer--;
        }
        return true;
    }
    // https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                return new int[]{left, right};
            }
        }
        return null;
    }

    // https://leetcode.com/problems/3sum/
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> tripletsList = new ArrayList<>();

        for (int i = 0; i < nums.length-2; i++) {
            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int left = i+1;
            int right = nums.length - 1;
            int target = 0 - nums[i];

            List<Integer> triplet = new ArrayList<>();
            while (left < right) {
                if (nums[left] + nums[right] < target) {
                    left++;
                } else if (nums[left] + nums[right] > target) {
                    right--;
                } else {
                    triplet.add(nums[i]);
                    triplet.add(nums[left]);
                    triplet.add(nums[right]);
                    tripletsList.add(triplet);
                    triplet = new ArrayList<>();
                    left++;
                    while (left < nums.length && nums[left] == nums[left-1]) {
                        left++;
                    }
                    right--;
                    while (right > -1 && nums[right] == nums[right+1]) {
                        right--;
                    }
                }
            }
        }
        return tripletsList;
    }

    // https://leetcode.com/problems/container-with-most-water/
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;
        while (left < right) {
            int shorterEdge = (height[left] < height[right]) ? height[left] : height[right];
            int area = shorterEdge * (right - left);
            max = (area > max) ? area : max;
            if (height[left] > height[right]) {
                right--;
            } else {
                left++;
            }
        }
        return max;
    }
}
