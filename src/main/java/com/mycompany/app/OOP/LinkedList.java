package com.mycompany.app.OOP;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import org.w3c.dom.Node;

public class LinkedList {
    //   Definition for singly-linked list.
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode tmp = cur.next;
            cur.next = prev;
            prev = cur;
            cur = tmp;
        }
        ListNode newHead = prev;
        return newHead;
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode iter1 = list1;
        ListNode iter2 = list2;
        ListNode newHead = null;
        // firstTime can be removed
        boolean firstTime = true;
        ListNode newIter = new ListNode();
        while (iter1 != null || iter2 != null) {
            // these 2 following null check does not need to be in every loop
            if (iter2 == null) {
                newIter.next = iter1;
                iter1 = iter1.next;
            } else if (iter1 == null) {
                newIter.next = iter2;
                iter2 = iter2.next;
            } else if (iter1.val <= iter2.val) {
                newIter.next = iter1;
                iter1 = iter1.next;
            } else {
                newIter.next = iter2;
                iter2 = iter2.next;
            }
            if (firstTime) {
                newHead = newIter.next;
                firstTime = false;
            }
            newIter = newIter.next;
        }
        return newHead;
    }

    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        // i used to make a mistake where i check fast.next != null inside the loop, resulting in the middle point being shifted 1 position to the right incase the length is odd
        // this will make the merge not always ending on the last element of the 2nd half
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // reverse the 2nd half
        ListNode iter = slow;
        ListNode prev = null;
        while (iter != null) {
            ListNode tmp = iter.next;
            iter.next = prev;
            prev = iter;
            iter = tmp;
        }

        // merge the 1st and reversed 2nd half
        ListNode iter1 = head;
        ListNode iter2 = prev;

        // notice that the last elem of the merged list will always be the last of the reversed 2nd half (the middle point)
        while (iter2.next != null) {
            ListNode tmp1 = iter1.next;
            iter1.next = iter2;
            iter1 = tmp1;

            ListNode tmp2 = iter2.next;
            iter2.next = iter1;
            iter2 = tmp2;
        }

    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (n == 0) {
            return head;
        }
        int length = 0;

        ListNode iter = head;
        while (iter != null) {
            iter = iter.next;
            length++;
        }

        if (length == 1 && n == 1) {
            return null;
        }
        if (n == length) {
            return head.next;
        }
        int indexBeforeRemoval = length - n;
        int count = 0;
        iter = head;
        while (count < indexBeforeRemoval) {
            iter = iter.next;
        }
        iter.next = iter.next.next;
        return head;
    }

    // Definition for a Node with random pointer
    class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public Node copyRandomList(Node head) {
        // copy the list without random pointers
        // hash table to store the new node and their memory location
        // key : index in the list , value : new memory location
        Map<Node, Node> oldToNewMap = new HashMap<>();
        Node iter = head;
        Node copyPrev = null;
        Node copyHead = null;
        while (iter != null) {
            Node newCopy = new Node(iter.val);
            if (copyPrev != null) {
                copyPrev.next = newCopy;
            } else {
                copyHead = newCopy;
            }
            oldToNewMap.put(iter, newCopy);
            copyPrev = newCopy;
            iter = iter.next;
        }

        // System.out.println("copied");
        // iter = copyHead;
        // while (iter != null) {
        //     System.out.print(iter.val +  " ( " + iter + " ) " + " : " + iter.random + " ; ");
        //     iter = iter.next;
        // }

        // iterate the orig list to re-create "random" connections
        iter = head;
        while (iter != null) {
            // get the corresponding new node
            Node copyNode = oldToNewMap.get(iter);
            // get the corresponding random node and assign it to copy.random
            copyNode.random = oldToNewMap.get(iter.random);
            iter = iter.next;
        }
        return copyHead;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode iter1 = l1;
        ListNode iter2 = l2;

        ListNode prev = null;
        ListNode sumHead = prev;
        int carry = 0;
        while (iter1 != null || iter2 != null) {
            int operand1 = 0;
            if (iter1 != null) {
                operand1 = iter1.val;
                iter1 = iter1.next;
            }
            int operand2 = 0;
            if (iter2 != null) {
                operand2 = iter2.val;
                iter2 = iter2.next;
            }
            int sum = (operand1 + operand2 + carry) % 10;
            if (operand1 + operand2 + carry >= 10) {
                carry = 1;
            } else {
                carry = 0;
            }

            if (prev == null) {
                prev = new ListNode(sum);
                sumHead = prev;
            } else {
                prev.next = new ListNode(sum);
                prev = prev.next;
            }

        }

        if (carry > 0) {
            prev.next = new ListNode(1);
        }
        return sumHead;
    }

    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public int findDuplicateXor(int[] nums) {
        // find xorN = xor from (1->n)
        int xorN = 0;
        for (int num =1; num <= nums.length - 1; num++) {
            xorN = xorN ^ num;
        }
        // find xorNums = xor of nums = xor from (1-> n) ^ duplicate
        int xorNums = 0;
        for (int num : nums) {
            xorNums = xorNums ^ num;
        }
        // xorN ^ xorNums = xor(1->n) ^ xor (1->n) ^ duplicate = 0 ^ duplicate
        return xorN ^ xorNums;

        // but the above solution only works if there is only 1 instance of the duplicate = the rest is guarantee to be from 1 -> n
    }

    public int findDuplicate(int[] nums) {
        // nums.length = n + 1, each num is in the range [1,n]
        // -> nums[i] can be considered a pointer to the next node at nums[nums[i]]
        // - e.g. from head i = 0 go to next node nums[0], then nums[nums[0]]
        // a duplicate in nums means there are i != j so that nums[i] == nums[j] = k both pointing to nums[k]
        // this together with the fact that all node has a previous node
        // -> there is a cycle in the list that starts with the node representing nums[k]
        // Goal: find the cycle starting point
        // step 1. use slow + fast pointers, find the meeting point
            // assume slow pointer arrive at the start of the loop after m steps
                // the fast pointer already traveled 2m steps and is 2m - m = m into the loop
                // the fast pointer is now (m mod Loop_size) = M node after the start of the loop
                // the fast pointer is now Loop_size - M node behind the start of the loop = the slow pointer
                // the difference in speed between the fast and the slow pointer is 2 -1 = 1 (nodes/turn)
                // the fast pointer will catch up with the slow after (Loop_size - M) / 1 = Loop_size - M turn
                // in that time the slow pointer traveled (1 nodes/turn * Loop_size - M turn) = Loop_size - M nodes
                // -> they meet at Loop_size - M nodes after the begin of the loop
                // -> the meeting point is M nodes before the start of the loop -> still not useful info w/o understanding what M is
        // step 2.prove that the meeting point is m nodes away from the cycle starting point, the head of the list is also m nodes away from the starting point (m still unknown)
            // by definition of M, m = kL + M with k = any positive integer
            // it mean from the meeting point, moving m nodes will bring us to the start of the loop
            // we have the meeting point, but we dont know m = ?
            // but by definition of m, we know the head of the list is also m nodes before the start of the loop.
        // -> a pointer at the head of the list, a pointer at the meeting point, move them 1 node at a time -> start of the cycle = where they meet

        int slow = 0;
        int fast = 0;
        while (true) {
            slow = nums[slow];
            fast = nums[fast];
            fast = nums[fast];
            if (slow == fast) {
                break;
            }
        }
        int meetPoint = slow;

        int head = 0;
        while (true) {
            meetPoint = nums[meetPoint];
            head = nums[head];
            if (meetPoint == head) {
                return head;
            }
        }
    }

    class LRUCache {

        // key points:
        // least recently used != frequency
        // - everytime a node is touched, move it to the beginning -> then the tail is always the least recently used
        // - double linked list, to be able to remove/move any node to the beginning in constant time
        // - move = remove + add = have dedicated functions to be less error prone
        // - hash table to constantly map from key to a node
        class Node {
            int key;
            int val;
            Node next;
            Node prev;

            Node(int key, int val) {
                this.key = key;
                this.val = val;
                this.next = null;
                this.prev = null;
            }
        }

        int capacity;
        Map<Integer, Node> keyToNodeMap;
        Node lruList;
        Node tail;

        public LRUCache(int capacity) {
            this.keyToNodeMap = new HashMap<>();
            this.capacity = capacity;
            this.lruList = null;
            this.tail = null;
        }

        private void remove(Node node) {
            Node prev = node.prev;
            Node next = node.next;
            if (prev != null) {
                prev.next = next;
            }
            if (next != null) {
                next.prev = prev;
            }
            // the touchNOde might be the tail, in which case the tail should be updated
            if (this.tail == node) {
                this.tail = prev;
            }
        }

        private void add(Node node) {
            node.prev = null;
            node.next = this.lruList;
            if (this.lruList != null) {
                this.lruList.prev = node;
            }
            this.lruList = node;
        }

        public int get(int key) {
            if (!this.keyToNodeMap.containsKey(key)) {
                return -1;
            }
            // update lruList to move the used key to the list head = most recently used
            Node touchedNode = this.keyToNodeMap.get(key);
            // if not already the head
            if (touchedNode.prev != null) {
                // remove the node
                this.remove(touchedNode);

                // add the node as the head
                this.add(touchedNode);
            }

            return this.keyToNodeMap.get(key).val;
        }

        public void put(int key, int value) {
            if (!this.keyToNodeMap.containsKey(key)) {
                // if key does not exist, create a corresponding node
                Node newNode = new Node(key, value);

                // add the node as the head
                this.add(newNode);

                // update keyToNodeMap
                keyToNodeMap.put(key, newNode);

                // initialize the tail if the list is empty
                // if (this.keyToNodeMap.size() == 1) {
                if (this.tail == null) {
                    this.tail = newNode;
                }

                // evict the tail of the list (least used) if capacity exceeded
                if (this.keyToNodeMap.size() > this.capacity) {
                    keyToNodeMap.remove(this.tail.key);
                    this.remove(this.tail);
                }
            } else {
                // if exists, move the node to head of lruList
                Node updatedNode = this.keyToNodeMap.get(key);

                // if not already the head
                if (updatedNode.prev != null) {
                    // System.out.println("if not already the head " + updatedNode.key + " : " + updatedNode.val);
                    // remove
                    this.remove(updatedNode);

                    // add the node as the head
                    this.add(updatedNode);
                }

                updatedNode.val = value;

                // update keyToNodeMap (not needed)
            }
        }
    }
}
