import java.util.ArrayList;
import java.util.Scanner;

class Member {
    int id;
    String name;
    int age;
    int attendance;
    boolean paymentStatus;

    Member(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.attendance = 0;
        this.paymentStatus = false;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Attendance: " + attendance);
        System.out.println("Payment: " +
                (paymentStatus ? "Paid" : "Pending"));
        System.out.println("--------------------");
    }
}

public class GymManagementSystem {

    static ArrayList<Member> members = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static Member findMember(int id) {
        for (Member m : members) {
            if (m.id == id) {
                return m;
            }
        }
        return null;
    }

    static void addMember() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (findMember(id) != null) {
            System.out.println("Member ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        members.add(new Member(id, name, age));
        System.out.println("Member added successfully!");
    }

    static void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member m : members) {
            m.display();
        }
    }

    static void markAttendance() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        Member m = findMember(id);

        if (m != null) {
            m.attendance++;
            System.out.println("Attendance marked!");
        } else {
            System.out.println("Member not found!");
        }
    }

    static void recordPayment() {
        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        Member m = findMember(id);

        if (m != null) {
            m.paymentStatus = true;
            System.out.println("Payment recorded!");
        } else {
            System.out.println("Member not found!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Mark Attendance");
            System.out.println("4. Record Payment");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addMember();
                    break;

                case 2:
                    viewMembers();
                    break;

                case 3:
                    markAttendance();
                    break;

                case 4:
                    recordPayment();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
