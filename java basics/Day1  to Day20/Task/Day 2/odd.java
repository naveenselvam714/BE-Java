import java.util.Scanner;

public class odd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();                     // ternimal la input value

        if (num % 2 == 0) {                           // input number divided by 2  
            System.out.println(num + " is an Even number");   // declear the value then add even number
        } else {
            System.out.println(num + " is an Odd number");     // declear the value then add odd number
        } 

        sc.close();
    }
}