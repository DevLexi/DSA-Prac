
import java.util.Scanner;

public class ceiling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the target:");
        int target = sc.nextInt();
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements in the sorted array:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The original array is:");
        for(int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
         int ans = search(arr, target);
         System.out.println("The celing of the target is:" + ans);

    }
    static int search(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
         while(start <= end) {
            int mid = start + (end - start) / 2;
            if(target <= arr[mid]) {
                end = mid - 1;
            }
            else if(target >= arr[mid]){
                start = mid + 1;
            }
            else{
                return mid;
            }
         }
         return arr[start];
    }
}