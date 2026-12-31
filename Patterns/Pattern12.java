public class Pattern12 {
    void pattern(int n) {
        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {

                System.out.print(count);
                count++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Pattern12 p = new Pattern12();
        p.pattern(5);
    }

}