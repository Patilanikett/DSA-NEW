public class Pattern15 {

    void pattern(int n) {

        char a = 'A';

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(a);

            }

            System.out.println();

            a++;
        }
    }

    public static void main(String[] args) {

        Pattern15 p = new Pattern15();
        p.pattern(5);
    }
}
