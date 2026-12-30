class Solution {
    public int pivotIndex(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int leftsum = 0;
        int rightsum = 0;

        while(j >= 0){
            rightsum = rightsum + nums[j--];
        }

        while(i < nums.length){
            rightsum = rightsum - nums[i];

            if(leftsum == rightsum){
                return i;
            }

            leftsum = leftsum + nums[i++];
        }

        return -1;
    }
}