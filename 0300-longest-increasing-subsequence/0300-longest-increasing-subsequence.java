class Solution {
    // public int lengthOfLIS(int[] nums) {
    //     int []dp = new int[nums.length];

    //     Arrays.fill(dp,1);

    //     int ans=0;

    //     for(int i=0;i<nums.length;i++){
    //         for(int j=0;j<i;j++){
    //             if(nums[j]<nums[i]){
    //                 dp[i] = Math.max(dp[i], dp[j]+1);
    //             }
    //         }

    //         ans = Math.max(ans , dp[i]);
    //     }

    //     return ans;

        
    // }
    int maxLen=0;
    private int dfs(int pre,int i , int n , int[]nums,int[][]dp){
        if(i>=n){
           return 0;
        }
        if(dp[i][pre+1]!=-1){
            return dp[i][pre+1];
        }
        int notPick = dfs(pre,i+1,n,nums,dp);
        int pick=0;
        if(pre==-1 || nums[pre]<nums[i]){
            pick = 1+ dfs(i , i+1,n,nums,dp);

        }
        

        return dp[i][pre+1] =Math.max(pick , notPick);

    }
    public int lengthOfLIS(int[] nums){
        int n = nums.length;
        int[][]dp = new int[n][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        dfs(-1,0,n,nums,dp);
        return dp[0][0];

    }
}