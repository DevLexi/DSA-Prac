public class MaximumWealth {
    public static void main(String[] Args) {
        int accounts[][]={{2,8,7},{7,1,3},{1,9,5}};
       int ans = maximumWealth(accounts);
       System.out.println(ans);
    }
    static int maximumWealth(int[][] accounts) {
        int max = accounts[0][0];
        for(int person = 0; person < accounts.length; person++) {
            int rowsum = 0;
            for(int account = 0; account < accounts[person].length; account++){
            rowsum += accounts[person][account];
            }
            if(rowsum > max) {
                max = rowsum;
            }
        }
        return max;
    }
}