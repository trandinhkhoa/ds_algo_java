package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class Backtracking2 {
  class Solution {
    List<List<Integer>> listOfSubsets = new ArrayList<>();
    Set<Integer> currentSet = new HashSet<>();

    void helper(int begin, int[] nums) {
      listOfSubsets.add(new ArrayList<>(currentSet));
      for (int i = begin; i < nums.length; i++) {
        currentSet.add(nums[i]);
        helper(i + 1, nums);
        currentSet.remove(nums[i]);
      }
    }

    public List<List<Integer>> subsets(int[] nums) {
      helper(0, nums);
      return listOfSubsets;
    }
  }

  class Solution_combinationSum {
    List<List<Integer>> listOfCombinations = new ArrayList<>();
    List<Integer> currentCombination = new ArrayList<>();
    int currentSum = 0;

    void helper(int[] candidates, int target, int begin) {
      for (int i = begin; i < candidates.length; i++) {
        if (currentSum + candidates[i] > target ) {
          break;
        } else if (currentSum + candidates[i] == target) {
          currentCombination.add(candidates[i]);
          break;
        } else {
          currentSum += candidates[i];
          currentCombination.add(candidates[i]);
          helper(candidates, target, i);
        }
        currentCombination.remove(currentCombination.size() - 1);
      }

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
      helper(candidates, target, 0);
      return listOfCombinations;
    }
  }

  class Solution_permute {
    List<List<Integer>> listOfPermutations = new ArrayList<>();
    Set<Integer> visited = new HashSet<>();
    Set<Integer> permutation = new HashSet<>();

    void helper(int[] nums) {
        for (int num : nums) {
            if (!visited.contains(num)) {
              visited.add(num);
              permutation.add(num);
              helper(nums);
              visited.remove(num);
              permutation.remove(num);
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        helper(nums);
        return listOfPermutations;
    }
}

  class Solution_exist {
    boolean[][] visited;
    String searchWord;
    StringBuilder curWord;
    char[][] board;

    boolean helper(int nxtIndex, int i, int j) {
      if (nxtIndex == searchWord.length()) {
        return true;
      }
      if (i < 0 || j < 0 || i > board.length || j > board[0].length) {
        return false;
      }
      if (board[i][j] != searchWord.charAt(nxtIndex)) {
        return false;
      }
      if (helper(nxtIndex + 1, i - 1, j)) {
        return true;
      }
      if (helper(nxtIndex + 1, i + 1, j)) {
        return true;
      }
      if (helper(nxtIndex + 1, i, j - 1)) {
        return true;
      }
      if (helper(nxtIndex + 1, i, j + 1)) {
        return true;
      }
      return false;
    }

    public boolean exist(char[][] board, String word) {
      this.board = board;
      searchWord = word;
      visited = new boolean[board.length][board[0].length];
      curWord = new StringBuilder();

      for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board.length; j++) {
          if (helper(0, i, j)) {
            return true;
          }
        }
      }
      return false;
    }
}
class Solution_letterCombinations {
  List<String> listOfCombinations = new ArrayList<>();
  Map<Character, List<Character>> digitToLetter;
  StringBuilder currentString = new StringBuilder();

  void helper(String digits) {
    List<Character> possibleLetters = digitToLetter.get(digits.charAt(0));
    if (digits.length() == 0) {
       listOfCombinations.add(currentString.toString());
       return;
    }
    for (Character c : possibleLetters) {
      currentString.append(c);
      helper(digits.substring(1, digits.length() - 1));
      currentString.setLength(digits.length() - 1);
    }
  }

  public List<String> letterCombinations(String digits) {
    digitToLetter = new HashMap<>();
    digitToLetter.put('2', new ArrayList<>(Arrays.asList('a','b','c')));
    digitToLetter.put('3', new ArrayList<>(Arrays.asList('d','e','f')));
    digitToLetter.put('4', new ArrayList<>(Arrays.asList('g','h','i')));
    digitToLetter.put('5', new ArrayList<>(Arrays.asList('j','k','l')));
    digitToLetter.put('6', new ArrayList<>(Arrays.asList('m','n','o')));
    digitToLetter.put('7', new ArrayList<>(Arrays.asList('p','q','r', 's')));
    digitToLetter.put('8', new ArrayList<>(Arrays.asList('t','u','v')));
    digitToLetter.put('9', new ArrayList<>(Arrays.asList('w','x','y', 'z')));

    helper(digits);
    return listOfCombinations;
  }

  public int[] findRedundantConnection(int[][] edges) {
    // redundant edge is the one that connect 2 vertices that is already connected. Connected = in the same set/union.

    // at first, each vertice is its own "union", is its own representative
    Map<Integer, Integer> verticesToUnionRepresentative = new HashMap<>();
    for (int[] edge : edges) {
      if (!verticesToUnionRepresentative.containsKey(edge[0])) {
        verticesToUnionRepresentative.put(edge[0], edge[0]);
      }
      if (!verticesToUnionRepresentative.containsKey(edge[1])) {
        verticesToUnionRepresentative.put(edge[1], edge[1]);
      }
    }

    // for every edges, combine the unions of its vertices into 1 single union
    for (int[] edge : edges) {
      // if both vertices are already in the same unions, it means that's the redundant connection
      if (verticesToUnionRepresentative.get(edge[0]) == verticesToUnionRepresentative.get(edge[1])) {
        return edge;
      }
      verticesToUnionRepresentative.put(edge[1], edge[0]);
    }

    return null;
  }
}

}