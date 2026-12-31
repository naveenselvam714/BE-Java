class Largest {
    public static void main(String[] args) {

        int a[] = {10, 25, 5, 40, 15};          // give the input 

        int max = a[0];    

        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {                         // check the conditions
                max = a[i];
            }
        }

        System.out.println("Largest element: " + max);     // print the output
    }
}