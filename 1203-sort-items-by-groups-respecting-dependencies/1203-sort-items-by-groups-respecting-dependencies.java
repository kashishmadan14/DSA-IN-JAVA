import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize adjacency lists and in-degree arrays for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Populate graphs based on dependencies
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item dependency
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group dependency (only if items belong to different groups)
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Perform topological sort on both items and groups
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);

        // If either has a cycle, no valid ordering exists
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        // 5. Bucket sorted items into their respective groups
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : itemOrder) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 6. Build final answer following the sorted group order
        List<Integer> result = new ArrayList<>();
        for (int grp : groupOrder) {
            result.addAll(orderedGroups.getOrDefault(grp, new ArrayList<>()));
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == graph.size() ? order : new ArrayList<>();
    }
}
