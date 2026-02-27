package coding;

import java.util.*;

public class ExpressionSimplifier {

    public String simplify(String expr) {
        Map<String, Integer> termCount = evaluate(expr);
        StringBuilder sb = new StringBuilder();

        for (String var : termCount.keySet()) {
            int coeff = termCount.get(var);
            if (coeff == 0) continue;
            if (sb.length() > 0 && coeff > 0) sb.append(" + ");
            else if (coeff < 0) sb.append(" - ");

            int absCoeff = Math.abs(coeff);
            if (absCoeff != 1) sb.append(absCoeff);
            else if (coeff < 0 && sb.length() == 0) sb.append("-");
            sb.append(var);
        }

        return sb.length() == 0 ? "0" : sb.toString().trim();
    }

    private Map<String, Integer> evaluate(String expr) {
        Stack<Map<String, Integer>> stack = new Stack<>();
        Stack<Integer> signStack = new Stack<>();
        int sign = 1;
        Map<String, Integer> current = new HashMap<>();

        for (int i = 0; i < expr.length(); ) {
            char c = expr.charAt(i);

            if (c == ' ') {
                i++;
            } else if (c == '+') {
                sign = 1;
                i++;
            } else if (c == '-') {
                sign = -1;
                i++;
            } else if (c == '(') {
                stack.push(current);
                signStack.push(sign);
                current = new HashMap<>();
                sign = 1;
                i++;
            } else if (c == ')') {
                Map<String, Integer> inner = current;
                current = stack.pop();
                int outerSign = signStack.pop();
                for (String var : inner.keySet()) {
                    current.put(var, current.getOrDefault(var, 0) + inner.get(var) * outerSign);
                }
                i++;
            } else if (Character.isLetter(c)) {
                StringBuilder var = new StringBuilder();
                while (i < expr.length() && Character.isLetter(expr.charAt(i))) {
                    var.append(expr.charAt(i++));
                }
                String variable = var.toString();
                current.put(variable, current.getOrDefault(variable, 0) + sign);
                sign = 1; // reset sign after using
            } else {
                i++; // skip unknown characters
            }
        }

        return current;
    }

    public static void main(String[] args) {
        ExpressionSimplifier simplifier = new ExpressionSimplifier();

        System.out.println("Simplified: " + simplifier.simplify("a - (a - (a - b) + b + b)")); // b
        System.out.println("Simplified: " + simplifier.simplify("a + a"));                    // 2a
        System.out.println("Simplified: " + simplifier.simplify("a - a + b"));                // b
        System.out.println("Simplified: " + simplifier.simplify("a - b - a + b"));            // 0
    }
}
