import java.util.*;

public class NumberThree {
    // priority chart for operators
    static int prio(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        if (c == '^') return 3;
        return -1;
    }

    // a. infix -> postfix
    static String infixToPostfix(String s) {
        StringBuilder out = new StringBuilder();
        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c))
                out.append(c);
            else if (c == '(')
                st.push(c);
            else if (c == ')') {
                while (!st.isEmpty() && st.peek() != '(')
                    out.append(st.pop());
                st.pop();
            } else {
                while (!st.isEmpty() && prio(c) <= prio(st.peek()))
                    out.append(st.pop());
                st.push(c);
            }
        }
        while (!st.isEmpty())
            out.append(st.pop());
        return out.toString();
    }

    // b. infix -> prefix
    static String infixToPrefix(String s) {
        StringBuilder rev = new StringBuilder(s).reverse();
        for (int i = 0; i < rev.length(); i++) {
            if (rev.charAt(i) == '(') rev.setCharAt(i, ')');
            else if (rev.charAt(i) == ')') rev.setCharAt(i, '(');
        }
        String postfix = infixToPostfix(rev.toString());
        return new StringBuilder(postfix).reverse().toString();
    }

    // c. postfix -> infix
    static String postfixToInfix(String s) {
        Stack<String> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c))
                st.push(String.valueOf(c));
            else {
                String b = st.pop();
                String a = st.pop();
                st.push("(" + a + c + b + ")");
            }
        }
        return st.pop();
    }

    // d. postfix -> prefix
    static String postfixToPrefix(String s) {
        Stack<String> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c))
                st.push(String.valueOf(c));
            else {
                String b = st.pop();
                String a = st.pop();
                st.push(c + a + b);
            }
        }
        return st.pop();
    }

    // e. prefix -> infix
    static String prefixToInfix(String s) {
        Stack<String> st = new Stack<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c))
                st.push(String.valueOf(c));
            else {
                String a = st.pop();
                String b = st.pop();
                st.push("(" + a + c + b + ")");
            }
        }
        return st.pop();
    }

    // f. prefix -> postfix
    static String prefixToPostfix(String s) {
        Stack<String> st = new Stack<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c))
                st.push(String.valueOf(c));
            else {
                String a = st.pop();
                String b = st.pop();
                st.push(a + b + c);
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        String infix = "(A+B)*C-D";
        System.out.println("Infix: " + infix);
        System.out.println("Postfix: " + infixToPostfix(infix));
        System.out.println("Prefix: " + infixToPrefix(infix));

        String postfix = "AB+C*D-";
        System.out.println("\nPostfix to Infix: " + postfixToInfix(postfix));
        System.out.println("Postfix to Prefix: " + postfixToPrefix(postfix));

        String prefix = "-*+ABCD";
        System.out.println("\nPrefix to Infix: " + prefixToInfix(prefix));
        System.out.println("Prefix to Postfix: " + prefixToPostfix(prefix));
    }
}
