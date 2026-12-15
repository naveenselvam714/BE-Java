import java.util.Scanner;

public class Calculate {
    public static void main(String[] args) {
  
        Scanner sc = new Scanner(System.in);            // input ku using words.

        
        System.out.println("1. Addition");                // menu headings 
        System.out.println("2. Subtraction");        
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();                   // choice sa declear pani iruku
                                                         
        System.out.print("Enter first number: ");            
        int a = sc.nextInt();
                                                        // input get in terminal
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        switch (choice) {                         // choice intailizaitons

            case 1:
                System.out.println("Addition = " + (a + b));
                break;

            case 2:
                System.out.println("Subtraction = " + (a - b));
                break;

            case 3:
                System.out.println("Multiplication = " + (a * b));
                break;

            case 4:
                if (b != 0) {
                    System.out.println("Division = " + (a / (double)b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}