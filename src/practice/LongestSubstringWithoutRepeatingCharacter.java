package practice;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String str = "pwwkew";
        int len = lswrc(str);
        System.out.println(len);
    }

    private static int lswrc(String str) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int maxLen =0;
        int start = 0;
        int end = 0;
        int left = 0;
        for(int i =0;i<str.length();i++) {
            if(hm.containsKey(str.charAt(i))) {
                left = Math.max(left, hm.get(str.charAt(i))+1);
            }
            hm.put(str.charAt(i), i);
            maxLen = Math.max(maxLen, i-left+1);
        }
        return maxLen;
    }
}
