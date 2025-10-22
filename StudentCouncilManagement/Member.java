import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private String posting;
    private List<Event> events;  // ✅ new field

    public Member(String name, String posting) {
        this.name = name;
        this.posting = posting;
        this.events = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getPosting() {
        return posting;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosting(String posting) {
        this.posting = posting;
    }

    public void addEvent(Event e) {
        events.add(e);
    }

    public void updateEvent(String oldName, String newName, String newDate, String newDesc) {
        for (Event e : events) {
            if (e.getEventName().equalsIgnoreCase(oldName)) {
                e.setEventName(newName);
                e.setDate(newDate);
                e.setDescription(newDesc);
                System.out.println("✅ Event updated successfully!");
                return;
            }
        }
        System.out.println("⚠ Event not found!");
    }

    public void deleteEvent(String eventName) {
        boolean removed = events.removeIf(e -> e.getEventName().equalsIgnoreCase(eventName));
        if (removed)
            System.out.println("✅ Event deleted successfully!");
        else
            System.out.println("⚠ Event not found!");
    }

    public void displayEvents() {
        System.out.println("Events for " + name + " (" + posting + "):");
        if (events.isEmpty()) {
            System.out.println("No events assigned yet.");
        } else {
            for (Event e : events) {
                System.out.println("- " + e);
            }
        }
    }

    @Override
    public String toString() {
        return posting + ": " + name;
    }
}
