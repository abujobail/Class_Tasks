import java.util.Scanner;

public class BallVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final double PI = 3.14;
        double radius;
        
        System.out.print("Enter radius: ");
        radius = input.nextDouble();
        
        double volume = (4.0 / 3.0) * PI * radius * radius * radius;
        
        System.out.println("Volume of ball = " + volume);
        
        input.close();
    }
}