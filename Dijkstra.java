import java.util.*;

public class Dijkstra {
    public static Map<Router, Integer> shortestPath(Graph graph, Router source) {
        Map<Router, Integer> distances = new HashMap<>();
        PriorityQueue<Router> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (Router router : graph.getAdjacencyList().keySet()) {
            distances.put(router, Integer.MAX_VALUE);
        }
        distances.put(source, 0);
        pq.add(source);

        while (!pq.isEmpty()) {
            Router current = pq.poll();
            for (Edge edge : graph.getAdjacencyList().get(current)) {
                int newDist = distances.get(current) + edge.cost;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    pq.add(edge.destination);
                }
            }
        }
        return distances;
    }
}
