

public class EvenDigits {
    public static void main(String[] args) {
        int nums[] = {12,345,2,6,7896};
          
          int ans = FindNumbers(nums);
          System.out.println(ans);
    }
    // static int digits(int num) {
    //     if(num < 0){
    //         num *= -1;
    //     }
    //     int count = 0;
    //     while(num > 0) {
    //         count++;
    //         num /= 10;
    //     }
    //     return count;
    // }
    static boolean IsEven(int num) {
        int numberofDigits = digits2(num);

        return numberofDigits % 2 == 0;
    }

    static int FindNumbers(int nums[]) {
      int count = 0;
    //   for (int num : nums) {
    //       if(IsEven(num)){
    //         count++;
    //       }
    //   }
    for (int i = 0; i < nums.length; i++) {
        if(IsEven(nums[i])){
            count++;
        }
    }
      return count;
    }
    static int digits2(int num) {
        if(num < 0){
            num *= -1;
        }
        return (int)(Math.log10(num)) + 1;
    }
}