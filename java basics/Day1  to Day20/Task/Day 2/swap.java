
import java.util.Scanner;

class swap {

   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a,b,c;
                  // declear the value

        System.out.print("Enter first number: ");   // ternimal la input value
        a = sc.nextInt();

        System.out.print("Enter second number: ");   // ternimal la input value
        b = sc.nextInt();

     
        
       c = a;
        a = b;
        b = c;
       
       
        System.out.println("After swapping:");            //output 
        System.out.println("First number = " + a);        //output
        System.out.println("Second number = " + b);        //output

        sc.close();
    }
}
