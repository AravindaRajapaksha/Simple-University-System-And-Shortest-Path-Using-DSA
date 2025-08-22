// ShortestPathFinder.java
import java.util.*;

public class ShortestPathFinder {
    public static void findShortestPath(Graph graph, String start) {
        HashMap<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));
        HashSet<String> visited = new HashSet<>();

        for (String node : graph.getGraph().keySet()) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (visited.contains(current.name)) continue;
            visited.add(current.name);

            for (Edge edge : graph.getGraph().get(current.name)) {
                int newDist = distances.get(current.name) + edge.weight;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    pq.add(new Node(edge.destination, newDist));
                }
            }
        }

        System.out.println("\nShortest paths from: " + start);
        for (String key : distances.keySet()) {
            System.out.println("To " + key + " = " + distances.get(key));
        }
    }
}

class Node {
    String name;
    int distance;

    public Node(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }
}
