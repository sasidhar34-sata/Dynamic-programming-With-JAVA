package day3;
public class Subsetsum {
    static boolean subsetsum(int [] nums, int target){
        int n = nums.length;
        boolean [][] dp = new boolean[n + 1][target + 1];
        for(int i=0;i<=n;i++){
            dp[i][0] = true;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=target;j++){
                if(nums[i-1] <= j){
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]];
                }
                else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][target];
    }
    public static void main(String [] args){
        int [] nums = {2,7,5};
        int target = 7;
        System.out.println(subsetsum(nums, target));
    }
}
