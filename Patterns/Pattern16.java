
public class Pattern16 {

    void pattern(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            char a = 'A';

            for (int j = 1; j <= i; j++) {
                System.out.print(a);
                a++;
            }

            a = (char) (a - 2);

            for (int j = 1; j < i; j++) {
                System.out.print(a);
                a--;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Pattern16 p = new Pattern16();
        p.pattern(5);
    }
}
