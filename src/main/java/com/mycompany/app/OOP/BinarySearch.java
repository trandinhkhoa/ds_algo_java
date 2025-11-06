package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BinarySearch {
    // https://leetcode.com/problems/binary-search/
    public int search2(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            // round down
            int middle = (int)((left + right)/2);
            if (nums[middle] == target) {
                return middle;
            } else if (nums[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return - 1;
    }
    public int search(int[] nums, int target) {
        int begin = 0;
        int end = nums.length - 1;

        while (end > begin) {
            // round down, so that when there are 2 numbers, middle will be the left one
            int middle = Math.floorDiv((begin + end), 2);
            if (target < nums[middle]) {
                // when there are 2 numbers left, middle is already the left one, so end = middle instead of middle -1
                // -> begin, end will converge and not out of bound
                end = middle;
            } else if (target > nums[middle]) {
                begin = middle+1;
            } else {
                return middle;
            }
        }

        // because of the way we moved middle, begin == end
        if (nums[begin] == target) {
            return begin;
        }
        return -1;
    }

    public int searchMatrixHelper(int[] nums, int target) {
        int begin = 0;
        int end = nums.length - 1;

        while (end > begin) {
            // round up, so that when there are 2 numbers, middle will be the right one
            int middle = Math.ceilDiv((begin + end), 2);
            if (target < nums[middle]) {
                end = middle-1;
            } else if (target > nums[middle]) {
                // when there are 2 numbers left, middle is already the right one, so begin = middle instead of middle + 1
                // -> begin, end will converge and not out of bound
                begin = middle;
            } else {
                return middle;
            }
        }

        // because of the way we moved middle, begin == end
        // because middle will be the right one, and begin==end converge there, the returned index is the largest one that is equal or smaller than the target (left side of the target)
        return begin;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int[] firstCol = new int[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            firstCol[i] = matrix[i][0];
        }

        // binary search on the 1st column
        int foundRow = searchMatrixHelper(firstCol, target);

        if (firstCol[foundRow] == target) {
            return true;
        }

        // binary search on the row whose [0] is the largest value that is smaller than target
        int foundCol = searchMatrixHelper(matrix[foundRow], target);

        return matrix[foundRow][foundCol] == target;
    }

    public boolean searchMatrixImproved(int[][] matrix, int target) {
        int height = matrix.length;
        int width = matrix[0].length;
        int left = 0;
        int right = height * width - 1;

        while (left <= right) {
            int middle = (int)((left + right) / 2);

            // convert middle to corresponding [row][col] in the matrix
            int row = (int)(middle / width);
            int col = middle % width;
            if (target < matrix[row][col]) {
                right = middle - 1;
            } else if (target > matrix[row][col]) {
                left = middle + 1;
            } else {
                // stop condition
                return true;
            }
        }

        return false;
    }
    // https://leetcode.com/problems/search-a-2d-matrix/
    public boolean searchMatrixImproved2(int[][] matrix, int target) {
        int height = matrix.length, width = matrix[0].length;
        int top = 0;
        int bottom = height - 1;
        int row = 0;
        while (top <= bottom) {
            int middle = (int)((top + bottom) / 2);
            // stop condition
            if (matrix[middle][0] <= target && target <= matrix[middle][width - 1]) {
                row = middle;
                break;
            } else if (target < matrix[middle][0]) {
                bottom = middle - 1;
            } else {
                top = middle + 1;
            }
        }

        int left = 0;
        int right = width - 1;
        while (left <= right) {
            int middle = (int)((left + right) / 2);
            if (matrix[row][middle] == target) {
                return true;
            } else if (matrix[row][middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return false;
    }

    // https://leetcode.com/problems/koko-eating-bananas/
    public int minEatingSpeed2(int[] piles, int h) {
        int minPossible = 1;
        int maxPossible = 1;
        for (int pile : piles) {
            maxPossible = (pile > maxPossible) ? pile : maxPossible;
        }

        while (minPossible < maxPossible) {
            int middle = (int)((minPossible + maxPossible) / 2);
            int timeToFinish = 0;
            for (int pile : piles) {
                // float has lower precision than double
                timeToFinish = timeToFinish + (int)Math.ceil((double)pile / (double)middle);
            }
            if (timeToFinish <= h) {
                maxPossible = middle;
            } else {
                minPossible = middle + 1;
            }
        }
        return minPossible;
    }

    int minEatingSpeedHelper(int[] piles, int speed) {
        int timeTaken = 0;
        for (int height : piles) {
            timeTaken +=  Math.ceilDiv(height, speed);
        }
        return timeTaken;
    }

    public int minEatingSpeed(int[] piles, int h) {
        // max speed is max(piles[])
        // min speed is 1
        // need to find min speed that can eat everything within h hours
        int min = 1;
        int max = piles[0];
        for (int num : piles) {
            if (num > max) {
                max = num;
            }
        }

        int left = min;
        int right = max;
        while (left < right) {
            // shift middle to the left (smaller) because we are finding min speed
            int middle = Math.floorDiv(left + right, 2);
            int timeTaken = minEatingSpeedHelper(piles, middle);
            // if with speed=middle, it takes more time than h, increase speed
            if (timeTaken > h) {
                left = middle + 1;
            // if with speed=middle, it takes less time than h, decrease speed, maybe we can go slower
            } else if (timeTaken < h) {
                right = middle;
            // if with speed=middle, it takes exactly h, stop, going slower will just exceed h
            // -> not really, the time is round up, so maybe going lower can still produce same div,resulting in that same time
            // -> decrease
            } else if (timeTaken == h) {
                right = middle;
            }
        }

        return left;
    }

    // https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int middle = (left + right) / 2;
            if (nums[middle] <= nums[right] && ((middle == 0) || (nums[middle - 1] > nums[middle]))) {
                return nums[middle];
            } else if (nums[middle] > nums[right]) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return nums[left];
    }

    // https://leetcode.com/problems/search-in-rotated-sorted-array/
    public int searchRotatedSortedArray(int[] nums, int target) {
        // look for pivot
        int pivotIndex = -1;
        int left = 0;
        int right = nums.length -1;
        while (left <= right) {
            int middle = (left + right)/2;
            if (nums[middle] <= nums[right] && ((middle == 0) || (nums[middle-1] > nums[middle]))) {
                pivotIndex = middle;
                break;
            } else if (nums[middle] < nums[right]) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        // binary search on the left of pivot
        left = 0;
        right = pivotIndex;
        while (left <= right) {
            int middle = (left + right)/2;
            if (target == nums[middle]) {
                return middle;
            } else if (nums[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        // binary search on the left of pivot
        left = pivotIndex;
        right = nums.length-1;
        while (left <= right) {
            int middle = (left + right)/2;
            if (target == nums[middle]) {
                return middle;
            } else if (nums[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;

    }

    // https://leetcode.com/problems/time-based-key-value-store/
    class TimeMap {
        class Tuple {
            String value;
            int timestamp;
            Tuple(String value, int timestamp) {
                this.value = value;
                this.timestamp = timestamp;
            }
        }

        Map<String, List<Tuple>> keyToTuplesMap;

        public TimeMap() {
            keyToTuplesMap = new HashMap<>();
        }

        public void set(String key, String value, int timestamp) {
            if (!keyToTuplesMap.containsKey(key)) {
                List<Tuple> tuplesList = new ArrayList<>();
                tuplesList.add(new Tuple(value, timestamp));
                keyToTuplesMap.put(key, tuplesList);
            } else {
                keyToTuplesMap.get(key).add(new Tuple(value, timestamp));
            }
        }

        public String get(String key, int timestamp) {
            List<Tuple> tuplesList = keyToTuplesMap.get(key);
            int left = 0;
            int right = tuplesList.size() - 1;
            while (left <= right) {
                int middle = (left + right) / 2;
                if ((middle == 0 || tuplesList.get(middle-1).timestamp <= timestamp) && (middle == tuplesList.size() - 1 ||  tuplesList.get(middle+1).timestamp > timestamp)) {
                    return tuplesList.get(middle).value;
                } else if (tuplesList.get(middle).timestamp < timestamp) {
                    left = middle + 1;
                } else {
                    right = middle - 1;
                }
            }
            return tuplesList.get(left).value;
        }
    }
}
