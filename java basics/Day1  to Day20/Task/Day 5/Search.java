class Search {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};     // give the input

        int search = 30;
        boolean found = false;           // condition check 

        for (int i = 0; i < a.length; i++) {
            if (a[i] == search) {                 // condition check 
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Element Found"); 
        } else {
            System.out.println("Element Not Found");
        }
    }
}