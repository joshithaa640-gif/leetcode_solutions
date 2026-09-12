class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        int n=nums.size();

        if(n<=1)
        {
            return 1;
        }

        vector<int> dp(n,1);

        //Building LIS
        for(int i=1;i<n;i++)
        {
            //check prev elements for smaller values
            for(int j=0;j<i;j++)
            {
                if(nums[j]<nums[i])
                {
                    dp[i]=max(dp[i],1+dp[j]);
                }
            }
        }
        //maxx element in dp
        int ans=0;
        for(int i=0;i<n;i++)
        {
            ans=max(ans,dp[i]);
        }
        return ans;
    }
};