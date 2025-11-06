package com.mycompany.app.OOP;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * This class demonstrates different ways to implement and use the Queue interface in Java.
 */
public class QueueExamples {

    public static void main(String[] args) {
        // Example 1: Using LinkedList as a Queue
        System.out.println("=== LinkedList as Queue ===");
        linkedListQueueExample();

        // Example 2: Using ArrayDeque as a Queue
        System.out.println("\n=== ArrayDeque as Queue ===");
        arrayDequeQueueExample();

        // Example 3: Using PriorityQueue
        System.out.println("\n=== PriorityQueue ===");
        priorityQueueExample();

        // Example 4: Using ArrayBlockingQueue (thread-safe)
        System.out.println("\n=== ArrayBlockingQueue ===");
        arrayBlockingQueueExample();

        // Example 5: Using LinkedBlockingQueue (thread-safe)
        System.out.println("\n=== LinkedBlockingQueue ===");
        linkedBlockingQueueExample();

        // Example 6: Custom Queue implementation
        System.out.println("\n=== Custom Queue Implementation ===");
        customQueueExample();
    }

    /**
     * Example of using LinkedList as a Queue.
     * LinkedList implements both Queue and Deque interfaces.
     */
    private static void linkedListQueueExample() {
        Queue<String> queue = new LinkedList<>();
        
        // Adding elements (enqueue)
        queue.add("First");      // Throws exception if queue is full
        queue.offer("Second");   // Returns false if queue is full
        queue.add("Third");
        
        System.out.println("Queue: " + queue);
        System.out.println("Size: " + queue.size());
        
        // Examining the head of queue without removing
        System.out.println("Head (peek): " + queue.peek());  // Returns null if queue is empty
        System.out.println("Head (element): " + queue.element());  // Throws exception if queue is empty
        
        // Removing elements (dequeue)
        System.out.println("Removed: " + queue.remove());  // Throws exception if queue is empty
        System.out.println("Removed: " + queue.poll());    // Returns null if queue is empty
        
        System.out.println("Queue after removal: " + queue);
        
        // Clear the queue
        queue.clear();
        System.out.println("Queue after clear: " + queue);
        System.out.println("Is empty? " + queue.isEmpty());
    }

    /**
     * Example of using ArrayDeque as a Queue.
     * ArrayDeque is generally more efficient than LinkedList for queue operations.
     */
    private static void arrayDequeQueueExample() {
        Queue<Integer> queue = new ArrayDeque<>();
        
        // Adding elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        
        System.out.println("Queue: " + queue);
        
        // Process queue elements
        while (!queue.isEmpty()) {
            System.out.println("Processing: " + queue.poll());
        }
    }

    /**
     * Example of using PriorityQueue.
     * Elements are ordered by natural ordering or by a Comparator.
     */
    private static void priorityQueueExample() {
        // Natural ordering (ascending)
        Queue<Integer> minPQ = new PriorityQueue<>();
        minPQ.offer(5);
        minPQ.offer(1);
        minPQ.offer(3);
        
        System.out.println("Min Priority Queue: " + minPQ);
        System.out.println("Elements dequeued in priority order:");
        while (!minPQ.isEmpty()) {
            System.out.println(minPQ.poll());
        }
        
        // Custom ordering (descending)
        Queue<Integer> maxPQ = new PriorityQueue<>((a, b) -> b - a);
        maxPQ.offer(5);
        maxPQ.offer(1);
        maxPQ.offer(3);
        
        System.out.println("\nMax Priority Queue elements dequeued in priority order:");
        while (!maxPQ.isEmpty()) {
            System.out.println(maxPQ.poll());
        }
    }

    /**
     * Example of using ArrayBlockingQueue.
     * A bounded, blocking queue backed by an array.
     */
    private static void arrayBlockingQueueExample() {
        // Create a bounded queue with capacity 3
        Queue<String> queue = new ArrayBlockingQueue<>(3);
        
        queue.offer("Task 1");
        queue.offer("Task 2");
        queue.offer("Task 3");
        
        // This will return false as the queue is full
        boolean added = queue.offer("Task 4");
        System.out.println("Added Task 4: " + added);
        
        System.out.println("Queue: " + queue);
        
        // Process queue
        System.out.println("Processing tasks:");
        while (!queue.isEmpty()) {
            System.out.println("- " + queue.poll());
        }
    }

    /**
     * Example of using LinkedBlockingQueue.
     * An optionally bounded, blocking queue based on linked nodes.
     */
    private static void linkedBlockingQueueExample() {
        // Create an unbounded queue
        Queue<String> unboundedQueue = new LinkedBlockingQueue<>();
        
        // Create a bounded queue with capacity 2
        Queue<String> boundedQueue = new LinkedBlockingQueue<>(2);
        
        unboundedQueue.offer("Item 1");
        unboundedQueue.offer("Item 2");
        unboundedQueue.offer("Item 3");  // This will succeed as the queue is unbounded
        
        System.out.println("Unbounded Queue: " + unboundedQueue);
        
        boundedQueue.offer("Item 1");
        boundedQueue.offer("Item 2");
        boolean added = boundedQueue.offer("Item 3");  // This will return false as the queue is full
        
        System.out.println("Bounded Queue: " + boundedQueue);
        System.out.println("Added Item 3 to bounded queue: " + added);
    }

