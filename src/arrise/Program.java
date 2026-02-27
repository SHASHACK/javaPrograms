package arrise;

public class Program {
    public static int shipWithinDays(int[] weights, int days) {
        int dp[] = new int[days];
        int sum = 0;
        for(int i : weights) sum +=i;
        float avg = (float)(sum*1.0) / days;

        int currInd = 0;

        //calculate the remaing avg - remaining days

        for(int i =0;i<weights.length;i++) {
            if((dp[currInd] <= Math.ceil(avg)  && days-currInd < weights.length - i) ||  dp[currInd] == 0) {
                dp[currInd] += weights[i];
                //sum = sum-weights[i];
            }else {
                currInd++;
            }
        }
        int max = 0;

        for(int i =0;i<dp.length;i++) {
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(checkAnagram("aabbcc", "abcadc"));
    }


    public static boolean checkAnagram(String st1, String st2) {
        int arr[] = new int[126];

        if(st1.length() != st2.length()) return false;

        for(int i =0;i<st1.length();i++) {
             arr[st1.charAt(i)]++;
             arr[st2.charAt(i)]--;
        }
        for(int i =0;i<126;i++) {
            if(arr[i]!=0) return false;
        }
        return true;
    }
}