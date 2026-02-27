package leetcode;

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int arr[] = {0,1,0,3,2,3};
        System.out.println(lengthOfLIS(arr));
    }
    /*public static int lengthOfLIS(int[] nums) {
        int max = 1;
        int min = nums[0];
        int currCount = 1;
        int len = nums.length;
        int latestMax = nums[0];
        for(int i =1;i<len;i++) {
            if(nums[i] < min) {
                min = nums[i];
                currCount = 1;
                max = Math.max(currCount, max);
                latestMax  = nums[i];
            }
            else if(nums[i] > latestMax){
                latestMax = nums[i];
                currCount++;
            }
        }
        max = Math.max(max,currCount);
        return max;
    }*/

    public static int lengthOfLIS(int[] nums) {
        int n =nums.length;
        int dp [][] = new int[n][n+1];
        for(int i = 0;i<dp.length;i++){
            for (int j =0;j<dp[i].length;j++){
                dp[i][j]=-1;
            }
        }
        return func(nums, 0, -1, n, dp);
    }

    private static int func(int[] nums, int ind, int prev_ind, int n, int [][] dp) {
        if(ind == n) return 0;
        if(dp[ind][prev_ind+1] !=-1) return dp[ind][prev_ind];
        int len  = func(nums, ind + 1, prev_ind, n,dp );
        if(prev_ind == -1 || nums[ind] > nums[prev_ind])
            len = Math.max(len,  1+func(nums, ind+1, ind, n,dp));
        return dp[ind][prev_ind+1 ] = len;
    }
}
