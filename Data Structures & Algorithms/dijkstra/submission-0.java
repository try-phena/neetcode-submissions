class Solution {
    public Map<Integer, Integer> shortestPath(int n, List<List<Integer>> edges, int src) {
        // Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(new int[]{e.get(1), e.get(2)});
        }

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Min-heap of {vertex, distance}, ordered by distance
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0], d = cur[1];

            if (d > dist[u]) continue; // outdated entry, skip

            for (int[] nxt : adj.get(u)) {
                int v = nxt[0], w = nxt[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        Map<Integer, Integer> res = new HashMap<>();
        for (int i = 0; i < n; i++) {
            res.put(i, dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
        }
        return res;
    }
}