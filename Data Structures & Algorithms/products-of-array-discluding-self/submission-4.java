class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int zeroCounter = 0;
        int sum = 1;
        int firstZero = -1;
        for(int i = 0;i<nums.length ; i++){
            if(nums[i] == 0){
                if(zeroCounter == 0){
                    firstZero = i; 
                }
                zeroCounter++;
            }else{
                sum*=nums[i];
            }
        }
        if(zeroCounter > 1){
            return result;
        }else if(zeroCounter == 1){
            result[firstZero] = sum;
            return result;
        }else{
            Arrays.fill(result , sum);
            for(int i = 0 ; i<nums.length ; i++){
                result[i] = result[i] / nums[i]; 
            }
            return result;
        }
    }
}  
