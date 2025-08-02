
import java.util.Arrays;
import java.util.Scanner;

public class Searchin2darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows in the array:");
        int row = sc.nextInt();
        System.out.println("Enter the number of columns in the array:");
        int col = sc.nextInt();
        
        System.out.println("Enter the target:");
        int target =sc.nextInt();
        
        int arr[][] = new int[row][col];
        System.out.println("Enter the elements in the 2d array:");
        for(int i = 0; i<row ; i++) {
            for(int j = 0; j<col; j++) {
             arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("The original array is:");
        for(int i = 0; i<row ; i++) {
            for(int j = 0; j<col; j++) {
             System.out.println(arr[i][j]);
            }
            System.out.println();
        }

        int ans[] = sorting(arr,target);
        System.out.println(Arrays.toString(ans));

    }
     static int[] sorting(int arr[][], int target) {
        for(int i  = 0; i<arr.length; i++) {
            for(int j = 0; j<arr[i].length; j++) {
              int element = arr[i][j];
              if(element == target){
                return new int[]{i,j};
              }
            }
        }
        return new int[]{-1,-1};
     }
}