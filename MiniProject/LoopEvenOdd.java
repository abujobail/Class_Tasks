
public class LoopEvenOdd {
    public static void main(String[] args) {
        
     
        System.out.println("FOR LOOP");
        
        int sum = 0;
        
       
        System.out.print("Even: ");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println("\nEven sum = " + sum);
        
        sum = 0;
        
       
        System.out.print("Odd: ");
        for (int i = 1; i <= 19; i += 2) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println("\nOdd sum = " + sum);
        
        
        System.out.println("\nWHILE LOOP");
        
        int i = 2;
        sum = 0;
        
        System.out.print("Even: ");
        while (i <= 20) {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        }
        System.out.println("\nEven sum = " + sum);
        
        i = 1;
        sum = 0;
        
        System.out.print("Odd: ");
        while (i <= 19) {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        }
        System.out.println("\nOdd sum = " + sum);
        
        // DO WHILE LOOP
        System.out.println("\nDO WHILE LOOP");
        
        i = 2;
        sum = 0;
        
        System.out.print("Even: ");
        do {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        } while (i <= 20);
        
        System.out.println("\nEven sum = " + sum);
        
        i = 1;
        sum = 0;
        
        System.out.print("Odd: ");
        do {
            System.out.print(i + " ");
            sum += i;
            i += 2;
        } while (i <= 19);
        
        System.out.println("\nOdd sum = " + sum);
    }
}