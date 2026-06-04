import java.util.Scanner;

public class BonusCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int sales, attendance;
        
        System.out.print("Enter sales percentage: ");
        sales = input.nextInt();
        
        System.out.print("Enter attendance percentage: ");
        attendance = input.nextInt();
        
        int bonus;
        
        if (sales >= 95) {
            if (attendance == 100) {
                bonus = 60;
            }
            else if (attendance == 90) {
                bonus = 40;
            }
            else {
                bonus = 5;
            }
        }
        else if (sales >= 80) {
            if (attendance == 100) {
                bonus = 40;
            }
            else if (attendance == 90) {
                bonus = 20;
            }
            else {
                bonus = 5;
            }
        }
        else {
            bonus = 5;
        }
        
        System.out.println("Bonus = " + bonus + "%");
        
        input.close();
    }
}