import java.util.Scanner;

public class largno {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c, d, largest;
      
       System.out.print("Enter first number: ");   // input terminal          
        a = sc.nextInt();
        
        System.out.print("Enter Second number: "); // input terminal
        b = sc.nextInt();
        
        System.out.print("Enter third number: ");   // input terminal
        c = sc.nextInt();

        System.out.print("Enter four number: ");   // input terminal
        d = sc.nextInt();

        largest = a;

        if (b > largest)      // concept
            largest = b;

        if (c > largest)
            largest = c;

        if (d > largest)
            largest = d;

        System.out.println("Largest number is: " + largest);

        sc.close();
    }
}