import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int n;
        boolean isPrime = true;
        
        System.out.print("Enter a number: ");
        n = input.nextInt();
        
        if (n <= 1) {
            isPrime = false;
        }
        else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        
        if (isPrime) {
            System.out.println(n + " is a Prime number");
        }
        else {
            System.out.println(n + " is NOT a Prime number");
        }
        
        input.close();
    }
}