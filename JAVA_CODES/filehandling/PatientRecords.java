package filehandling;
import java.io.*;
import java.util.Scanner;

public class PatientRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = "patients.txt";
        int choice;

        do {
            System.out.println("\nPatient Records Management System");
            System.out.println("1. Add New Patient");
            System.out.println("2. Show All Patients");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true));

                        System.out.print("Enter Patient ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine(); 

                        writer.write(id + " " + name + " " + disease + " " + age);
                        writer.newLine();
                        writer.close();

                        System.out.println("Patient record saved.");
                    } catch (IOException e) {
                        System.out.println("Error writing to file.");
                    }
                    break;

                case 2:
                    try {
                        BufferedReader reader = new BufferedReader(new FileReader(filename));
                        String line;
                        System.out.println("\nPatient Records:");
                        while ((line = reader.readLine()) != null) {
                            String[] data = line.split(",");
                            System.out.println("ID: " + data[0] + ", Name: " + data[1] + ", Disease: " + data[2] + ", Age: " + data[3]);
                        }
                        reader.close();
                    } catch (IOException e) {
                        System.out.println("Error reading file.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
