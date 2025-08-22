public class Main {
    public static void main(String[] args) {

        // ===============================
        // 1. Event Scheduling with Max Heap
        // ===============================
        System.out.println("\n=== Event Scheduling ===");

        MaxHeap eventHeap = new MaxHeap(10);

        eventHeap.insert(new Event("E01", "Lecture", "Room A", 900, 1030, "Mandatory", 50));
        eventHeap.insert(new Event("E02", "Seminar", "Room B", 930, 1100, "High-profile", 30));
        eventHeap.insert(new Event("E03", "Meeting", "Room C", 1100, 1200, "Optional", 10));

        System.out.println("Events in Heap (by priority):");
        eventHeap.printHeap();

        System.out.println("\nTop priority event:");
        Event top = eventHeap.extractMax();
        System.out.println(top);

        // ===============================
        // 2. Room Management with Custom Hash Table
        // ===============================
        System.out.println("\n=== Room Tracking ===");

        RoomManager roomManager = new RoomManager(5);

        roomManager.addRoom(new Room("Room A", 50));
        roomManager.addRoom(new Room("Room B", 40));
        roomManager.addRoom(new Room("Room C", 20));

        System.out.println("All Rooms:");
        roomManager.printRooms();

        Room assignedRoom = roomManager.findAvailableRoom(35);
        if (assignedRoom != null) {
            System.out.println("\nAssigning: " + assignedRoom.roomID);
            assignedRoom.reserve();
        }

        System.out.println("\nUpdated Room List:");
        roomManager.printRooms();

        // ===============================
        // 3. University Map with Graph and Dijkstra
        // ===============================
        System.out.println("\n=== University Map Routing ===");

        Graph campusGraph = new Graph();

        campusGraph.addEdge("Library", "Lecture Hall", 5);
        campusGraph.addEdge("Library", "Cafeteria", 3);
        campusGraph.addEdge("Cafeteria", "Admin", 4);
        campusGraph.addEdge("Admin", "Lab A", 6);
        campusGraph.addEdge("Lecture Hall", "Lab A", 2);

        campusGraph.printGraph();

        System.out.println("\nFinding shortest path from Library to Lab A:");
        ShortestPathFinder.dijkstra(campusGraph, "Library", "Lab A");
    }
}
