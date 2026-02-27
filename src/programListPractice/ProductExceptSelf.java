package programListPractice;

import java.util.Arrays;

public class ProductExceptSelf {
    public static void main(String[] args) {
        int []nums = {1, 2, 3, 4, 0};

        long [] prod = getProductsExceptSelf(nums);
        for(long obj : prod) {
            System.out.print(obj + " ");
        }
    }

    private static long[] getProductsExceptSelf(int[] nums) {
        int len = nums.length;
        long res[] = new long[len];
        res[0] =1;
        for(int i =1;i<len;i++) {
            res[i] = nums[i-1] * res[i-1];
        }


        long suffix = 1;

        for(int i=len-1;i>=0;i--) {
            res[i] *=suffix;
            suffix = suffix * nums[i];
        }
        return res;
    }
}
