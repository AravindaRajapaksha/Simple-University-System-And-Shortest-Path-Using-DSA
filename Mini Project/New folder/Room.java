// Room.java
public class Room {
    String name;
    boolean available;

    public Room(String name) {
        this.name = name;
        this.available = true;
    }

    public void reserve() {
        this.available = false;
    }

    public void release() {
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return name + " (Available: " + available + ")";
    }
}
