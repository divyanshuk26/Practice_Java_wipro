package filehandling;
import java.util.Scanner;
import java.sql.*;

public class AddPatient {
    public static void main(String[] args) {

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital1", "root", "Anshudivya@26");
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter patient name: ");
            String name = sc.nextLine();

            System.out.print("Enter patient age: ");
            int age = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter admission date (e.g. 02-August): ");
            String admissionDate = sc.nextLine();

            System.out.print("Enter doctor assigned: ");
            String doctorAssigned = sc.nextLine();

            String createTableSQL = "CREATE TABLE IF NOT EXISTS patients1 (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "name VARCHAR(100)," +
                    "age INT," +
                    "disease VARCHAR(100)," +
                    "admission_date VARCHAR(100)," +  
                    "doctor_assigned VARCHAR(100)" +
                    ")";

            Statement stmt = con.createStatement();
            stmt.executeUpdate(createTableSQL);
            System.out.println("Table 'patients' is ready");

            String insertSQL = "INSERT INTO patients1 (name, age, disease, admission_date, doctor_assigned) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(insertSQL);

            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, disease);
            pstmt.setString(4, admissionDate);
            pstmt.setString(5, doctorAssigned);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("New patient registered successfully!");
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            
        }
        
    }
}
