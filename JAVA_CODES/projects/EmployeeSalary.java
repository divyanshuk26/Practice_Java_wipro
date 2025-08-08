package projects;

public class EmployeeSalary {
    private int salary;

    public void setSalary(int s) {
        salary = s;
    }

    public int getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        EmployeeSalary emp = new EmployeeSalary();
        emp.setSalary(45000);
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}
