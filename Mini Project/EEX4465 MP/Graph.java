import java.util.*;

public class Graph {
    private HashMap<String, List<Edge>> adjacencyList = new HashMap<>();

    public void addEdge(String from, String to, int weight) {
        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());
        adjacencyList.get(from).add(new Edge(to, weight));
        adjacencyList.get(to).add(new Edge(from, weight)); // if undirected
    }

    public HashMap<String, List<Edge>> getGraph() {
        return adjacencyList;
    }
}

class Edge {
    String destination;
    int weight;

    public Edge(String dest, int weight) {
        this.destination = dest;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return " -> " + destination + "(" + weight + ")";
    }
}
