import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("How many numbers: ");
        n = input.nextInt();
        
        int[] arr = new int[n];
        
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        
        System.out.print("Reversed series: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        
        System.out.println();
        
        input.close();
    }
}