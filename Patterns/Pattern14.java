
public class Pattern14 {

    void pattern(int n) {

        for (int x = n; x >= 1; x--) {

            char a = 'A';

            for (int y = x; y >= 1; y--) {

                System.out.print(a);
                a++;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Pattern14 p = new Pattern14();
        p.pattern(5);
    }
}
