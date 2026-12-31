
public class Pattern17 {

    void pattern(int n) {

        for (int i = 1; i <= n; i++) {

            char a = (char) ('A' + n - i);

            for (int j = 1; j <= i; j++) {

                System.out.print(a + " ");
                a++;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Pattern17 p = new Pattern17();
        p.pattern(5);
    }
}
