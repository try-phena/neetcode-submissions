class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int top = 0;

        for (String token : tokens) {
            if (token.equals("+")) {
                top--;
                stack[top - 1] = stack[top - 1] + stack[top];
            } else if (token.equals("-")) {
                top--;
                stack[top - 1] = stack[top - 1] - stack[top];
            } else if (token.equals("*")) {
                top--;
                stack[top - 1] = stack[top - 1] * stack[top];
            } else if (token.equals("/")) {
                top--;
                stack[top - 1] = stack[top - 1] / stack[top];
            } else {
                stack[top] = Integer.parseInt(token);
                top++;
            }
        }
        return stack[0];
    }
}