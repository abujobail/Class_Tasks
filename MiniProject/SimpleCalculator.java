import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int a, b;
        char op;
        
        System.out.print("Enter first number: ");
        a = input.nextInt();
        
        System.out.print("Enter second number: ");
        b = input.nextInt();
        
        System.out.print("Enter operator (+, -, *, /): ");
        op = input.next().charAt(0);
        
        if (op == '+') {
            System.out.println("Result = " + (a + b));
        }
        else if (op == '-') {
            System.out.println("Result = " + (a - b));
        }
        else if (op == '*') {
            System.out.println("Result = " + (a * b));
        }
        else if (op == '/') {
            if (b != 0)
                System.out.println("Result = " + ((double)a / b));
            else
                System.out.println("Error: Division by zero!");
        }
        else {
            System.out.println("Invalid operator!");
        }
        
        input.close();
    }
}