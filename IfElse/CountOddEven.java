import java.util.Scanner;

public class CountOddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("How many numbers: ");
        n = input.nextInt();
        
        int[] arr = new int[n];
        
        int evenCount = 0, oddCount = 0;
        
        System.out.print("Enter numbers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
            
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        
        System.out.println("Even numbers = " + evenCount);
        System.out.println("Odd numbers = " + oddCount);
        
        input.close();
    }
}