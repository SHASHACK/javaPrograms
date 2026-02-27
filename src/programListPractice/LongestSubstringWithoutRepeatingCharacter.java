package programListPractice;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        System.out.println(longestSubs("zzzzzzabcdefghijklmnopzzzzzz"));
    }

    private static String longestSubs(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        int len = s.length();
        int left = 0;
        String max = "";
        int start = -1;
        int end = -1;
        for(int right =0; right<len;right++) {
            char curr = s.charAt(right);
            if(hm.containsKey(curr)) {
                if(end-start < right-left) {
                    end = right;
                    start = left;
                }
               left = Math.max(left, hm.get(curr) +1);
            }
            hm.put(curr, right);
        }
        return s.substring(start, end);
    }
}
