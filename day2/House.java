package day2;

public class House {
    static int ans(int [] steps){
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
    public static void main(String [] args){
        int [] steps = {1, 4, 3, 5,2};
        System.out.println(ans(steps));
    }
}
