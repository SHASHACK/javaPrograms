package practice;

import java.util.ArrayList;

public class LetterCombination {
    static String [] track = {"","","abc","def","ghi", "jkl", "mno","pqrs", "tuv", "wxyz"};
    public static void main(String[] args) {
        ArrayList<String> res  = new ArrayList<>();
        getLetterCombination("234", 0, new StringBuilder(), res);
        System.out.print(res);
    }
    static void getLetterCombination(String keypad, int pos, StringBuilder ls, ArrayList<String> res) {
        if(ls.length() == keypad.length()) {
            res.add(ls.toString());
            return;
        }
        int num = keypad.charAt(pos)-48;
        for(int i = 0;i<track[num].length();i++) {
            ls.append(track[num].charAt(i));
            getLetterCombination(keypad, pos+1, ls, res);
            ls.deleteCharAt(ls.length()-1);
        }
    }
}
