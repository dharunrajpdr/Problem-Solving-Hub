
class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.add(u);
        visited[u] = true;

        int distance = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int node = queue.poll();

                if (node == v) {
                    return distance;
                }

                for (int neighbor : adj.get(node)) {

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }

            distance++;
        }

        return -1;
    }
}
