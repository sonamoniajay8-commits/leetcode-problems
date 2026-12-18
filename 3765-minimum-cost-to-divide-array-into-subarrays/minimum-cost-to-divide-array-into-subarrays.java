class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] pre=new long[n+1];
        long[] suf=new long[n+1];
        for(int i=0;i<n;i++){
            pre[i+1] =pre[i]+nums[i];
        }
        for(int i=n-1;i>=0;i--){
            suf[i] =suf[i+1]+cost[i];
        }
        long[] dp=new long[n+1];
        for(int i=n-1;i>=0;i--){
            long best=Long.MAX_VALUE;
            long base=k*suf[i];
            for(int r=i;r<n;r++){
                long seg=pre[r+1]*(suf[i]-suf[r+1])+base;
                best =Math.min(best,seg+dp[r+1]);
            }
            dp[i]=best;
        }
        return dp[0];
    }
}