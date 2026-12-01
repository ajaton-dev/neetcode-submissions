/*
 * @lc app=leetcode id=238 lang=java
 *
 * [238] Product of Array Except Self
 */

// @lc code=start
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];

        prefix[0] = nums[0];
        suffix[0] = nums[nums.length - 1];
        for(int i = 1; i<nums.length ; i++){
            prefix[i] = prefix[i-1] * nums[i];
            suffix[i] = suffix[i-1] * nums[nums.length - 1 - i];
        }

        for(int i = 0 ; i<nums.length ; i++){
            int pre = i - 1;
            int suf =(nums.length - 1 - i) - 1;
            if(pre == -1){
                result[i] = suffix[suf]; 
            }else if(suf == -1){
                result[i] = prefix[pre]; 
            }else{
                result[i] = prefix[pre] * suffix[suf];
            }
        }
        return result;
    }
}
// @lc code=end

