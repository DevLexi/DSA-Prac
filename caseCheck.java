import java.util.Scanner;
public class caseCheck {
    public static void main(String[] args) {
        // This class is used to check the case of the code snippets provided.
        // It does not contain any executable code.
        System.out.println("This is a case check class.");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word to check its case: ");
        char ch = sc.next().trim().charAt(0);
        if (ch >= 'a' && ch <= 'z'){
            System.out.println("The character is in lowercase.");
        } else if (ch >= 'A' && ch <= 'Z') {
            System.out.println("The character is in uppercase.");
        } else {
            System.out.println("The character is neither uppercase nor lowercase.");
        }

    }
}