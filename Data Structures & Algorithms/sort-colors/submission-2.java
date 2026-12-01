class Solution {
    public void sortColors(int[] nums) {
        if(nums == null || nums.length<=1)return;
        int low = 0 ; 
        int i = 0;
        int high = nums.length - 1;

        while(i<=high){
            if(nums[i] == 0){
                nums[i] = nums[low] + (nums[low] = nums[i]) * 0;
                low++;
                i++;
            }else if(nums[i] == 1){
                i++;
            }else{
                nums[i] = nums[high] + (nums[high] = nums[i]) * 0;
                high--;
            }
        } 

    }
}