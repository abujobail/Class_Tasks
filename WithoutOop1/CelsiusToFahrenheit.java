import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double celsius;
        
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();
        
        double fahrenheit = (9.0 * celsius) / 5.0 + 32;
        
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
        
        input.close();
    }
}