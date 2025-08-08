package arrayApplication;
import java.util.Scanner;

class attend {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int students = 2;
        int days = 5;

        char[][] attendance = new char[students][days];

        // Taking attendance
        for (int i = 0; i < students; i++) {
            System.out.println("Enter attendance for Student " + (i + 1) + " (P=Present, A=Absent):");
            for (int j = 0; j < days; j++) {
                System.out.print("Day " + (j + 1) + ": ");
                attendance[i][j] = sc.next().toUpperCase().charAt(0);

                // Input validation
                while (attendance[i][j] != 'P' && attendance[i][j] != 'A') {
                    System.out.print("Invalid input ");
                    attendance[i][j] = sc.next().toUpperCase().charAt(0);
                }
            }
        }

        // Displaying attendance
        System.out.println("Attendance Record:");
        for (int i = 0; i < students; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            for (int j = 0; j < days; j++) {
                System.out.print(attendance[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}