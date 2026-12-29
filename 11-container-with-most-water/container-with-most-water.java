
class Solution {
    public int maxArea(int[] height) {
        int maxarea = 0;
        int i = 0;
        int j = height.length - 1;

        while (i < j) {
            int h = height[i] < height[j] ? height[i] : height[j];
            int area = h * (j - i);

            if (area > maxarea) {
                maxarea = area;
            }

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return maxarea;
    }
}
