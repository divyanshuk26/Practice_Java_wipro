package hashTree;

import java.util.*;

public class HospitalManagement {
    public static void main(String[] args) {
        TreeMap<Integer, String> appointments = new TreeMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Appointment Scheduler ---");
            System.out.println("1. Add Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Remove Appointment");
            System.out.println("4. Reschedule Appointment");
            System.out.println("5. View Next and Last Appointment");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
            case 1:
                System.out.print("Enter Appointment ID: ");
                int id = sc.nextInt();
                sc.nextLine(); 
                if (appointments.containsKey(id)) {
                    System.out.println("Appointment with this ID already exists!");
                } else {
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();
                    appointments.put(id, name);
                    System.out.println("Appointment Added.");
                }
                break;
                case 2:
                    if (appointments.isEmpty()) {
                        System.out.println("No appointments found.");
                    } else {
                        System.out.println("All Appointments (Sorted by ID):");
                        for (Map.Entry<Integer, String> entry : appointments.entrySet()) {
                            System.out.println("ID: " + entry.getKey() + " -> " + entry.getValue());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Appointment ID to remove: ");
                    int removeId = sc.nextInt();
                    if (appointments.containsKey(removeId)) {
                        appointments.remove(removeId);
                        System.out.println("Appointment Removed.");
                    } else {
                        System.out.println("Appointment ID not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Existing Appointment ID: ");
                    int oldId = sc.nextInt();
                    if (appointments.containsKey(oldId)) {
                        sc.nextLine();
                        String patient = appointments.remove(oldId);
                        System.out.print("Enter New Appointment ID: ");
                        int newId = sc.nextInt();
                        appointments.put(newId, patient);
                        System.out.println("Appointment Rescheduled.");
                    } else {
                        System.out.println("Appointment ID not found.");
                    }
                    break;

                case 5:
                    if (!appointments.isEmpty()) {
                        System.out.println("Next Appointment ID: " + appointments.firstKey());
                        System.out.println("Last Appointment ID: " + appointments.lastKey());
                    } else {
                        System.out.println("No appointments scheduled.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }
}
