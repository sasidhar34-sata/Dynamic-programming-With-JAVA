package day5;

public class FallingPath {
    public static int fallingpath(int [][] grid){
        int n = grid.length , m = grid[0].length;
        int [][] dp = new int [n][m];
        for(int i=1;i<m;i++){
            dp[0][i] = grid[0][i];
        }
        for(int i=1;i<n;i++){
            for(int j=0;j<m;j++){
                int top = dp[i-1][j];
                int topleft = (j>0) ? dp[i-1][j-1] : Integer.MAX_VALUE;
                int topright = (j<m-1) ? dp[i-1][j+1] : Integer.MAX_VALUE;
                dp[i][j] = Math.min(top  , Math.min(topleft , topright)) + grid[i][j];
            }
        }
    int min = Integer.MAX_VALUE;
    for(int i=0;i<m;i++){
        min = Math.min(min , dp[n-1][i]);
        }
        return min;
    }
    public static void main(String[] args) {
        int [][] grid = {{6,3,5} , {5,1,4} , {7,9,10}};
        System.out.println(fallingpath(grid));
    }
}
