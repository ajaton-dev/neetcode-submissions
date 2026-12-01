/*
 * @lc app=leetcode id=881 lang=java
 *
 * [881] Boats to Save People
 */
// @lc code=start
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        Arrays.sort(people);
        int left = 0;
        int right = n - 1;
        int boats = 0;
        
        while (right >= 0 && people[right] == limit) {
            right--;
            boats++;
        }
        while (left < right) {
            if(people[left] + people[right] > limit){
                right--;
                boats++;
            }else{
                left++;
                right--;
                boats++;
            }
        }
        if(left == right){
            boats++;
        }
        return boats;
    }
}
// @lc code=end

