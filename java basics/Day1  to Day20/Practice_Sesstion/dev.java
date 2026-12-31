
class ktm {

    int a;
    int b;

    ktm(int con, int flt) {

        this.a = con;
        this.b = flt;

    }

    String three(String vechile) {

        return vechile;

    }

}

public class dev {

    public static void main(String[] args) {

        ktm swift = new ktm(2, 3);

        String basic = swift.three("car");

        System.out.println(basic);


        System.out.println(swift.a);
        System.out.println(swift.b);
    }
}
