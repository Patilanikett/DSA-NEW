public class Pattern4 {
    public void pattern1(int n) {

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println(" ");
        }
    }
    
    public static void main(String[] args) {
        Pattern4 p = new Pattern4();
        p.pattern1(5);
    }
}
