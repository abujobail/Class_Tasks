import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int n;
        double sum = 0;
        
        System.out.print("How many numbers: ");
        n = input.nextInt();
        
        double[] arr = new double[n];
        
        System.out.print("Enter values: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextDouble();
            sum += arr[i];
        }
        
        double avg = sum / n;
        
        System.out.println("Average = " + avg);
        
        input.close();
    }
}
