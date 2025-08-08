package projects;

public class PulicEmployee {
    public static void main(String[] args) {
        secured emp1 = new secured();
        emp1.setSalary(60000);
        System.out.println("Employee Salary: " + emp1.getSalary());
    }
}

