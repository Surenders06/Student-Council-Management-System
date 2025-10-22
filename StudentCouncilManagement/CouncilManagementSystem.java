import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CouncilManagementSystem {
    private List<Council> councils;
    private Scanner sc;

    public CouncilManagementSystem() {
        councils = new ArrayList<>();
        sc = new Scanner(System.in);
        seedData();
    }

    private void seedData() {
        Council itCouncil = new Council("IT DEPARTMENT COUNCIL");
        itCouncil.addMember("Rahul", "President");
        itCouncil.addMember("Priya", "Secretary");

        Council dionsCrew = new Council("DIONS CREW");
        dionsCrew.addMember("Arjun", "Club Co-ordinator");

        Council campusLife = new Council("CAMPUS LIFE");
        campusLife.addMember("Meera", "President");

        councils.add(itCouncil);
        councils.add(dionsCrew);
        councils.add(campusLife);
    }

    private Council findCouncil(String name) {
        for (Council c : councils) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        return null;
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n===== Student Council Management System =====");
            System.out.println("1. Display Members of a Council");
            System.out.println("2. Add Member to a Council");
            System.out.println("3. Update Member in a Council");
            System.out.println("4. Delete Member from a Council");
            System.out.println("5. Display All Councils");
            System.out.println("6. Manage Member Events");  // ✅ New option
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> displayCouncilMembers();
                case 2 -> addMember();
                case 3 -> updateMember();
                case 4 -> deleteMember();
                case 5 -> displayAllCouncils();
                case 6 -> manageMemberEvents();  // ✅ New function
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);
    }

    private void displayCouncilMembers() {
        System.out.print("Enter Council Name: ");
        String councilName = sc.nextLine();
        Council council = findCouncil(councilName);
        if (council != null) council.displayMembers();
        else System.out.println("⚠ Council not found!");
    }

    private void addMember() {
        System.out.print("Enter Council Name: ");
        String councilName = sc.nextLine();
        Council council = findCouncil(councilName);
        if (council != null) {
            System.out.print("Enter Member Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Posting: ");
            String posting = sc.nextLine();
            council.addMember(name, posting);
            System.out.println("✅ Member added successfully!");
        } else System.out.println("⚠ Council not found!");
    }

    private void updateMember() {
        System.out.print("Enter Council Name: ");
        String councilName = sc.nextLine();
        Council council = findCouncil(councilName);
        if (council != null) {
            System.out.print("Enter Old Member Name: ");
            String oldName = sc.nextLine();
            System.out.print("Enter New Member Name: ");
            String newName = sc.nextLine();
            System.out.print("Enter New Posting: ");
            String newPosting = sc.nextLine();
            council.updateMember(oldName, newName, newPosting);
        } else System.out.println("⚠ Council not found!");
    }

    private void deleteMember() {
        System.out.print("Enter Council Name: ");
        String councilName = sc.nextLine();
        Council council = findCouncil(councilName);
        if (council != null) {
            System.out.print("Enter Member Name to Delete: ");
            String name = sc.nextLine();
            council.deleteMember(name);
        } else System.out.println("⚠ Council not found!");
    }

    private void displayAllCouncils() {
        for (Council c : councils) c.displayMembers();
    }

    // ✅ NEW: Manage events for a specific member
    private void manageMemberEvents() {
        System.out.print("Enter Council Name: ");
        String councilName = sc.nextLine();
        Council council = findCouncil(councilName);
        if (council == null) {
            System.out.println("⚠ Council not found!");
            return;
        }

        System.out.print("Enter Member Name: ");
        String memberName = sc.nextLine();
        Member member = council.findMember(memberName);
        if (member == null) {
            System.out.println("⚠ Member not found!");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- Manage Events for " + member.getName() + " ---");
            System.out.println("1. Add Event");
            System.out.println("2. Update Event");
            System.out.println("3. Delete Event");
            System.out.println("4. Display Events");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Event Name: ");
                    String eName = sc.nextLine();
                    System.out.print("Enter Date: ");
                    String eDate = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String eDesc = sc.nextLine();
                    member.addEvent(new Event(eName, eDate, eDesc));
                    System.out.println("✅ Event added!");
                }
                case 2 -> {
                    System.out.print("Enter Old Event Name: ");
                    String oldName = sc.nextLine();
                    System.out.print("Enter New Event Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Date: ");
                    String newDate = sc.nextLine();
                    System.out.print("Enter New Description: ");
                    String newDesc = sc.nextLine();
                    member.updateEvent(oldName, newName, newDate, newDesc);
                }
                case 3 -> {
                    System.out.print("Enter Event Name to Delete: ");
                    String delName = sc.nextLine();
                    member.deleteEvent(delName);
                }
                case 4 -> member.displayEvents();
                case 0 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        new CouncilManagementSystem().menu();
    }
}
