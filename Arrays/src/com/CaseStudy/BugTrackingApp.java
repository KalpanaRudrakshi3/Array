package com.CaseStudy;
import java.util.ArrayList;
import java.util.Scanner;

// Bug class
class Bug {

    private int bugId;
    private String bugName;
    private String priority;

    // Constructor
    Bug(int bugId, String bugName, String priority) {
        this.bugId = bugId;
        this.bugName = bugName;
        this.priority = priority;
    }

    // Getter methods
    public int getBugId() {
        return bugId;
    }

    public String getBugName() {
        return bugName;
    }

    public String getPriority() {
        return priority;
    }

    // Setter method
    public void setPriority(String priority) {
        this.priority = priority;
    }

    // Display bug details
    public void displayBug() {
        System.out.println("Bug ID: " + bugId);
        System.out.println("Bug Name: " + bugName);
        System.out.println("Priority: " + priority);
        System.out.println("----------------------");
    }
}

// Main class
public class BugTrackingApp {

    static ArrayList<Bug> bugs = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Bug
    static void addBug() {

        System.out.print("Enter Bug ID: ");
        int id = Integer.parseInt(sc.nextLine());

        // Duplicate validation
        for (Bug b : bugs) {

            if (b.getBugId() == id) {
                System.out.println("Bug ID already exists!");
                return;
            }
        }

        System.out.print("Enter Bug Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Priority: ");
        String priority = sc.nextLine();

        Bug b = new Bug(id, name, priority);

        bugs.add(b);

        System.out.println("Bug Added Successfully!");
    }

    // Display Bugs
    static void displayBugs() {

        if (bugs.isEmpty()) {
            System.out.println("No Bugs Available");
            return;
        }

        for (Bug b : bugs) {
            b.displayBug();
        }
    }

    // Remove Bug
    static void removeBug() {

        System.out.print("Enter Bug ID to Remove: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Bug b : bugs) {

            if (b.getBugId() == id) {

                bugs.remove(b);

                System.out.println("Bug Removed Successfully!");
                return;
            }
        }

        System.out.println("Bug ID Not Found");
    }

    // Update Priority
    static void updatePriority() {

        System.out.print("Enter Bug ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Bug b : bugs) {

            if (b.getBugId() == id) {

                System.out.print("Enter New Priority: ");
                String priority = sc.nextLine();

                b.setPriority(priority);

                System.out.println("Priority Updated Successfully!");
                return;
            }
        }

        System.out.println("Bug ID Not Found");
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== BUG TRACKING APP =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Display Bugs");
            System.out.println("3. Remove Bug");
            System.out.println("4. Update Priority");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addBug();
                    break;

                case 2:
                    displayBugs();
                    break;

                case 3:
                    removeBug();
                    break;

                case 4:
                    updatePriority();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
