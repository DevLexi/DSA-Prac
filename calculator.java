
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int result = 0;
        
            System.out.println("Enter the operator");
            char op = sc.next().trim().charAt(0);
            if (op == '+' ||op == '-' || op == '*' || op == '/' || op == '%') {
                System.out.println("Enter two numbers");
                int a = sc.nextInt();
                int b = sc.nextInt();

                if(op == '+') {
                    result = a + b;
                }
                if(op == '-') {
                    result = a-b;

                }
                if(op == '*') {
                    result = a*b;

                }
                if(op == '/') {
                    if (b!=0){
                        result = a/b;
                    } else {
                        System.out.println("Division by zero error");
                    }
                }
                    if(op == '%') {
                        if (b != 0) {
                            result = a % b;
                        } else {
                            System.out.println("Division by zero error");
                        }
                    }
                    System.out.println("Result: " + result);

            }
        
        }
    }
