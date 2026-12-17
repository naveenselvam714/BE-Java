class TypeCasting {
    public static void main(String[] args) {

                          // Implicit Type Casting (Widening)
        int a = 10;
        double b = a;

        System.out.println("Implicit Type Casting:");
        System.out.println("Integer value: " + a);
        System.out.println("Double value: " + b);

                        
                        // Explicit Type Casting (Narrowing)
        double x = 25.75;
        int y = (int) x;

        System.out.println("\nExplicit Type Casting:");
        System.out.println("Double value: " + x);
        System.out.println("Integer value: " + y);
    }
}