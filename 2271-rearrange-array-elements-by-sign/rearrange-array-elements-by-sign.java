class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] pos = new int[nums.length/2];
        int[] neg = new int[nums.length/2];
        int p = 0;
        int n = 0;
        for(int i =0;i<nums.length;i++){
            if(nums[i]>0){
                pos[p]=nums[i];
                p++;
            }
            else{
                neg[n]=nums[i];
                n++;
            }
        }
        int i =0;
        int ps =0;
        int ne =0;
        while(i<nums.length){
            nums[i++]=pos[ps++];
            nums[i++]=neg[ne++];
        }
        return nums;
        
    }
}