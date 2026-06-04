import java.util.Scanner;

public class MedalChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double cgpa;
        int completedSemester;
        
        System.out.print("Enter CGPA: ");
        cgpa = input.nextDouble();
        
        System.out.print("Completed semester? (1 = yes, 0 = no): ");
        completedSemester = input.nextInt();
        
        if (completedSemester == 1) {
            if (cgpa >= 3.5) {
                System.out.println("You got MEDAL 🎉");
            }
            else {
                System.out.println("No medal (CGPA low)");
            }
        }
        else {
            System.out.println("No medal (semester not completed)");
        }
        
        input.close();
    }
}