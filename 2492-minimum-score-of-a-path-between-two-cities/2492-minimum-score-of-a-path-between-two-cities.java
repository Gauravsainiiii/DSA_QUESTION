import java.util.*;

class Solution {
    public int minScore(int n, int[][] roads) {
        List<int[]>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] road : roads) {
            graph[road[0]].add(new int[]{road[1], road[2]});
            graph[road[1]].add(new int[]{road[0], road[2]});
        }

        boolean[] visited = new boolean[n + 1];
        Queue<Integer> queue = new ArrayDeque<>();
        
        queue.offer(1);
        visited[1] = true;
        int minDistance = Integer.MAX_VALUE;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int[] edge : graph[curr]) {
                int neighbor = edge[0];
                int dist = edge[1];
                minDistance = Math.min(minDistance, dist);
                
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        return minDistance;
    }
}
