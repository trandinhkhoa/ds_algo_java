package com.mycompany.app.OOP;

public class BinarySearch {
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
        // just binary search
        int left = 0;
        int right = height * width - 1;

        while (left < right) {
            int middle = Math.ceilDiv(left + right, 2);

            // convert middle to corresponding [row][col] in the matrix
            int row = Math.floorDiv(middle, width);
            int col = middle % width;
            if (target < matrix[row][col]) {
                right = middle - 1;
            } else if (target > matrix[row][col]) {
                left = middle;
            } else {
                return true;
            }
        }

        int row = Math.floorDiv(left, width);
        int col = left % width;
        if (matrix[row][col] == target) {
            return true;
        }
        return false;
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

}
