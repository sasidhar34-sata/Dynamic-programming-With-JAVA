package day2;

public class FrogJump {
    static int frogjump(int[] steps){
        int n = steps.length;
        int [] dp = new int[n];
        dp[0] = 0;
        dp[1] = Math.abs(steps[1] - steps[0]);
        for (int i = 2; i < n; i++) {
            int jump1 = dp[i - 1] + Math.abs(steps[i] - steps[i - 1]);
            int jump2 = dp[i - 2] + Math.abs(steps[i] - steps[i - 2]);
            dp[i] = Math.min(jump1, jump2);
        }
        return dp[n - 1];
    }
    public static void main(String [] args){
        int [] steps = {10, 30, 40, 20};
        System.out.println(frogjump(steps));
    }
    
}