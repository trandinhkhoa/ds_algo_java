package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Map;
import java.util.HashMap;

public class Trees2 {

  public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
      this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  // https://leetcode.com/problems/invert-binary-tree/
  public TreeNode invertTree(TreeNode root) {
    if (root == null) {
      return null;
    }
    TreeNode tmp = root.left;
    root.left = root.right;
    root.right = tmp;
    invertTree(root.left);
    invertTree(root.right);
    return null;
  }

  // https://leetcode.com/problems/maximum-depth-of-binary-tree/submissions/1770486642/
  private int maxDepthHelper(TreeNode node, int currentDepth) {
    if (node == null) {
      return currentDepth;
    }
    int leftDepth = maxDepthHelper(node.left, currentDepth + 1);
    int rightDepth = maxDepthHelper(node.right, currentDepth + 1);

    int max = leftDepth > rightDepth ? leftDepth : rightDepth;
    return max;
  }

  public int maxDepth(TreeNode root) {
    return maxDepthHelper(root, 0);
  }

  // https://leetcode.com/problems/diameter-of-binary-tree/
  class diameterOfBinaryTreeSolution {
    int maxDiameter = 0;

    // maxDepth is respective of the current node
    // on the other hand, maxDiameter is with respective to the whole tree, hence
    // it's a global var
    Integer diameterOfBinaryTreeHelper(TreeNode node) {
      if (node == null) {
        return 0;
      }

      // find max depth left
      int depthLeft = diameterOfBinaryTreeHelper(node.left);
      // find max depth right
      int depthRight = diameterOfBinaryTreeHelper(node.right);
      // find maxDepth
      int maxDepth = depthLeft > depthRight ? depthLeft : depthRight;

      int diameter = depthLeft + depthRight;
      // find max diameter
      maxDiameter = diameter > maxDiameter ? diameter : maxDiameter;

      // return max depth
      return 1 + maxDepth;
    }

    public int diameterOfBinaryTree(TreeNode root) {
      diameterOfBinaryTreeHelper(root);
      return maxDiameter;
    }
  }

  // https://leetcode.com/problems/balanced-binary-tree/
  int isBalancedHelper(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int leftHeight = isBalancedHelper(node.left);
    if (leftHeight < 0) {
      return -1;
    }
    int rightHeight = isBalancedHelper(node.right);
    if (rightHeight < 0) {
      return -1;
    }
    if ((leftHeight - rightHeight > 1) || (rightHeight - leftHeight > 1)) {
      return -1;
    }
    int largerHeight = leftHeight > rightHeight ? leftHeight : rightHeight;
    return 1 + largerHeight;
  }

  public boolean isBalanced(TreeNode root) {
    return isBalancedHelper(root) >= 0;
  }

  // https://leetcode.com/problems/same-tree/
  public boolean isSameTree(TreeNode p, TreeNode q) {
    if (p == null && q == null) {
      return true;
    } else if ((p != null) && (q != null) && (p.val == q.val)) {
      return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    } else {
      return false;
    }
  }

  // https://leetcode.com/problems/subtree-of-another-tree/
  class SolutionIsSubTree {
    boolean isSameTree(TreeNode p, TreeNode q) {
      if (p == null && q == null) {
        return true;
      } else if (p != null && q != null && p.val == q.val) {
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
      } else {
        return false;
      }
    }

    void findPotentialSubRoot(TreeNode node, TreeNode subRoot, List<TreeNode> potentialSubRootList) {
      if (node == null) {
        return;
      }
      if (node.val == subRoot.val) {
        potentialSubRootList.add(node);
      }
      findPotentialSubRoot(node.left, subRoot, potentialSubRootList);
      findPotentialSubRoot(node.right, subRoot, potentialSubRootList);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
      List<TreeNode> potentialSubRootList = new ArrayList<>();
      findPotentialSubRoot(root, subRoot, potentialSubRootList);
      for (TreeNode potentialSubRoot : potentialSubRootList) {
        if (isSameTree(potentialSubRoot, subRoot)) {
          return true;
        }
      }
      return false;
    }
  }

