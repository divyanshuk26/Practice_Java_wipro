package Lambda;

interface Operation {
    double calculate(double a, double b);
}
public class LambdaFunctions2 {
    public static void main(String[] args) {
      
        Operation add = (a, b) -> a + b;
        Operation multiply = (a, b) -> a * b;
        Operation divide = (a, b) -> a / b;

        double x = 12, y = 4;

        System.out.println("Addition: " + add.calculate(x, y));
        System.out.println("Multiplication: " + multiply.calculate(x, y));
        System.out.println("Division: " + divide.calculate(x, y));
    }
}
