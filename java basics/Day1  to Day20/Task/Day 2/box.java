
import java.util.Scanner;

class box{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);         // Get input in terminal
      
        int length, breadth, area, perimeter;        // declearation the   

        System.out.print("Enter length: ");
        length = sc.nextInt();                         // get input data

        System.out.print("Enter breadth: ");
        breadth = sc.nextInt();                                  // get input data

        
        area = length * breadth;                                      // Calculate area
        
        perimeter = 2 * (length + breadth);                              // Calculate perimeter

        System.out.println("Area of Rectangle = " + area);                      // output 
        System.out.println("Perimeter of Rectangle = " + perimeter);            // output

        sc.close();
    }
}
