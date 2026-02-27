package leetcode;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class RottenTomatos {
    public static void main(String[] args) {
        String num = "1045552";
        int k = 2;
        Stack<Integer> stack = new Stack<>();


        // Iterate through each digit
        for (int i = 0; i < num.length(); i++) {
            int digit = num.charAt(i) - '0';

            // Remove digits that are larger than the current one
            while (!stack.isEmpty() && stack.peek() > digit && k > 0) {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }

        // Remove remaining digits if any
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }

        // Build the result number
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        sb.reverse();  // Reverse to get the correct order

        // Remove leading zeros
        String str = sb.toString().replaceFirst("^0+(?!$)", "");

        System.out.println(str.isEmpty() ? "0" : str);;
    }
}

