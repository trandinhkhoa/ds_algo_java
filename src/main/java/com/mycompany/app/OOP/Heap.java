package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

import com.mycompany.app.OOP.Heap.Solution_leastInterval.MyComparator;

import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Heap {
    // can be represented by an array
    // where childs of i are 2i+1 and 2i+2
    //
    // https://leetcode.com/problems/k-closest-points-to-origin/description/
    class Solution {
        // https://leetcode.com/problems/k-closest-points-to-origin/description/
        class Point {
            int x;
            int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public String toString() {
                return "[" + x + "," + y + "]";
            }
        }

        class PointComparator implements Comparator<Point> {
            public int compare(Point p1, Point p2) {
                double distance1 = Math.sqrt(Math.pow(p1.x, 2) + Math.pow(p1.y, 2));
                double distance2 = Math.sqrt(Math.pow(p2.x, 2) + Math.pow(p2.y, 2));
                if (distance1 - distance2 == 0) {
                    return 0;
                } else if (distance2 - distance1 > 0) {
                    return 1;
                } else {
                    return -1;
                }
            }
        }

        public int[][] kClosest(int[][] points, int k) {
            PriorityQueue<Point> heap = new PriorityQueue<>(new PointComparator());
            for (int[] point : points) {
                heap.add(new Point(point[0], point[1]));
                System.out.println("heap = " + heap);
                if (heap.size() > k) {
                    heap.poll();
                }
                System.out.println("heap = " + heap);
            }
            int[][] result = new int[heap.size()][2];
            int i = 0;
            for (Point point : heap) {
                System.out.println("point = " + point);
                System.out.println("point.x = " + point.x);
                System.out.println("point.y = " + point.y);
                int[] p = new int[2];
                p[0] = point.x;
                p[1] = point.y;
                System.out.println("p[0] = " + p[0]);
                System.out.println("p[1] = " + p[1]);
                System.out.println("p = " + p);
                result[i] = p;
                System.out.println("result = " + result[0][0]);
            }
            return result;
        }
    }

    // https://leetcode.com/problems/kth-largest-element-in-a-stream/
    class KthLargest {

        PriorityQueue<Integer> maxHeap;
        int capacity;

        public KthLargest(int k, int[] nums) {
            maxHeap = new PriorityQueue<>();
        }

        public int add(int val) {
            maxHeap.add(val);
            if (maxHeap.size() > capacity) {
                maxHeap.poll();
            }
            return maxHeap.peek();
        }
    }

    class Solution_leastInterval {
        class Tuple {
            char task;
            int freq;
            int cooldown;

            Tuple(char task, int freq, int cooldown) {
                this.task = task;
                this.freq = freq;
                this.cooldown = cooldown;
            }

            @Override
            public String toString() {
                return "[" + task + "," + freq + "," + cooldown + "]";
            }
        }

        class MyComparator implements Comparator<Tuple> {
            public int compare(Tuple t1, Tuple t2) {
                if (t1.freq > t2.freq) {
                    return -1;
                } else if (t1.freq < t2.freq) {
                    return 1;
                } else {
                    return 0;
                }
            }
        }

        public int leastInterval(char[] tasks, int n) {
            // Map<Character, Tuple> freqTable = new HashMap<>();
            // for (char task : tasks) {
            //     if (freqTable.containsKey(task)) {
            //         Tuple existingTuple = freqTable.get(task);
            //         existingTuple.freq++;
            //     } else {
            //         Tuple newTuple = new Tuple(task, 1, 0);
            //         freqTable.put(task, newTuple);
            //     }
            // }
            Tuple[] freqTable = new Tuple[26];
            for (char task : tasks) {
                if (freqTable[task - 'a'] == null) {
                    freqTable[task - 'a'] = new Tuple(task, 1, n);
                } else {
                    freqTable[task - 'a'].freq++;
                }
            }
            System.out.println("freqTable = " + freqTable);

            PriorityQueue<Tuple> todoHeap = new PriorityQueue<>(new MyComparator());
            for (Tuple entry : freqTable) {
                todoHeap.add(entry);
            }
            // System.out.println("todoHeap = " + todoHeap);
            int count = 0;

            while (todoHeap.size() >0) {
                // System.out.println("--------todoHeap = " + todoHeap);
                int cycle = n ;
                List<Tuple> cooldownList = new ArrayList<>();
                while (cycle > 0 && todoHeap.size() > 0) {
                    Tuple maxFreqEntry = todoHeap.poll();
                    maxFreqEntry.freq--;
                    if (maxFreqEntry.freq > 0) {
                        cooldownList.add(maxFreqEntry);
                    }
                    cycle--;
                    count++;
                }

                // update cd and add back to todoHeap if cd == 0
                todoHeap.addAll(cooldownList);
                cooldownList = new ArrayList<>();
                count = cycle + count;
            }
            return count;
        }
    }
    class Twitter {
        class MyHeap<T>  {
            Comparator<T> comparator;
            List<T> queue;

            MyHeap(Comparator<T> comparator) {
                this.comparator = comparator;
            }

            int size() {
                return this.queue.size();
            }
            T poll() {
                if (queue.size() <= 0) {
                    return null;
                }
                T polled = queue.get(0);
                queue.set(0, queue.get(queue.size() - 1));
                queue.remove(queue.size()-1);
                siftdown(0);
                return polled;
            }

            void siftdown(int i) {
                int left = 2*i + 1;
                int right = 2*i + 2;

                int indexOfLargest = i;
                // no child
                if (left < queue.size() && comparator.compare(queue.get(left), queue.get(indexOfLargest)) > 0) {
                    indexOfLargest = left;
                }
                if (right < queue.size() && comparator.compare(queue.get(left), queue.get(indexOfLargest)) > 0) {
                    indexOfLargest = right;
                }
                if (indexOfLargest != i) {
                    T temp = queue.get(i);
                    queue.set(i, queue.get(indexOfLargest));
                    queue.set(indexOfLargest, temp);
                    siftdown(indexOfLargest);
                }
            }

            void add(T elem) {
                queue.add(elem);
                siftup(queue.size() - 1);
            }

            void siftup(int i) {
                if (i == 0) {
                    return;
                }
                int parent = (i-1)/2;

                if (comparator.compare(queue.get(i), queue.get(parent)) > 0) {
                    T temp = queue.get(i);
                    queue.set(i, queue.get(parent));
                    queue.set(parent, temp);
                    siftdown(parent);
                }
            }
        }

        class Tweet {
          int tweetId;
          int timestamp;
          Tweet(int tweetId, int timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
          }
        }

        class User {
            List<Tweet> tweets;
            Set<User> followers;
            Set<User> followees;
            int userId;
            MyHeap<Tweet> newsFeed;
            User(Integer userId) {
                this.userId = userId;
                tweets = new ArrayList<>();
                followers = new HashSet<>();
                followees = new HashSet<>();

            }
        }

        int timestamp = 0;
        Map<Integer, User> mapIdToUser = new HashMap<>();
        int newsFeedMaxSize = 10;
        public Twitter() {
        }

        public void postTweet(int userId, int tweetId) {
            // add to the list of users' tweets
            if (!mapIdToUser.containsKey(userId)) {
              mapIdToUser.put(userId, new User(userId));
            }
            User user = mapIdToUser.get(userId);
            user.tweets.add(new Tweet(tweetId, this.timestamp++));
        }

        public List<Integer> getNewsFeed(int userId) {
            // return news feed heap
            // System.out.println("newsfeed = " + mapIdToUser.get(userId).newsFeed);
            if (!mapIdToUser.containsKey(userId)) {
              return new ArrayList<>();
            }
            User user = mapIdToUser.get(userId);
            // min heap
            user.newsFeed = new MyHeap<>((a,b) -> a.timestamp - b.timestamp);
            for (User followee : user.followees) {
              for (Tweet tweet : followee.tweets) {
                user.newsFeed.add(tweet);
                if (user.newsFeed.size() > newsFeedMaxSize) {
                  user.newsFeed.poll();
                }
              }
            }
            for (Tweet tweet : user.tweets) {
                user.newsFeed.add(tweet);
                if (user.newsFeed.size() > newsFeedMaxSize) {
                  user.newsFeed.poll();
              }
            }
            List<Tweet> list = new ArrayList<>(mapIdToUser.get(userId).newsFeed.queue);
            // sort decreasing
            list.sort((a,b) -> b.timestamp - a.timestamp);
            List<Integer> result = new ArrayList<>();
            for (Tweet tweet : list) {
              result.add(tweet.tweetId);
            }
            return result;
        }

        public void follow(int followerId, int followeeId) {
            // go through followee list of tweets and update follower's newsfeed heap
            if (!mapIdToUser.containsKey(followerId)) {
              mapIdToUser.put(followerId, new User(followerId));
            }
            if (!mapIdToUser.containsKey(followeeId)) {
              mapIdToUser.put(followeeId, new User(followeeId));
            }
            User followee = mapIdToUser.get(followeeId);
            User follower = mapIdToUser.get(followerId);
            follower.followees.add(followee);
            followee.followers.add(follower);
        }

        public void unfollow(int followerId, int followeeId) {
            // discard and rebuild the follower's newsfeeds
            User follower = mapIdToUser.get(followerId);
            User removedFollowee = mapIdToUser.get(followeeId);
            follower.followees.remove(removedFollowee);
        }
    }

    /**
     * Your Twitter object will be instantiated and called as such:
     * Twitter obj = new Twitter();
     * obj.postTweet(userId,tweetId);
     * List<Integer> param_2 = obj.getNewsFeed(userId);
     * obj.follow(followerId,followeeId);
     * obj.unfollow(followerId,followeeId);
     */
}