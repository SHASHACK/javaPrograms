package leetcode;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println(longestSubstringWithoutRepeatingCharacter(str));
    }

    private static int longestSubstringWithoutRepeatingCharacter(String s) {
        Set<Character> hs = new HashSet<>();
        int len =s.length();
        int stIndex =0;
        int maxCount =0;
        for(int i=0;i<len;i++){
            if(hs.contains(s.charAt(i))){
                maxCount = Math.max(maxCount,i-stIndex);
                while(s.charAt(stIndex) != s.charAt(i)){
                    hs.remove(s.charAt(stIndex));
                    stIndex++;
                }
                stIndex++;
            }
            hs.add(s.charAt(i));
        }
        maxCount = Math.max(maxCount, len-stIndex);
        return maxCount;
    }
}
