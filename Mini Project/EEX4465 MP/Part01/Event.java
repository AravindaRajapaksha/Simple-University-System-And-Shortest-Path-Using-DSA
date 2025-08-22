public class Event {
    String eventID;
    String type;       // class, seminar, meeting
    String location;
    int startTime;     // e.g., 900
    int endTime;       // e.g., 1100
    String priority;   // Mandatory, High-profile, Optional
    int capacity;

    public Event(String eventID, String type, String location, int startTime, int endTime, String priority, int capacity) {
        this.eventID = eventID;
        this.type = type;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
        this.capacity = capacity;
    }

    public int getPriorityValue() {
        switch (priority) {
            case "Mandatory":
                return 3;
            case "High-profile":
                return 2;
            case "Optional":
                return 1;
            default:
                return 0;
        }
    }

    @Override
    public String toString() {
        return "[" + priority + "] " + type + " (" + eventID + ") @ " + location + " " + startTime + "-" + endTime;
    }
}
