package leetcode;

import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Calculator {
    public static void main(String[] args) {
        String s = " 3+5 / 2 ";
        Stack<String> stk = new Stack<>() ;
        String currNum = "";
        List<Character> actions = new LinkedList<>();
        for(int i =0;i<s.length();i++){
            if(s.charAt(i) == ' ') continue;
            if(s.charAt(i)== '+' || s.charAt(i)== '-') {
                stk.add(currNum);
                currNum = "";
                actions.add(s.charAt(i));
            }
            else if(s.charAt(i)== '*' || s.charAt(i)== '/'){
                int currOp = s.charAt(i);
                String currNum2 = "";
                for(int ind = i+1;ind< s.length() && (s.charAt(ind)>=48 && s.charAt(i)<=58 || s.charAt(ind) == ' ');ind++){
                    if(s.charAt(ind) == ' ') continue;
                    currNum2 = currNum2+s.charAt(ind);
                    i++;
                }
                int num1 = Integer.parseInt(currNum);
                int num2 = Integer.parseInt(currNum2);
                long res = currOp == '*'? num1*num2: num1/num2;
                currNum = ""+res;
            } else {
                currNum = currNum + s.charAt(i);
            }
        }
        stk.add(currNum);
        int prev = Integer.parseInt(stk.get(0));
        for(int i = 1;i<stk.size();i++){
            int curr = Integer.parseInt(stk.get(i));
            prev = actions.get(i-1) == '+' ? prev + curr : prev - curr;
        }
        System.out.println(prev);
    }
}
