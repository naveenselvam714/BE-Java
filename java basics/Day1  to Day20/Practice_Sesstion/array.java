
public class array {

    public static void main(String[] args) {

      String finger[][] = new String[3][3];

       // finger[0][0] = "Naveen";
        // finger[0][1] = "Selvam";
        // finger[0][2] = "fine";
        // finger[1][0] = "ok";
        // finger[1][1] = "kcdc";
        // finger[1][2] = "file";
        // finger[2][0] = "alt";
        // finger[2][1] = "enter";
        // finger[2][2] = "space";

        for (int i = 0; i < finger.length; i++) 
        {
            for (int j = 0; j < finger.length; j++) 
            {
                System.out.println(finger[i][j]);

            }

        }

    }
}
