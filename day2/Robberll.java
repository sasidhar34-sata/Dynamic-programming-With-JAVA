package day2;

public class Robberll {
    int ans(int []steps){
        int n = steps.length;
        int [] dp = new int[n];
        dp[0] = steps[0];
        dp[1] = Math.max(steps[0], steps[1]);
        for (int i = 2; i < n; i++) {
            int pick = steps[i] + dp[i - 2];
            int notpick = dp[i - 1];
            dp[i] = Math.max(pick, notpick);
        }
        return dp[n - 1];
    }
    public int rob(int[] steps) {
        int n = steps.length;
        if(n == 1) return steps[0];
        int [] dp1 = new int[n - 1];
        int [] dp2 = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            dp1[i] = steps[i];
            dp2[i] = steps[i + 1];
        }
        return Math.max(ans(dp1), ans(dp2));

}
    public static void main(String [] args){
        int [] steps = {1, 4, 3, 5,2};
        Robberll obj = new Robberll();
        System.out.println(obj.rob(steps));
    }
}
