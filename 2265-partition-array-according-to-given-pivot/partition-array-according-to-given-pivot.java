class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] pivotarr = new int[nums.length];

        int i = 0;
        int j = nums.length - 1;

        for(int k = 0; k < nums.length; k++){
            if(nums[k] < pivot){
                pivotarr[i++] = nums[k];
            }
        }

        for(int k = nums.length - 1; k >= 0; k--){
            if(nums[k] > pivot){
                pivotarr[j--] = nums[k];
            }
        }

        while(i <= j){
            pivotarr[i++] = pivot;
        }

        return pivotarr;
    }
}