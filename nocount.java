public class nocount {
    public static void main(String[] args) {
        int num = 4565543;
        int count = 0;
        while (num > 0 ) {
            int rem = num%10;
            if (rem == 5) {
                count++;
            }
            num /= 10;
        }
        System.out.println("Count of 5s: " + count);
    }
}