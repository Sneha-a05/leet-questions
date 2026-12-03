
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupGraph[i] = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        // Topological sort groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (itemOrder.size() != n || groupOrder.size() != m)
            return new int[0];

        // Store items group-wise
        List<Integer>[] orderedGroups = new ArrayList[m];

        for (int i = 0; i < m; i++)
            orderedGroups[i] = new ArrayList<>();

        for (int item : itemOrder) {
            orderedGroups[group[item]].add(item);
        }

        // Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : orderedGroups[g]) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
        List<Integer>[] graph, int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return order;
    }
}