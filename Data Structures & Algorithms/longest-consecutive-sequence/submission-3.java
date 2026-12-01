/*
 * @lc app=leetcode id=128 lang=java
 *
 * [128] Longest Consecutive Sequence
 */

// @lc code=start



class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length < 1)return 0;
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int  maxCount = 1;
        for(int i = 0 ; i<nums.length ; i++){
            if(!set.contains(nums[i] - 1)){
                int count = 1;
                int cur = nums[i];
                while (set.contains(cur + 1)) {
                    count++;
                    cur++;
                }
                if(count > maxCount)maxCount = count;
            }
        }
        return maxCount;
    }
}
// @lc code=end
