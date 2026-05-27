import java.util.*;

public class Graph {
    public Map<Integer, List<Integer>> adjList = new HashMap<>();

    public void addEdge(int u, int v) {
        adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(u); // For Undirected Graph
    }

    public List<Integer> bfs(int startNode, Map<Integer, List<Integer>> adjList) {
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        List<Integer> path = new ArrayList<>();

        q.add(startNode);
        visited.add(startNode);

        while (!q.isEmpty()) {
            int currnode = q.poll();
            path.add(currnode);
            System.out.printf("Current node : %d%n", startNode);
            for(int neighbor : adjList.getOrDefault(currnode, new ArrayList<>())) {
                if(!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    q.add(neighbor);
                }
            }
        }
        return  path;
    }

    public static void main(String[] args) {
        Graph myGraph = new Graph();

        // Input: Adding edges (u, v)
        // Creating a triangle with a tail (1-2, 2-3, 3-1, 3-4)
        myGraph.addEdge(1, 2);
        myGraph.addEdge(2, 3);
        myGraph.addEdge(3, 1);
        myGraph.addEdge(3, 4);

        System.out.println("Graph input completed successfully.");
        System.out.println(myGraph.adjList);
        System.out.println("Path of the graph");
        System.out.println(myGraph.bfs(1, myGraph.adjList));

        // Now you can call myGraph.bfs(1) or myGraph.dfs(1)
        // using the methods we wrote earlier!
    }
}

