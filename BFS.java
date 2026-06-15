import java.util.*;

public class BFS {
    public static void traverse(Graph graph, Router start) {
        Set<Router> visited = new HashSet<>();
        Queue<Router> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Router current = queue.poll();
            System.out.print(current + " ");
            for (Edge edge : graph.getAdjacencyList().get(current)) {
                if (!visited.contains(edge.destination)) {
                    visited.add(edge.destination);
                    queue.add(edge.destination);
                }
            }
        }
    }
}
class DFS {
    public static void traverse(Graph graph, Router start, Set<Router> visited) {
        visited.add(start);
        System.out.print(start + " ");
        for (Edge edge : graph.getAdjacencyList().get(start)) {
            if (!visited.contains(edge.destination)) {
                traverse(graph, edge.destination, visited);
            }
        }
    }
}