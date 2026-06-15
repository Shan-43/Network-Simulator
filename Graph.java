import java.util.*;

public class Graph {
    private Map<Router, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addRouter(Router router) {
        adjacencyList.putIfAbsent(router, new ArrayList<>());
    }

    public void addConnection(Router src, Router dest, int cost) {
        adjacencyList.get(src).add(new Edge(dest, cost));
        adjacencyList.get(dest).add(new Edge(src, cost)); // undirected
    }

    public Map<Router, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }
}

class Edge {
    Router destination;
    int cost;

    public Edge(Router destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }
}
