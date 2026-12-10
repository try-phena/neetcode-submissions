class Solution {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = 0;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack[top] = c;
                top++;
            } else {
                if (top == 0) {
                    return false;
                }

                top--;
                char open = stack[top];

                if (c == ')' && open != '(') {
                    return false;
                }
                if (c == '}' && open != '{') {
                    return false;
                }
                if (c == ']' && open != '[') {
                    return false;
                }
            }
        }
        return top == 0;
    }
}

