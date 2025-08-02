package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

public class Backtracking {
    // https://leetcode.com/problems/subsets/
    void subsetsHelper(Stack<Integer> curSet, List<Integer> availElems, List<List<Integer>> subsetsList) {
        subsetsList.add(new ArrayList<>(curSet));

        if (availElems.isEmpty()) {
            return;
        }

        for (int index = 0; index < availElems.size(); index++) {
            int num = availElems.get(index);
            curSet.add(num);
            subsetsHelper(curSet, availElems.subList(index+1, availElems.size()), subsetsList);
            curSet.pop();
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> subsetsList = new ArrayList<>();
        // does not work because nums is int[] instead of Integer[]
        // List<Integer> availElems = Arrays.asList(nums);
        List<Integer> availElems = new ArrayList<>();
        for (int num : nums) {
            availElems.add(num);
        }

        Stack<Integer> curSet = new Stack<>();
        subsetsHelper(curSet, availElems, subsetsList);
        return subsetsList;
    }

    // https://leetcode.com/problems/combination-sum/
    void combinationSumHelper(int remain, Stack<Integer> curSet, List<Integer> availElems, List<List<Integer>> subsetsLists) {
        for (int index = 0; index < availElems.size(); index++) {
            int num = availElems.get(index);
            if (remain - num > 0) {
                curSet.add(num);
                combinationSumHelper(remain - num, curSet, availElems.subList(index, availElems.size()), subsetsLists);
                curSet.pop();
            } else if (remain - num == 0) {
                curSet.add(num);
                subsetsLists.add(new ArrayList<>(curSet));
                curSet.pop();
            }
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> subsetsList = new ArrayList<>();
        Stack<Integer> curSet = new Stack<>();
        List<Integer> availElems = new ArrayList<>();
        for (int candidate : candidates) {
            availElems.add(candidate);
        }

        combinationSumHelper(target, curSet, availElems, subsetsList);
        return subsetsList;
    }

    // https://leetcode.com/problems/permutations/
    void permuteHelper(List<Integer> availElems, Stack<Integer> curPermutation, Set<Integer> curSet, List<List<Integer>> permutationsList) {
        if (curSet.size() == availElems.size()) {
            permutationsList.add(new ArrayList<>(curPermutation));
            return;
        }

        for (int num : availElems) {
            if (!curSet.contains(num)) {
                curSet.add(num);
                curPermutation.add(num);
                permuteHelper(availElems, curPermutation, curSet, permutationsList);
                curSet.remove(num);
                curPermutation.pop();
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> permutationsList = new ArrayList<>();
        Set<Integer> curSet = new HashSet<>();
        Stack<Integer> curPermutation = new Stack<>();

        List<Integer> availElems = new ArrayList<>();
        for (int num : nums) {
            availElems.add(num);
        }

        permuteHelper(availElems, curPermutation, curSet, permutationsList);
        return permutationsList;
    }

    // https://leetcode.com/problems/subsets-ii/
    void subsetWithDupsHelper(List<Integer> availElems, Stack<Integer> curSet, List<List<Integer>> subsetsList) {
        subsetsList.add(new ArrayList<>(curSet));

        if (availElems.isEmpty()) {
            return;
        }

        for (int index = 0; index < availElems.size(); index++) {
            if ((index == 0) || (index > 0 && availElems.get(index) != availElems.get(index-1))) {
                curSet.add(availElems.get(index));
                subsetWithDupsHelper(availElems.subList(index+1, availElems.size()), curSet, subsetsList);
                curSet.pop();
            }
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> subsetsList = new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> availElems = new ArrayList<>();
        for (int num : nums) {
            availElems.add(num);
        }

        Stack<Integer> curSet = new Stack<>();
        subsetWithDupsHelper(availElems, curSet, subsetsList);
        return subsetsList;
    }

    // https://leetcode.com/problems/combination-sum-ii/
    void combinationSum2Helper(List<Integer> availElems, Stack<Integer> curSet, int remain, List<List<Integer>> subsetsList) {
        if (remain < 0) {
            return;
        } else if (remain == 0) {
            subsetsList.add(new ArrayList<>(curSet));
            return;
        }

        for (int index = 0; index < availElems.size(); index++) {
            if (index > 0 && availElems.get(index) == availElems.get(index-1)) {
                continue;
            }
            int num = availElems.get(index);
            curSet.add(num);
            combinationSum2Helper(availElems.subList(index+1, availElems.size()), curSet, remain - num, subsetsList);
            curSet.pop();
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> subsetsList = new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> availElems = new ArrayList<>();
        for (int num : candidates) {
            availElems.add(num);
        }
        Stack<Integer> curSet = new Stack<>();
        combinationSum2Helper(availElems, curSet, target, subsetsList);
        return subsetsList;
    }

    // https://leetcode.com/problems/word-search/description/
    class Coordinate {
        int row;
        int col;
        Coordinate(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    boolean existHelper(char[][] board, boolean[][] visited, Coordinate cell, String searchWord, int nextChar) {
        // iterate through this list
        // check not out of bound && not returning to prevCell before moving to next cell
        if (nextChar >= searchWord.length()) {
            return true;
        }
        // up
        if ((cell.row - 1 > -1)
            && (board[cell.row - 1][cell.col] == searchWord.charAt(nextChar))
            && visited[cell.row -1][cell.col] == false) {
            visited[cell.row -1][cell.col] = true;
            if (existHelper(board, visited, new Coordinate(cell.row - 1, cell.col), searchWord, nextChar+1)) {
                return true;
            }
            visited[cell.row -1][cell.col] = false;
        }
        // right
        if ((cell.col + 1 < board[0].length)
            && (board[cell.row][cell.col + 1] == searchWord.charAt(nextChar))
            && visited[cell.row][cell.col + 1] == false) {
            visited[cell.row][cell.col + 1] = true;
            if (existHelper(board, visited, new Coordinate(cell.row, cell.col + 1), searchWord, nextChar + 1)) {
                return true;
            }
            visited[cell.row][cell.col + 1] = false;
        }
        // down
        if ((cell.row + 1 < board.length)
            && (board[cell.row + 1][cell.col] == searchWord.charAt(nextChar))
            && visited[cell.row + 1][cell.col] == false) {
            visited[cell.row + 1][cell.col] = true;
            if (existHelper(board, visited, new Coordinate(cell.row + 1, cell.col), searchWord, nextChar + 1)) {
                return true;
            }
            visited[cell.row + 1][cell.col] = false;
        }
        // left
        if ((cell.col - 1 > -1)
            && (board[cell.row][cell.col - 1] == searchWord.charAt(nextChar))
            && visited[cell.row][cell.col - 1] == false) {
            visited[cell.row][cell.col - 1] = true;
            if (existHelper(board, visited, new Coordinate(cell.row, cell.col - 1), searchWord, nextChar + 1)) {
                return true;
            }
            visited[cell.row][cell.col - 1] = false;
        }
        return false;
    }
    public boolean exist(char[][] board, String word) {
        //find list of candidate cell
        List<Coordinate> candidatesList = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    candidatesList.add(new Coordinate(i, j));
                }
            }
        }

        boolean[][] visited = new boolean[board.length][board[0].length];
        int nextChar = 1;
        for (Coordinate start : candidatesList) {
            for (int i = 0; i < visited.length; i++ ) {
                for (int j = 0; j < visited[0].length; j++) {
                    visited[i][j] = false;
                }
            }
            visited[start.row][start.col] = true;
            if (existHelper(board, visited, start, word, nextChar)) {
                return true;
            }
        }
        return false;
    }

}
