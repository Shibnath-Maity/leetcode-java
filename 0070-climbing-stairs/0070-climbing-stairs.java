class Solution {
    public int climbStairs(int n) {

  int[] dp=new int[n+1];
  return solve(n,dp);


    }
        


        private int solve(int n,int[] dp){

            if(n<=1){
                return 1;
            }

            if(dp[n]!=0) return dp[n];
            int a1= solve(n-1,dp);
            int a2=solve(n-2,dp);
            dp[n] =a1+a2;
            return dp[n];


        }
}