  // https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
  public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if (p.val < root.val && q.val < root.val) {
      return lowestCommonAncestor(root.left, p, q);
    } else if (p.val > root.val && q.val > root.val) {
      return lowestCommonAncestor(root.right, p, q);
    } else {
      return root;
    }
  }

  // https://leetcode.com/problems/binary-tree-level-order-traversal/
  /**
   * Definition for a binary tree node.
   * public class TreeNode {
   * int val;
   * TreeNode left;
   * TreeNode right;
   * TreeNode() {}
   * TreeNode(int val) { this.val = val; }
   * TreeNode(int val, TreeNode left, TreeNode right) {
   * this.val = val;
   * this.left = left;
   * this.right = right;
   * }
   * }
   */
  class Solution_LevelOrder {
    public class MyQueue<T> {
      class Node {
        T val;
        Node next;

        Node(T val) {
          this.val = val;
        }
      }

      class MyIterator implements Iterator<T> {
        Node curNode;

        MyIterator() {
          curNode = head;
        }

        public boolean hasNext() {
          if (curNode != null) {
            return true;
          } else {
            return false;
          }
        }

        public T next() {
          if (hasNext()) {
            Node oldCurrentNode = curNode;
            curNode = curNode.next;
            return oldCurrentNode.val;
          } else {
            return null;
          }
        }
      }

      Node head;
      Node tail;
      Integer size = 0;

      void add(T val) {
        if (tail != null) {
          // System.out.println("adding = " + ((TreeNode) val).val);
          tail.next = new Node(val);
          tail = tail.next;
        } else {
          // System.out.println("empty. adding = " + ((TreeNode) val).val);
          head = new Node(val);
          tail = head;
        }
        size++;
      }

      T poll() {
        if (size == 0) {
          return null;
        }
        size--;
        Node oldHead = head;
        // System.out.println("dequeue = " + ((TreeNode) oldHead.val).val);
        head = head.next;
        if (head == null) {
          tail = null;
        }
        return oldHead.val;
      }

      Iterator<T> iterator() {
        return new MyIterator();
      }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
      List<List<Integer>> listOfLevels = new ArrayList<>();

      // queue
      MyQueue<TreeNode> currentQueue = new MyQueue<>();
      if (root != null) {
        currentQueue.add(root);
      }

      List<Integer> level = new ArrayList<>();
      Iterator<TreeNode> iter = currentQueue.iterator();
      while (iter.hasNext()) {
        TreeNode node = iter.next();
        level.add(node.val);
      }
      if (level.size() > 0) {
        listOfLevels.add(level);
      }

      MyQueue<TreeNode> nxtLevel = new MyQueue<>();
      while (currentQueue.size > 0) {
        // unqueue
        TreeNode node = currentQueue.poll();
        // System.out.println("currentQueue.size = " + currentQueue.size);

        // prepare next queue
        if (node.left != null) {
          nxtLevel.add(node.left);
        }
        if (node.right != null) {
          nxtLevel.add(node.right);
        }
        // if queue empty , start using next queue
        if (currentQueue.size == 0) {
          // System.out.println("nxtLevel.size = " + nxtLevel.size);
          level = new ArrayList<>();
          iter = nxtLevel.iterator();
          while (iter.hasNext()) {
            node = iter.next();
            level.add(node.val);
          }
          if (level.size() > 0) {
            listOfLevels.add(level);
          }
          currentQueue = nxtLevel;
          nxtLevel = new MyQueue<>();
        }
      }
      return listOfLevels;
    }
  }

  private List<Integer> queueOfNodeToListOfInteger(Queue<TreeNode> queue) {
    List<Integer> currentLevel = new ArrayList<>();
    Iterator<TreeNode> iter = queue.iterator();
    while (iter.hasNext()) {
      currentLevel.add(iter.next().val);
    }
    return currentLevel;
  }

  public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> listOfLevels = new ArrayList<>();
    if (root == null) {
      return listOfLevels;
    }

    Queue<TreeNode> currentLevelQueue = new LinkedList<>();
    currentLevelQueue.add(root);

    listOfLevels.add(queueOfNodeToListOfInteger(currentLevelQueue));

    Queue<TreeNode> nextLevelQueue = new LinkedList<>();

    while (currentLevelQueue.size() > 0) {
      TreeNode node = currentLevelQueue.poll();
      if (node.left != null) {
        nextLevelQueue.add(node.left);
      }
      if (node.right != null) {
        nextLevelQueue.add(node.right);
      }
      if (currentLevelQueue.size() == 0 && nextLevelQueue.size() > 0) {
        listOfLevels.add(queueOfNodeToListOfInteger(nextLevelQueue));
        currentLevelQueue = nextLevelQueue;
        nextLevelQueue = new LinkedList<>();
      }
    }
    return listOfLevels;
  }

  // https://leetcode.com/problems/count-good-nodes-in-binary-tree/
  class SolutionGoodNodes {
    List<TreeNode> goodNodeList = new ArrayList<>();

    void dfs(TreeNode node, int max) {
      if (node == null) {
        return;
      }

      if (node.val >= max) {
        max = node.val;
        goodNodeList.add(node);
      }
      dfs(node.left, max);
      dfs(node.right, max);
    }

    public int goodNodes(TreeNode root) {
      int max = root.val;
      dfs(root, max);
      return goodNodeList.size();
    }
  }

  // https://leetcode.com/problems/kth-smallest-element-in-a-bst/
  class Solution_kthSmallest {
    List<TreeNode> listOfNodes = new ArrayList<>();

    void dfs(TreeNode node, int k) {
      if (node == null) {
        return;
      }
      dfs(node.left, k);
      listOfNodes.add(node);
      dfs(node.right, k);
    }

    public int kthSmallest(TreeNode root, int k) {
      dfs(root, k);
      for (int i = 0; i < listOfNodes.size(); i++) {
        if (i == k - 1) {
          return listOfNodes.get(i).val;
        }
      }
      return -1;
    }
  }

  class Solution_buildTree {
    Map<Integer, Integer> valueToIndexInorder = new HashMap<>();

    TreeNode helper(int[] preorder, int pBegin, int pEnd, int[] inorder, int iBegin, int iEnd) {
      if (pBegin > pEnd) {
        return null;
      }
      TreeNode node = new TreeNode(preorder[pBegin]);
      int leftBranchLength = valueToIndexInorder.get(preorder[pBegin]) - iBegin;
      node.left = helper(preorder, pBegin + 1, pBegin + 1 + leftBranchLength - 1, inorder, iBegin,
          iBegin + leftBranchLength - 1);
      node.right = helper(preorder, pBegin + 1 + leftBranchLength - 1 + 1, pEnd, inorder,
          valueToIndexInorder.get(preorder[pBegin]) + 1, iEnd);
      return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

      Map<Integer, Integer> valueToIndexInorder = new HashMap<>();
      for (int i = 0; i < inorder.length; i++) {
        valueToIndexInorder.put(inorder[i], i);
      }
      return helper(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1);
    }
  }

  // https://leetcode.com/problems/implement-trie-prefix-tree/
  class Trie {
    Map<Character, Map> trieRoot;

    public Trie() {
      trieRoot = new HashMap<>();
    }

    public void insert(String word) {
      Map<Character, Map> node = trieRoot;
      for (char c : word.toCharArray()) {
        if (!node.containsKey(c)) {
          node.put(c, new HashMap<Character, Map>());
        }
        node = node.get(c);
      }
      node.put('*', null);
    }

    public boolean search(String word) {
      Map<Character, Map> node = trieRoot;
      for (char c : word.toCharArray()) {
        if (!node.containsKey(c)) {
          return false;
        }
        node = node.get(c);
      }
      return node.containsKey('*');
    }

    public boolean startsWith(String prefix) {
      Map<Character, Map> node = trieRoot;
      for (char c : prefix.toCharArray()) {
        if (!node.containsKey(c)) {
          return false;
        }
        node = node.get(c);
      }
      return true;
    }
  }

  /**
   * Your Trie object will be instantiated and called as such:
   * Trie obj = new Trie();
   * obj.insert(word);
   * boolean param_2 = obj.search(word);
   * boolean param_3 = obj.startsWith(prefix);
   */

  // https://leetcode.com/problems/design-add-and-search-words-data-structure/
  class WordDictionary {
    Map<Character, Map> trieRoot;

    public WordDictionary() {
      trieRoot = new HashMap<>();
    }

    public void addWord(String word) {
      Map<Character, Map> node = trieRoot;
      for (char c : word.toCharArray()) {
        if (!node.containsKey(c)) {
          node.put(c, new HashMap<Character, Map>());
        }
        node = node.get(c);
      }
      node.put('*', null);
    }

    boolean searchHelper(Map<Character, Map> node, String word) {
      if (node == null) {
        return false;
      }
      if (word.equals("*")) {
        if (node.containsKey('*')) {
            return true;
        } else {
            return false;
        }
      }
      if (word.charAt(0) == '.') {
        for (Map.Entry<Character, Map> entry : node.entrySet()) {
          if (searchHelper(entry.getValue(), word.substring(1))) {
            return true;
          }
        }
        return false;
      } else if (node.containsKey(word.charAt(0))) {
        return searchHelper(node.get(word.charAt(0)), word.substring(1));
      } else {
        return false;
      }
    }

    public boolean search(String word) {
    //   System.out.println("searching...");
      Map<Character, Map> node = trieRoot;
      word = word + "*";
      return searchHelper(node, word);
    }
  }
}
