import java.util.Scanner;

public class HeronsTriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double a, b, c;
        
        System.out.print("Enter three sides: ");
        a = input.nextDouble();
        b = input.nextDouble();
        c = input.nextDouble();
        
        double s = (a + b + c) / 2.0;
        
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        
        System.out.println("Area of triangle = " + area);
        
        input.close();
    }
}