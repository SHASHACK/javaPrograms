package programListPractice;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMax {
    public static void main(String[] args) {
        int arr[] = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        int res[]  = getSlidingMax(arr, k);
        for(int i: res) {
            System.out.print(i + " ");
        }
    }

    private static int[] getSlidingMax(int[] arr, int k) {
        int len = arr.length;
        int res[] = new int[len-k+1];

        Deque<Integer> dq = new ArrayDeque<>();

        for(int i=0;i<len;i++) {

            while(!dq.isEmpty() && dq.peekFirst()<= i-k) {
                dq.pollFirst();
            }

            while(!dq.isEmpty() && arr[dq.peekLast()] < arr[i]){
                dq.pollLast();
            }
            dq.offer(i);
            if(i-k+1>=0) {
                res[i-k+1] = arr[dq.peekFirst()];
            }
        }
        return res;
    }
}
