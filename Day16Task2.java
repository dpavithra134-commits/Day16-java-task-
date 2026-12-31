import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        this.next = null;
    }
}

class PatientQueue {

    Node head = null;

    // Emergency Registration - Insert at Beginning
    void emergencyRegistration(int id) {

        Node newNode = new Node(id);

        newNode.next = head;
        head = newNode;

        System.out.println("Emergency Patient Registered Successfully");
    }

    // Normal Registration - Insert at End
    void normalRegistration(int id) {

        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Patient Registered Successfully");
    }

    // Patient Discharge - Delete by ID
    void discharge(int id) {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    // Search Patient with Position
    void searchPatient(int id) {

        Node temp = head;
        int position = 1;

        while (temp != null) {

            if (temp.id == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    // Display Patient Queue
    void display() {

        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Find Size
    void size() {

        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total Patients: " + count);
    }
}

public class Day16Task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientQueue queue = new PatientQueue();

        int choice, id;

        do {

            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Find Size");
            System.out.println("7. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.emergencyRegistration(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.normalRegistration(id);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.discharge(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    queue.searchPatient(id);
                    break;

                case 5:
                    queue.display();
                    break;

                case 6:
                    queue.size();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}