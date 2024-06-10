package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TwoPointers {
    public boolean isPalindrome(String s) {
        String lowercaseS = s.toLowerCase();
        String cleanS = lowercaseS.replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = cleanS.length() - 1;
        while (left < right) {
            if (cleanS.charAt(left) != cleanS.charAt(right)) {
                return false;
            } else {
               left++;
               right--;
            }
        }
        return true;
    }

    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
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

    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> listOfResults = new ArrayList<>();
        // iterate through nums, with each elem being a target for 2sum
        for (int indexTarget = 0; indexTarget < nums.length - 2; indexTarget++) {
            // make sure to not process 2 targets with the same values
            if (indexTarget > 0 && nums[indexTarget] == nums[indexTarget -1]) {
                continue;
            }
            // 2sum for the right side of the target
            int target = - nums[indexTarget];
            int left = indexTarget + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    listOfResults.add(List.of(-target, nums[left], nums[right]));
                    left++;
                    // for the same target, make sure to not process twice the same value for left
                    while (left < nums.length && nums[left] == nums[left-1]) {
                        left++;
                    }
                    right--;
                    // for the same target, make sure to not process twice the same value for right
                    while (right > left && nums[right] == nums[right+1]) {
                        right--;
                    }
                }
            }

        }
        return listOfResults;
    }
}
