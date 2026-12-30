public class Pattern1 {
    public void pattern1(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        Pattern1 p = new Pattern1();
        p.pattern1(5);
    }
}
