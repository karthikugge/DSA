
class Solution {
    public int maxArea(int[] height) {
        int maxarea = 0;
        int i = 0;
        int j = height.length - 1;

        while (i < j) {
            int area = 0;

            if (height[i] < height[j]) {
                area = height[i] * (j - i);
                i++;
            }
            else {
                area = height[j] * (j - i);
                j--;
            }

            if (maxarea < area) {
                maxarea = area;
            }
        }

        return maxarea;
    }
}
