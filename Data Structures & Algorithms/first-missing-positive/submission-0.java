class Solution {
    public int firstMissingPositive(int[] nums) {
        //Range of possible values : [1,nums.length];
        int[] table = new int[nums.length];
        Arrays.fill(table , -1);
        for(int i = 0;i<nums.length ; i++){
            if(nums[i]<1){
                continue;
            }else if(nums[i] - 1 > nums.length - 1){
                continue;
            }else{
                table[nums[i] - 1] = nums[i];
            }
        }
        for(int i = 0 ; i<nums.length ; i++){
            if(table[i] == -1){
                return i + 1;
            }
        }
        return table[table.length - 1] + 1;
    
    }
}