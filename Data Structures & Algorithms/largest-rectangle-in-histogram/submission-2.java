class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n + 1];  // holds bar indexes
        int top = 0;
        int best = 0;

        for (int i = 0; i <= n; i++) {
            int current = (i == n) ? 0 : heights[i];

            while (top > 0 && current < heights[stack[top - 1]]) {
                top--;
                int height = heights[stack[top]];
                int left = (top == 0) ? 0 : stack[top - 1] + 1;
                int width = i - left;
                int area = height * width;

                if (area > best) {
                    best = area;
                }
            }
            stack[top] = i;
            top++;
        }
        return best;
    }
}