class Solution {
    public int findTargetSumWays(int[] arr, int diff) {
    int n = arr.length;
        int total = 0;
        for(int x : arr){
            total += x;
        }
        int sum = (total + diff)/2;
        if(Math.abs(diff) > total || (total + diff) % 2 != 0){
            return 0;
        }
        
        return subsetCountSum(arr,sum,n);
    }
    
    int subsetCountSum(int[] arr, int sum, int n){
        int[][] dp = new int[n+1][sum+1];
        
        for(int i=0;i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                if(i==0) dp[i][j]=0;
                if(j==0) dp[i][j]=1;
            }
        }
        
        for(int i=1;i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                if(arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                }else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }    
    
}