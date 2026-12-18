class Solution {
    public boolean isValid(String s) {
        int len = s.length();
        if ((len & 1) == 1)
            return false;
        char[] stack = new char[len];
        int top = -1;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            if (ch == '[') {
                stack[++top] = ']';
            } else if (ch == '{') {
                stack[++top] = '}';
            } else if (ch == '(') {
                stack[++top] = ')';
            } else if (top == -1 || stack[top--] != ch) {
                return false;
            }
        }
        return top == -1;
    }
}
