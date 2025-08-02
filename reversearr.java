
import java.util.Arrays;
import java.util.Scanner;

public class reversearr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements in the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The original array is:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        reverse(arr);
        System.out.println("The reversed array is:");
        System.out.println(Arrays.toString(arr));

    }
    static void swap(int arr[], int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    static void reverse(int arr[]) {
        int start = 0;
        int end = arr.length-1;

        
        while(start < end){
         swap(arr,start,end);
         start++;
         end--;
        }
        
    }
}