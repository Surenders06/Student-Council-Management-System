import java.util.ArrayList;
import java.util.List;

public class Council {
    private String name;
    private List<Member> members;

    public Council(String name) {
        this.name = name;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void addMember(String name, String posting) {
        members.add(new Member(name, posting));
    }

    public Member findMember(String name) {
        for (Member m : members) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public void updateMember(String oldName, String newName, String newPosting) {
        for (Member m : members) {
            if (m.getName().equalsIgnoreCase(oldName)) {
                m.setName(newName);
                m.setPosting(newPosting);
                System.out.println("✅ Member updated successfully!");
                return;
            }
        }
        System.out.println("⚠ Member not found!");
    }

    public void deleteMember(String name) {
        members.removeIf(m -> m.getName().equalsIgnoreCase(name));
        System.out.println("✅ Member deleted successfully!");
    }

    public void displayMembers() {
        System.out.println("\nCouncil: " + name);
        if (members.isEmpty()) {
            System.out.println("No members added yet.");
        } else {
            for (Member m : members) {
                System.out.println(m);
            }
        }
    }
}
