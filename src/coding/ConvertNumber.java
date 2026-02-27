package coding;

import java.util.*;

public class ConvertNumber {
    public static void main(String[] args) {
        int nums[] = {2,8,16};
        int start = 0;
        int goal = 1;
        System.out.println(minimumOperations(nums,start,goal));
    }
    public static int minimumOperations(int[] nums, int start, int goal) {
        Queue<int[]> track = new LinkedList<>();
        Set<Integer> hs = new HashSet<>();
        track.add(new int[]{start,0});
        while(track.size()>0){
            int []curr = track.poll();
            int num = curr[0];
            int steps = curr[1];

            if(num == goal) return steps;
            if(num >=0 && num <=1000 && hs.contains(num)) continue;
            hs.add(num);
            for(int i : nums){
                track.add(new int[]{num + i, steps + 1});
                track.add(new int[]{num - i, steps + 1});
                track.add(new int[]{num ^ i, steps + 1});

            }
        }
        return -1;
    }
}
