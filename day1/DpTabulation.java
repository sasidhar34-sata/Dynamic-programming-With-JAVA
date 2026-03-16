package day1;

public class DpTabulation {
    static int [] dp;
    static int fibonacci(int n) {
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
    static int tribonacci(int n) {
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }
        return dp[n];
    }
    public static void main(String [] args){
        int n =10;
        dp = new int[n+1];
        System.out.println(fibonacci(n));
        dp = new int[n+1];
        System.out.println(tribonacci(n));
    }
    
}
