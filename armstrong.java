
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        boolean ans = isArmstrong(n);
        System.out.println(ans);

        for(int i = 100; i < 1000 ; i++) {
            if(isArmstrong(i)) {
                System.out.println(i);
            }
            
        }
    }
    static boolean isArmstrong(int n) {
        int number = n;
        int sum = 0;
        while(n>0) {
            int rem = n % 10;
            n /= 10;
            sum += rem*rem*rem;
        }
        return sum == number;
    }
}