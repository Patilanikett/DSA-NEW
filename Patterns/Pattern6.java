public class Pattern6 {
    public void pattern1(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print(j);
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        Pattern6 p = new Pattern6();
        p.pattern1(5);
    }
}
