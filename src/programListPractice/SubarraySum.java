package programListPractice;

public class SubarraySum {
    public static void main(String[] args) {
        int arr[]  = {-2,1,-3,4,-1,2,1,-5,4};
         int res  = getSubarraySum(arr);
         System.out.println(res);
    }

    private static int getSubarraySum(int[] nums) {
        int maxSum = 0;
        int sum =0;
        for(int obj: nums) {
            sum = Math.max(obj , obj+sum);
            maxSum = Math.max(sum, maxSum);
        }

        return maxSum;
    }
}
