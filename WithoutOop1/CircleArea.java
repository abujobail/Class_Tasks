import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final double PI = 3.14;
        double radius;
        
        System.out.print("Enter radius: ");
        radius = input.nextDouble();
        
        double area = PI * radius * radius;
        
        System.out.println("Area of circle = " + area);
        
        input.close();
    }
}