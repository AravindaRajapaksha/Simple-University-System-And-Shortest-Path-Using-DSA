// Main.java
public class Main {
    public static void main(String[] args) {
        MaxHeap scheduler = new MaxHeap();
        scheduler.insert(new Event("E101", "Lecture", "Room A", "09:00", "10:00", 3));
        scheduler.insert(new Event("E102", "Meeting", "Room B", "10:00", "11:00", 1));
        scheduler.insert(new Event("E103", "Seminar", "Room C", "11:00", "12:00", 2));

        System.out.println("\nAll Scheduled Events:");
        scheduler.display();

        System.out.println("\nHighest Priority Event:");
        Event next = scheduler.extractMax();
        System.out.println(next);

        RoomManager rm = new RoomManager();
        rm.addRoom("Room A");
        rm.addRoom("Room B");
        rm.reserveRoom("Room A");
        rm.displayRooms();

        Graph graph = new Graph();
        graph.addEdge("Entrance", "Library", 5);
        graph.addEdge("Library", "Cafeteria", 10);
        graph.addEdge("Cafeteria", "Room A", 3);
        ShortestPathFinder.findShortestPath(graph, "Entrance");
    }
}