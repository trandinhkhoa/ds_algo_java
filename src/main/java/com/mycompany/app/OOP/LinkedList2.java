package com.mycompany.app.OOP;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class LinkedList2 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // https://leetcode.com/problems/reverse-linked-list/
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
    // https://leetcode.com/problems/merge-two-sorted-lists/
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newHead = null;
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            newHead = list1;
            list1 = list1.next;
        } else {
            newHead = list2;
            list2 = list2.next;
        }
        ListNode iter = newHead;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                iter.next = list1;
                iter = iter.next;
                list1 = list1.next;
            } else {
                iter.next = list2;
                iter = iter.next;
                list2 = list2.next;
            }
        }
        if (list1 != null) {
            iter.next = list1;
        } else {
            iter.next = list2;
        }
        return newHead;
    }
    // https://leetcode.com/problems/linked-list-cycle/
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        if (fast != null) {
            fast = fast.next;
        }
        while (slow != null && fast != null) {
            if (slow == fast) {
                return true;
            }
            slow = slow.next;
            fast = fast.next;
            if (fast != null) {
                fast = fast.next;
            }
        }
        return false;
    }

    // https://leetcode.com/problems/reorder-list/
    public void reorderList(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode iter = head;
        while (iter != null) {
            stack.push(iter);
            iter = iter.next;
        }

        int stackOrigSize = stack.size();
        ListNode topDownIter = head;
        while ((stackOrigSize % 2 == 0 && stack.size() > stackOrigSize / 2) || (stackOrigSize % 2 != 0 && stack.size() > stackOrigSize / 2 + 1))  {
            ListNode bottomUpIter = stack.pop();
            ListNode topDownIterNext = topDownIter.next;
            topDownIter.next = bottomUpIter;
            bottomUpIter.next = topDownIterNext;
            topDownIter = topDownIterNext;
        }
        topDownIter.next = null;
    }

    public void reorderList2(ListNode head) {
        // find midpoint
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
            if (fast != null) {
                fast = fast.next;
            }
        }

        // reverse the second half
        ListNode iter = slow;
        ListNode prev = null;
        while (iter != null) {
            ListNode nextNode = iter.next;
            iter.next = prev;
            prev = iter;
            iter = nextNode;
        }
        ListNode reversedHalfHead = prev;

        // merge
        ListNode iter1 = head;
        ListNode iter2 = reversedHalfHead;
        while (iter1 != reversedHalfHead && iter2 != null) {
            ListNode tmp1 = iter1.next;
            iter1.next = iter2;
            iter1 = tmp1;

            ListNode tmp2 = iter2.next;
            iter2.next = iter1;
            iter2 = tmp2;
        }
    }

    // https://leetcode.com/problems/remove-nth-node-from-end-of-list/
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // find length
        int listLength = 0;
        ListNode iter = head;
        while (iter != null) {
            listLength += 1;
            iter = iter.next;
        }
        int index = 0;
        ListNode nnode = head;
        ListNode prev = null;
        while (index < (listLength - n)) {
            prev = nnode;
            nnode = nnode.next;
            index++;
        }
        //found the node
        ListNode next = nnode.next;
        nnode.next = null;
        if (prev != null) {
            prev.next = next;
        } else {
            head = next;
        }
        return head;
    }
    // https://leetcode.com/problems/lru-cache/
    class LRUCache {
        class Node {
            Node prev;
            Node next;
            int val;
            int key;
            Node(int key, int val) {
                this.key = key;
                this.val = val;
            }
        }

        Map<Integer, Node> keyToNodeMap = new HashMap<>();
        Node head;
        Node tail;
        int capacity;

        public LRUCache(int capacity) {
            this.capacity = capacity;
        }

        private void moveNodeToTail(Node node) {
            Node prev = node.prev;
            Node next = node.next;

            // if moved node is tail , nothing to do
            if (next == null) {
                return;
            }

            // if middle, move to tail
            if (prev != null && next != null) {
                next.prev = node.prev;
                prev.next = node.next;

                tail.next = node;
                node.prev = tail;
                node.next = null;
                tail = node;
            }


            // if moved node is head
            if (prev == null) {
                // assign new head
                head = node.next;
                head.prev = null;

                // move to tail
                tail.next = node;
                node.prev = tail;
                node.next = null;
                tail = node;
            }

        }
        public int get(int key) {
            if (!keyToNodeMap.containsKey(key)) {
                return -1;
            }
            // move to tail
            Node node = keyToNodeMap.get(key);
            moveNodeToTail(node);
            return node.val;
        }

        public void put(int key, int val) {
            boolean isNewKey = !keyToNodeMap.containsKey(key);
            // check new key and if exceeded capacity
            if (isNewKey && keyToNodeMap.size() == capacity) {
                // remove head
                // from the map
                keyToNodeMap.remove(head.key);
                // from the list
                Node newHead = head.next;

                if (newHead != null) {
                    newHead.prev = null;
                }
                head.next = null;
                head = newHead;
            }

            if (isNewKey) {
                // create new node
                Node newNode = new Node(key, val);
                keyToNodeMap.put(key, newNode);
                //check if empty
                if (head == null) {
                    head = newNode;
                    tail = newNode;
                    return;
                }

                // put at the tail
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            } else {
                Node node = keyToNodeMap.get(key);
                node.val = val;
                moveNodeToTail(node);
            }
        }
    }
}

