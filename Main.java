import java.util.*;
public class Main {
    public static void main(String[] args) {
        Graph network = new Graph();

        Router A = new Router("A");
        Router B = new Router("B");
        Router C = new Router("C");
        Router D = new Router("D");

        network.addRouter(A);
        network.addRouter(B);
        network.addRouter(C);
        network.addRouter(D);

        network.addConnection(A, B, 4);
        network.addConnection(A, C, 2);
        network.addConnection(B, C, 5);
        network.addConnection(B, D, 10);
        network.addConnection(C, D, 3);

        System.out.println("BFS Traversal:");
        BFS.traverse(network, A);

        System.out.println("\nDFS Traversal:");
        DFS.traverse(network, A, new HashSet<>());

        System.out.println("\nShortest Paths from A:");
        var distances = Dijkstra.shortestPath(network, A);
        distances.forEach((router, dist) -> System.out.println(router + " -> " + dist));
    }
}
