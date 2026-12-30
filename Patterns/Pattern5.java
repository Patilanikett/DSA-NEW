public class Pattern5 {
    public void pattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }

    }

    public static void main(String[] args) {
        Pattern5 t = new Pattern5();
        t.pattern(5);

    }
}