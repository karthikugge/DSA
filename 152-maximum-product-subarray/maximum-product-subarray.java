class Solution {
    public int maxProduct(int[] nums) {
        int maxproduct = nums[0];
        int product = 1;

        for (int i = 0; i < nums.length; i++) {
            product = product * nums[i];

            if (product > maxproduct) {
                maxproduct = product;
            }

            if (product == 0) {
                product = 1;
            }
        }

        product = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            product = product * nums[i];

            if (product > maxproduct) {
                maxproduct = product;
            }

            if (product == 0) {
                product = 1;
            }
        }

        return maxproduct;
    }
}