package Arrays.stack.expressionevaluation;

import java.util.Stack;

public class BasicCalc2 {
    //Given a string s which represents an expression, evaluate this expression and return its value.
    //The integer division should truncate toward zero.
    //You may assume that the given expression is always valid. All intermediate results will be in the range of [-231, 231 - 1].
    //Note: You are not allowed to use any built-in function which evaluates strings as mathematical expressions, such as eval().

    //Example 1:
    //
    //Input: s = "3+2*2"
    //Output: 7
    //Example 2:
    //
    //Input: s = " 3/2 "
    //Output: 1
    //Example 3:
    //
    //Input: s = " 3+5 / 2 "
    //Output: 5

    public static int calculate(String s) {
        // step 1 : first we take op as '+' since with first element in the array we dont know what to do yet,
        // so once first iteration we check operator comes if operator comes we can then start process that number,
        // because either the first can be '3' or '35' so without the next operator we cant process.
        Stack<Integer> stack = new Stack<>();
        int num = 0;
        char op = '+';
        int i = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                if (op == '*') {
                    stack.push(stack.pop() * num);
                } else if (op == '/') {
                    stack.push(stack.pop() / num);
                } else if (op == '+') {
                    stack.push(num);
                } else if (op == '-') {
                    stack.push(-num);
                }
                op = c;
                num = 0;

            }
            i++;
        }

        while (!stack.isEmpty()) {
            num += stack.pop();
        }
        return num;
    }

    public static void main(String[] args) {
        System.out.println(BasicCalc2.calculate("3+2*2"));
    }
}
