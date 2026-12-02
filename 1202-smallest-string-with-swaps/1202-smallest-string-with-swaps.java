class Solution {
    int n;
    String s;
    List<Character> alpha;
    List<Integer> ind;

    public void bfs(int src, boolean[] vis, List<Integer>[] adjList) {
        alpha = new ArrayList<>();
        ind = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(src);
        vis[src] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            ind.add(node);
            alpha.add(s.charAt(node));
            for (int neigh : adjList[node]) {
                if (!vis[neigh]) {
                    q.offer(neigh);
                    vis[neigh] = true;
                }
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        this.n = s.length();
        this.s = s;
        List<Integer>[] adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }
        for (int i = 0; i < pairs.size(); i++) {
            int u = pairs.get(i).get(0);
            int v = pairs.get(i).get(1);

            adjList[u].add(v);
            adjList[v].add(u);
        }

        boolean[] vis = new boolean[n];

        char[] ans = new char[n];

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                bfs(i, vis, adjList);
                Collections.sort(alpha);
                Collections.sort(ind);

                for (int j = 0; j < ind.size(); j++) {
                    ans[ind.get(j)] = alpha.get(j);
                }
            }
        }

        return new String(ans);
    }
}