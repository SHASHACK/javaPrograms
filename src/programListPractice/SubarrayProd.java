package programListPractice;

public class SubarrayProd {
    public static void main(String[] args) {
        int arr[]  = {-2, 3, -4};
        long res  = getSubarraySum(arr);
        System.out.println(res);
    }

    private static long getSubarraySum(int[] nums) {
       long maxSoFar = nums[0];
       long minSoFar = nums[0];
       long res = nums[0];
       int len = nums.length;

       for(int i =1;i<len;i++) {
           int curr = nums[i];

           if(curr < 0){
               maxSoFar = maxSoFar + minSoFar;
               minSoFar = maxSoFar - minSoFar;
               maxSoFar = maxSoFar - minSoFar;
           }
           maxSoFar = Math.max(curr, maxSoFar * curr);
           minSoFar = Math.min(curr, minSoFar *curr);

           res  = Math.max(res, maxSoFar);
       }
        return res;
    }
}
