
public class mthd {

    int str(int x) {

        return 5 + x;
    }

    public static void main(String[] args) {
        mthd vjs = new mthd();

        System.out.println(vjs.str(5));
        System.out.println(vjs.str(4));
        System.out.println(vjs.str(3));
        System.out.println(vjs.str(2));

    }

}
