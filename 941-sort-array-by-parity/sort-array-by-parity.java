class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] even = new int[nums.length];
        int[] odd = new int[nums.length];

        int j = 0, k = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] % 2 == 0){
                even[j++] = nums[i];
            }
            else{
                odd[k++] = nums[i];
            }
        }

        int i = 0;

        for(int a = 0; a < j; a++){
            nums[i++] = even[a];
        }

        for(int a = 0; a < k; a++){
            nums[i++] = odd[a];
        }

        return nums;
    }
}