    /**
     * Example of a custom Queue implementation.
     * This demonstrates how to implement the Queue interface from scratch.
     */
    private static void customQueueExample() {
        MyQueue<Integer> queue = new MyQueue<>();
        
        queue.offer(100);
        queue.offer(200);
        queue.offer(300);
        
        System.out.println("Custom Queue size: " + queue.size());
        System.out.println("Head element: " + queue.peek());
        
        System.out.println("Dequeuing elements:");
        while (!queue.isEmpty()) {
            System.out.println("- " + queue.poll());
        }
    }

    /**
     * A simple custom implementation of the Queue interface using a linked list structure.
     */
    static class MyQueue<E> implements Queue<E> {
        private static class Node<E> {
            E data;
            Node<E> next;
            
            Node(E data) {
                this.data = data;
            }
        }
        
        private Node<E> head;  // For removing elements (front of the queue)
        private Node<E> tail;  // For adding elements (back of the queue)
        private int size;
        
        @Override
        public boolean offer(E e) {
            if (e == null) {
                throw new NullPointerException("Cannot add null element");
            }
            
            Node<E> newNode = new Node<>(e);
            
            if (isEmpty()) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            
            size++;
            return true;
        }
        
        @Override
        public E poll() {
            if (isEmpty()) {
                return null;
            }
            
            E data = head.data;
            head = head.next;
            
            if (head == null) {
                tail = null;  // Queue is now empty
            }
            
            size--;
            return data;
        }
        
        @Override
        public E peek() {
            return isEmpty() ? null : head.data;
        }
        
        @Override
        public boolean isEmpty() {
            return size == 0;
        }
        
        @Override
        public int size() {
            return size;
        }
        
        @Override
        public boolean add(E e) {
            if (offer(e)) {
                return true;
            }
            throw new IllegalStateException("Queue full");
        }
        
        @Override
        public E remove() {
            E x = poll();
            if (x == null) {
                throw new NoSuchElementException("Queue empty");
            }
            return x;
        }
        
        @Override
        public E element() {
            E x = peek();
            if (x == null) {
                throw new NoSuchElementException("Queue empty");
            }
            return x;
        }
        
        @Override
        public boolean contains(Object o) {
            if (o == null) {
                return false;
            }
            
            for (Node<E> curr = head; curr != null; curr = curr.next) {
                if (o.equals(curr.data)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public boolean addAll(java.util.Collection<? extends E> c) {
            boolean modified = false;
            for (E e : c) {
                if (add(e)) {
                    modified = true;
                }
            }
            return modified;
        }
        
        @Override
        public void clear() {
            head = tail = null;
            size = 0;
        }
        
        @Override
        public boolean containsAll(java.util.Collection<?> c) {
            for (Object o : c) {
                if (!contains(o)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean remove(Object o) {
            if (isEmpty() || o == null) {
                return false;
            }
            
            if (o.equals(head.data)) {
                poll();
                return true;
            }
            
            Node<E> prev = head;
            Node<E> curr = head.next;
            
            while (curr != null) {
                if (o.equals(curr.data)) {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                    size--;
                    return true;
                }
                prev = curr;
                curr = curr.next;
            }
            
            return false;
        }
        
        @Override
        public boolean removeAll(java.util.Collection<?> c) {
            boolean modified = false;
            for (Object o : c) {
                if (remove(o)) {
                    modified = true;
                }
            }
            return modified;
        }
        
        @Override
        public boolean retainAll(java.util.Collection<?> c) {
            boolean modified = false;
            Node<E> curr = head;
            Node<E> prev = null;
            
            while (curr != null) {
                if (!c.contains(curr.data)) {
                    if (prev == null) {
                        head = curr.next;
                    } else {
                        prev.next = curr.next;
                    }
                    
                    if (curr == tail) {
                        tail = prev;
                    }
                    
                    size--;
                    modified = true;
                    curr = (prev == null) ? head : prev.next;
                } else {
                    prev = curr;
                    curr = curr.next;
                }
            }
            
            return modified;
        }
        
        @Override
        public Object[] toArray() {
            Object[] result = new Object[size];
            int i = 0;
            for (Node<E> curr = head; curr != null; curr = curr.next) {
                result[i++] = curr.data;
            }
            return result;
        }
        
        @Override
        public <T> T[] toArray(T[] a) {
            if (a.length < size) {
                @SuppressWarnings("unchecked")
                T[] newArray = (T[]) java.lang.reflect.Array.newInstance(
                        a.getClass().getComponentType(), size);
                a = newArray;
            }
            
            int i = 0;
            for (Node<E> curr = head; curr != null; curr = curr.next) {
                @SuppressWarnings("unchecked")
                T value = (T) curr.data;
                a[i++] = value;
            }
            
            if (a.length > size) {
                a[size] = null;
            }
            
            return a;
        }
        
        @Override
        public java.util.Iterator<E> iterator() {
            return new java.util.Iterator<E>() {
                private Node<E> current = head;
                private Node<E> lastReturned = null;
                
                @Override
                public boolean hasNext() {
                    return current != null;
                }
                
                @Override
                public E next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    lastReturned = current;
                    current = current.next;
                    return lastReturned.data;
                }
                
                @Override
                public void remove() {
                    if (lastReturned == null) {
                        throw new IllegalStateException();
                    }
                    MyQueue.this.remove(lastReturned.data);
                    lastReturned = null;
                }
            };
        }
    }
}
