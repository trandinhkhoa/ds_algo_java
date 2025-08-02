package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Graphs {
    void numsIslandsHelper(char[][] grid, boolean[][] visited, int row, int col) {
        visited[row][col] = true;
        // check if not out of bound or not visited first then go
        // up
        if (row - 1 >= 0
            && !visited[row - 1][col]
            && grid[row-1][col] == '1') {
            numsIslandsHelper(grid, visited, row - 1, col);
        }
        // down
        if (row + 1 < grid.length
            && !visited[row + 1][col]
            && grid[row+1][col] == '1') {
            numsIslandsHelper(grid, visited, row + 1, col);
        }
        // left
        if (col - 1 >= 0
            && !visited[row][col - 1]
            && grid[row][col - 1] == '1') {
            numsIslandsHelper(grid, visited, row, col - 1);
        }
        // right
        if (col + 1 < grid[0].length
            && !visited[row][col + 1]
            && grid[row][col+1] == '1') {
            numsIslandsHelper(grid, visited, row, col + 1);
        }
    }

    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int islandsCount = 0;
        // iterate the map
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '1' &&visited[row][col] == false) {
                    islandsCount += 1;
                    // mark the connected land as visited
                    numsIslandsHelper(grid, visited, row, col);
                }
            }
        }
        return islandsCount;
    }

    // https://leetcode.com/problems/max-area-of-island/
    int maxAreaOfIslandHelper(int[][] grid, boolean[][] visited, int row, int col) {
        visited[row][col] = true;
        // check not out of bound and not visited before visit the next cell
        // up
        int area = 1;
        if (row - 1 >= 0
            && grid[row - 1][col] == 1
            && visited[row - 1][col] == false) {
            area = area + maxAreaOfIslandHelper(grid, visited, row - 1, col);
        }
        // down
        if (row + 1  < grid.length
            && grid[row+1][col] == 1
            && visited[row+1][col] == false) {
            area = area + maxAreaOfIslandHelper(grid, visited, row + 1, col);
        }
        // left
        if (col - 1 >= 0
            && grid[row][col - 1] == 1
            && visited[row][col - 1] == false) {
            area = area + maxAreaOfIslandHelper(grid, visited, row, col - 1);
        }
        // right
        if (col + 1 < grid[0].length
            && grid[row][col + 1] == 1
            && visited[row][col + 1] == false) {
            area = area + maxAreaOfIslandHelper(grid, visited, row, col + 1);
        }
        return area;
    }

    public int maxAreaOfIsland(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int maxArea = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1
                    && visited[row][col] == false) {
                        // new island found. find its area
                        int area = maxAreaOfIslandHelper(grid, visited, row, col);
                        maxArea = Math.max(area, maxArea);
                    }
            }
        }
        return maxArea;
    }

    // https://leetcode.com/problems/course-schedule/
    boolean canFinishHelperHasLoop(Map<Integer, List<Integer>> graph, Set<Integer> globalVisited, Set<Integer> curPath, Integer node) {
        curPath.add(node);
        for (Integer neighbor : graph.get(node)) {
            if (curPath.contains(neighbor)) {
                return true;
            }
            if (!globalVisited.contains(neighbor) && canFinishHelperHasLoop(graph, globalVisited, curPath, neighbor)) {
                return true;
            }
        }
        globalVisited.add(node);
        curPath.remove(node);
        return false;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // recreate the adjacency matrix
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int num = 0; num < numCourses; num++) {
            graph.put(num, new ArrayList<Integer>());
        }
        for (int[] edge : prerequisites) {
            graph.get(edge[0]).add(edge[1]);
        }
        // track globally visited node and current path
        Set<Integer> globalVisited = new HashSet<>();
        Set<Integer> curPath = new HashSet<>();

        // try to start dfs at every node
        // return false when a node is revisited in the curPath
        for (Map.Entry<Integer, List<Integer>> node : graph.entrySet()) {
            if (!globalVisited.contains(node.getKey())) {
                if (canFinishHelperHasLoop(graph, globalVisited, curPath, node.getKey())) {
                    return false;
                }
            }
        }
        return true;
    }

    //https://leetcode.com/problems/course-schedule-ii/
    boolean findOrderHelper(Map<Integer, List<Integer>> graph, List<Integer> topoArray, Set<Integer> globalVisited, Set<Integer> curPath, Integer node) {
        if (curPath.contains(node)) {
            return true;
        }
        curPath.add(node);
        for (Integer neighbor : graph.get(node)) {
            if (!globalVisited.contains(neighbor)) {
                boolean hasLoop = findOrderHelper(graph, topoArray, globalVisited, curPath, neighbor);
                if (hasLoop) {
                    return true;
                }
            }
        }
        globalVisited.add(node);
        curPath.remove(node);
        topoArray.add(node);
        return false;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // adjacency matrix
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int node = 0; node < numCourses; node++) {
            graph.put(node, new ArrayList<Integer>());
        }
        for (int[] edge : prerequisites) {
            graph.get(edge[1]).add(edge[0]);
        }
        System.out.println(graph);
        // track globally visited node
        Set<Integer> globalVisited = new HashSet<>();
        Set<Integer> curPath = new HashSet<>();
        List<Integer> topoArray = new ArrayList<>();
        // dfs at every node
        // loop exist if a node is revisted on the recursion path
        // prepend node to the topologically sorted array if all node depending on it are added
        for (Map.Entry<Integer, List<Integer>> node : graph.entrySet()) {
            if (!globalVisited.contains(node.getKey())) {
                boolean hasLoop = findOrderHelper(graph, topoArray, globalVisited, curPath, node.getKey());
                if (hasLoop) {
                    return new int[]{};
                }
            }
        }

        int[] returnArray = new int[topoArray.size()];
        for (int index = topoArray.size() - 1; index >= 0; index--) {
            returnArray[topoArray.size() - 1 - index] = topoArray.get(index);
        }
        return returnArray;
    }

    // https://leetcode.com/problems/network-delay-time/
    public int networkDelayTime(int[][] times, int n, int k) {
        // BEGIN Djikstra
        // recreate the adjacency matrix
        Map<Integer, List<Integer[]>> graph = new HashMap<>();
        for (int node = 1; node <= n; node++) {
            graph.put(node, new ArrayList<>());
        }
        for (int[] edge : times) {
            graph.get(edge[0]).add(new Integer[]{edge[1], edge[2]});
        }
        // add nodes to the unvisited queue/stack
        // init dist[] where dist[v] TRIES to track shortest distance from the source to v
        Queue<Integer> unvisited = new LinkedList<>();
        // Set<Integer> unvisited = new HashSet<>();
        Integer[] dist = new Integer[n+1];
        for (int node = 1; node <= n; node++) {
            unvisited.add(node);
            dist[node] = Integer.MAX_VALUE;
        }
        dist[k] = 0;
        // while the queue is not empty
        while (!unvisited.isEmpty()) {
            // remove the closest unvisited node, v = closestUnvisitedNOde
            Integer closestUnvisitedNode = unvisited.peek();
            Integer min = dist[closestUnvisitedNode];
            for (Integer node : unvisited) {
                if (dist[node] < min) {
                    min = dist[node];
                    closestUnvisitedNode = node;
                }
            }
            unvisited.remove(closestUnvisitedNode);
            // can terminate early if the question aims for a single destination and v = the destination
            // v is not necessary a neighbor of source
            // because of this
            // if v is visited, dist[v] is the shortest distance from source to v
            // basically, the algorithm is just picking the closest unvisited node everytime, in an increasing order

            // in the first iteration
            // let's say there is a node t through which there is a shorter path to v
            // since dist[t] is not chosen here, it must be larger than dist[v], then even if there is a path from t to v, source-t-v > dist[v]

            // if v is unvisited, dist[v] is the shortest distance from source to v through a visited node

            // if the "closest" node is unreachable, terminate
            if (min == Integer.MAX_VALUE) {
                break;
            }
            // use dist[], calculate the distance from source to v's neighbor going through v
            for (Integer[] neighbor : graph.get(closestUnvisitedNode)) {
                Integer updatedDist = dist[closestUnvisitedNode] + neighbor[1];
                dist[neighbor[0]] = Math.min(updatedDist, dist[neighbor[0]]);
            }
        }
        // END Djikstra
        // now dist[] is the shortest distance from source to all other nodes

        // find max of dist[] = min time for all nodes to receive the signal from source
        Integer max = 0;
        for (Integer node = 1; node <= n; node++) {
            if (dist[node] == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(dist[node], max);
        }
        return max;
    }
}
