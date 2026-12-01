class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        Arrays.fill(result , 1);
        for(int i = 0 ; i<nums.length ; i++){
            for (int j = 0 ; j<nums.length ; j++){
                if(j == i)continue;
                else{
                    result[i] = result[i] * nums[j];
                }
            }
        }
        return result;
    }
}  
