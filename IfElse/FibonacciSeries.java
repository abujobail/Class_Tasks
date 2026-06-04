
public class FibonacciSeries {
    public static void main(String[] args) {
        
        int n = 12;
        int first = 0, second = 1, next;
        
        System.out.print(first + ", " + second);
        
        for (int i = 3; i <= n; i++) {
            next = first + second;
            System.out.print(", " + next);
            
            first = second;
            second = next;
        }
        
        System.out.println();
    }
}