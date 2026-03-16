package day3;

public class unboundebknapscak {
     static  int knapsack(int [] wt, int [] val, int capacity)
{
int n = wt.length;
int [][] dp = new int[n + 1][capacity + 1];
for(int i=1;i<=n;i++){
    for(int j=1;j<=capacity;j++){
        if(wt[i-1] <= j){
            dp[i][j] = Math.max(dp[i-1][j], dp[i][j-wt[i-1]] + val[i-1]);
        }
        else{
            dp[i][j] = dp[i-1][j];
        }
    }
}
return dp[n][capacity];

}
public static void main(String [] args){
    int [] wt = {1,2,3};
    int [] val = {2,3,4};
    int capacity = 3;
    System.out.println(knapsack(wt, val, capacity));
}
}
