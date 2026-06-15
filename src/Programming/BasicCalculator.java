package Programming;

import java.util.Stack;

public class BasicCalculator {

    public static int calculate(String s) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int number = 0;
        int sign = 1;  // 1 means +, -1 means -

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                number = number * 10 + (ch - '0');
            }

            else if (ch == '+') {
                result += sign * number;
                number = 0;
                sign = 1;
            }

            else if (ch == '-') {
                result += sign * number;
                number = 0;
                sign = -1;
            }

            else if (ch == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            }

            else if (ch == ')') {
                result += sign * number;
                number = 0;

                result *= stack.pop(); // sign
                result += stack.pop(); // previous result
            }
        }

        // Add last number
        result += sign * number;

        return result;
    }

    public static void main(String[] args) {
        System.out.println(calculate("1 + 1"));               // 2
        System.out.println(calculate(" 2-1 + 2 "));           // 3
        System.out.println(calculate("(1+(4+5+2)-3)+(6+8)")); // 23
    }
}