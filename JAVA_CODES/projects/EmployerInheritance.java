package projects;

public class EmployerInheritance {
    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends EmployerInheritance {
    void work() {
        System.out.println("Manager is managing the team");
    }
}

class Developer extends EmployerInheritance {
    void work() {
        System.out.println("Developer is writing code");
    }
}
