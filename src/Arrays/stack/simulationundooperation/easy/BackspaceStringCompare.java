package Arrays.stack.simulationundooperation.easy;

import java.util.Stack;

//Given two strings s and t, return true if they are equal when both are typed into empty text editors. '#' means a backspace character.
//Note that after backspacing an empty text, the text will continue empty.
//
//Example 1:
//
//Input: s = "ab#c", t = "ad#c"
//Output: true
//Explanation: Both s and t become "ac".
//Example 2:
//
//Input: s = "ab##", t = "c#d#"
//Output: true
//Explanation: Both s and t become "".
//Example 3:
//
//Input: s = "a#c", t = "b"
//Output: false
//Explanation: s becomes "c" while t becomes "b".
public class BackspaceStringCompare {
    public static boolean compare(String s, String t)
    {
        return build(s).equals(build(t));
    }

    private static String build(String s) {
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()) {
            if(c=='#') {
                if(!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(c);
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String s = "ab##", t = "c#d#";
        System.out.println(BackspaceStringCompare.compare(s, t));
    }
}
