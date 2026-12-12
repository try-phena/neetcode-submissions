class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int best = 0;

        while (left < right) {
            int width = right - left;
            int height = heights[left];
            if (heights[right] < height) {
                height = heights[right];
            }

            int area = width * height;
            if (area > best) {
                best = area;
            }

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }
}
