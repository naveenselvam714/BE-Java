
public class arrayde {

    public static void main(String[] args) {

        String finger[][] = new String[2][2];

        finger[0][0] = "Naveen";
                finger[0][1] = "Selvam";
                finger[1][0] = "fine";
                finger[1][1] = "ok";
        (int i =   0;i< finger.length; i++) 
      {
            for (int j = 0; j < finger.length; j++) {
                System.out.print(finger[i][j] + " ");

            }               

            System.out.println();

        }

    }
}
