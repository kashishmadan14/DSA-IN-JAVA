import java.util.*;

class Solution {
    private Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private List<int[]> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // 1. Build graph and count in/out degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // 2. Find valid start node (outDegree - inDegree == 1)
        int startNode = pairs[0][0];
        for (int node : adj.keySet()) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        // 3. Traverse edges with post-order DFS
        dfs(startNode);

        // 4. Reverse collected edges into the final 2D array
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i] = path.get(pairs.length - 1 - i);
        }

        return result;
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pop();
            dfs(v);
            path.add(new int[]{u, v});
        }
    }
}
