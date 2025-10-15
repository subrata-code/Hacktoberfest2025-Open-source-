import java.util.*;

class Edge implements Comparable<Edge> {
    int u, v, weight;

    Edge(int u, int v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class MinimumCostConnectCities {

    static int findParent(int[] parent, int node) {
        if (parent[node] != node)
            parent[node] = findParent(parent, parent[node]);
        return parent[node];
    }

    static void union(int[] parent, int[] rank, int u, int v) {
        int pu = findParent(parent, u);
        int pv = findParent(parent, v);

        if (pu == pv) return;

        if (rank[pu] < rank[pv])
            parent[pu] = pv;
        else if (rank[pu] > rank[pv])
            parent[pv] = pu;
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public static int minimumCost(int n, int[][] connections) {
        List<Edge> edges = new ArrayList<>();
        for (int[] conn : connections) {
            edges.add(new Edge(conn[0], conn[1], conn[2]));
        }

        Collections.sort(edges); // sort edges by weight

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        int totalCost = 0;
        int edgesUsed = 0;

        for (Edge e : edges) {
            if (findParent(parent, e.u) != findParent(parent, e.v)) {
                union(parent, rank, e.u, e.v);
                totalCost += e.weight;
                edgesUsed++;
            }
        }

        return edgesUsed == n - 1 ? totalCost : -1;
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] connections = {
            {0, 1, 1},
            {0, 2, 5},
            {1, 2, 3},
            {1, 3, 4},
            {2, 3, 2}
        };

        int result = minimumCost(n, connections);
        System.out.println("Minimum cost to connect all cities: " + result);
    }
}
