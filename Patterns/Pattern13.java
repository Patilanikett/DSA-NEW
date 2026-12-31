public class Pattern13 {
    void pattern(int n)
    {
        for(int x = 1; x<=n; x++){
            char currentAlphabet = 'A';
            for(int y=1; y<=x; y++){
                System.out.print(currentAlphabet);
                currentAlphabet++;
            }
            System.out.println();
        }
    }
    
     public static void main(String[] args) {
        Pattern13 p=new Pattern13();
        p.pattern(5);
    }
    
}
