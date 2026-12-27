class Solution {
    public boolean[] findAnswer(int n, int[][] edges) {

        List<List<int[]>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            list.get(u).add(new int[]{v, w});
            list.get(v).add(new int[]{u, w});
        }
        long[] distFromStart = dijkstra(0, n, list);
        long[] distFromEnd = dijkstra(n - 1, n, list);

        boolean[] answer = new boolean[edges.length];

        long shortest = distFromStart[n - 1];

        if (shortest == Long.MAX_VALUE) {
            return answer;
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            if (distFromStart[u] != Long.MAX_VALUE &&
                distFromEnd[v] != Long.MAX_VALUE &&
                distFromStart[u] + w + distFromEnd[v] == shortest) {

                answer[i] = true;

            } else if (
                distFromStart[v] != Long.MAX_VALUE &&
                distFromEnd[u] != Long.MAX_VALUE &&
                distFromStart[v] + w + distFromEnd[u] == shortest
            ) {

                answer[i] = true;
            }
        }

        return answer;
    }

    private long[] dijkstra(
        int source,
        int n,
        List<List<int[]>> list
    ) {

        long[] dist = new long[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<Pair> queue =
            new PriorityQueue<>((a, b) -> Long.compare(a.cost, b.cost));

        dist[source] = 0;

        queue.offer(new Pair(source, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            int node = pair.node;
            long cost = pair.cost;

            if (cost > dist[node]) continue;

            for (int[] next : list.get(node)) {

                int curr = next[0];
                long newCost = cost + next[1];

                if (newCost < dist[curr]) {

                    dist[curr] = newCost;

                    queue.offer(new Pair(curr, newCost));
                }
            }
        }

        return dist;
    } 
    class Pair {
        int node;
        long cost;

        Pair(int node, long cost) {
            this.node = node;
            this.cost = cost;
        }
    }

}
