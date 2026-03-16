package day5;

public class LongestIncreasingSequence {
   static int longestIncreasingSequence(int [] arr){
        int n = arr.length;
        int [] dp = new int [n];
        for(int i=0;i<n;i++){
            dp[i] = 1;
            for(int j=0;j<i;j++){
                if(arr[i] > arr[j]){
                    dp[i] = Math.max(dp[i] , dp[j]+1);
                }
            }
        }
        int max = 0;
        for(int i=0;i<n;i++){
            max = Math.max(max , dp[i]);
        }
        return max;
    }
    public static void main(String[] args) {
        int arr [] = {1,2,2,3,4,5,6,7,8,9};
        System.out.println(longestIncreasingSequence(arr));
    }
    
}
