
import java.util.Scanner;

public class fibonacci{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of terms for fibonacci series");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        // int count = 2;
        // System.out.print("Fibonacci series: " + a + " " + b);
        for(int i=2; i<=n ; i++ ) {
            int temp = b;
            b = a + b;
            a = temp;
        }
        System.out.println(b);
    }
}