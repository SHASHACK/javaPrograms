package practice;

import java.util.Arrays;
import java.util.Collections;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String [] str = {"dog","racecar","car"};
        String lcf = longestComPref(str);
    }

    private static String longestComPref(String[] str) {
        Arrays.sort(str);
        String res ="";
        for(int i = 0;i<str[0].length() && i<str[str.length-1].length();i++) {
            if(str[0].charAt(i) == str[str.length-1].charAt(i)) {
                res = res + str[0].charAt(i);

            }
        }
        return res;
    }
}
