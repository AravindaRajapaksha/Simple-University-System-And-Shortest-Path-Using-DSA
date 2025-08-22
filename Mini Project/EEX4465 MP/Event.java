public class Event implements Comparable<Event> {
    String eventId;
    String type;
    String location;
    String startTime;
    String endTime;
    int priority; // 3 = Mandatory, 2 = High-profile, 1 = Optional

    public Event(String eventId, String type, String location, String startTime, String endTime, int priority) {
        this.eventId = eventId;
        this.type = type;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return eventId + " | " + type + " | Priority: " + priority + " | " + location + " (" + startTime + "-" + endTime + ")";
    }
}
