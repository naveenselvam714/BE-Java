
import java.util.Scanner;

public class IfSt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String password = "";

            while (!password.equals("Abc")) { 
                
                System.out.println("emter your password");
                 password = sc.nextLine();   

            }

            System.out.println("You are Logged in");
    }

}
