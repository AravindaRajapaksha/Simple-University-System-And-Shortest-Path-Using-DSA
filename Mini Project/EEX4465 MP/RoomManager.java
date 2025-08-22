import java.util.HashMap;

public class RoomManager {
    private HashMap<String, Room> rooms;

    public RoomManager() {
        rooms = new HashMap<>();
    }

    public void addRoom(String name) {
        rooms.put(name, new Room(name));
    }

    public boolean isAvailable(String name) {
        Room room = rooms.get(name);
        return room != null && room.isAvailable();
    }

    public void reserveRoom(String name) {
        Room room = rooms.get(name);
        if (room != null) room.reserve();
    }

    public void releaseRoom(String name) {
        Room room = rooms.get(name);
        if (room != null) room.release();
    }

    public void displayRooms() {
        for (Room r : rooms.values()) {
            System.out.println(r);
        }
    }
}
