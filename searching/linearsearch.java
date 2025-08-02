
import java.util.Scanner;

public class linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        System.out.println("Enter the target:");
        int target = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements to be entered:");
        for (int i = 0; i < n; i++){
          arr[i] = sc.nextInt();
        }

        System.out.println("The original array is:");
        for(int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
         
         System.out.println("The index is:" + Linearsearch(arr, target) );
    }

    static int Linearsearch(int arr[], int target) {
        if(arr.length == 0) {
            return -1;
        }
        for(int i = 0; i < arr.length; i++) {
            int element = arr[i] ;
            if(element == target) {
                return i;
            }
        }
        return -1;
    }
}