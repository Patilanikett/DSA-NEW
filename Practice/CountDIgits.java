

class CountDigits {
   
    public int countDigits(int n) {
 
        long num = Math.abs((long) n);

        if (num == 0) {
            return 1;
        }

        int count = 0;
 
        while (num > 0) {
           
            num /= 10;

            count++;
        }

        return count;
    }



    public static void main(String[] args) {
        int n = -980;

        CountDigits obj = new CountDigits();
        System.out.println(obj.countDigits(n));
    }

    
}
