import java.util.Scanner;
public class main {
public static void main(String[] args) {
    // int a = 5;
    // int b = 10;
    // int sum = a + b;
    // System.out.println("The sum is: " + sum);
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter first number:");
    int a =sc.nextInt();
    System.out.print("Enter second number:");
    int b =sc.nextInt();

    int sum = a+b ;
    System.out.println("The sum is: " + sum);
    if(sum % 2 == 0 )
    {
        System.out.println("The sum is even: " + sum);
    }
    else
    {
        System.out.println("The sum is odd: " + sum);
    }

}
}