package constructor;

class Student {
    Student() {
        System.out.println("No paramater");
    }
    Student(String name) {
        System.out.println("Name: " + name);
    }
    Student(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Constructor {
    public static void main(String[] args) {
        Student s1 = new Student();                      // Calls Constructor 1
        Student s2 = new Student("Amit");                // Calls Constructor 2
        Student s3 = new Student("Ravi", 22);            // Calls Constructor 3
    }
}
