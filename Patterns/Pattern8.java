class Pattern8 {
    public void pattern8(int n) {
        for(int i=n;i>=1;i--)
        {
            for(int j=0;j<=n-i;j++)
            {
                System.out.print(" ");
            }

            for(int j=1;j<=2 * i - 1;j++)
            {
                    System.out.print("*");
            }
             System.out.println("");

        }


    }

    public static void main(String[] args) {
        Pattern8 p=new Pattern8();
        p.pattern8(5);
    }
}