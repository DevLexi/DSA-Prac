import java.util.*;
public class swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter the elements in the array:");
        
        for (int i = 0; i <arr.length ; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The original array is:");
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);
        }
        swap(arr, 1, 2);
        System.out.println("The swapped array is:");
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int arr[], int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    
    }
}