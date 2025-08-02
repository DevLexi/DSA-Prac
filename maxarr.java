import java.util.Scanner;

public class maxarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the arrray:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements in the array:");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }

        System.out.println("The original array is:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
       System.out.println("The maximum element is:");
       System.out.println(Max(arr));
    }
    static int Max(int arr[]){
        int maxval = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i] > maxval){
                maxval = arr[i];
            }
        }
        return maxval;
    }
}