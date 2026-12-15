
import java.util.Scanner;

public class grade{
    public static void main(String[] args) {
        
        Scanner sc =new Scanner (System.in);   // ternminal input
 
        int mark;              // store value
 
        System.out.print("enter your mark :");    // value assign
        mark =sc.nextInt();

        if(mark >= 90)
        {
               System.out.print("grade A ");
        }
        else if(mark >= 80)
        {
                System.out.print("grade B");
        }
        else if(mark >= 70)
        {
                System.out.print("grade C");
        }
        else if(mark >= 60)
        {
                System.out.print("grade D");
        }
        else if(mark >= 50)
        {
                System.out.print("grade E");
        }
         else if(mark >= 40)
        {
                System.out.print("Pass");
        }
        else 
        {
                System.out.print("Fail");
        }
        sc.close();





    }
}