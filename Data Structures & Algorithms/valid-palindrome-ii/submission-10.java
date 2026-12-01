/*
 * @lc app=leetcode id=680 lang=java
 *
 * [680] Valid Palindrome II
 */

// @lc code=start
class Solution {
    public boolean validPalindrome(String s) {
        int low = 0;
        int high = s.length() - 1;

        while(low < high){
            if(s.charAt(low) != s.charAt(high)){
                return  isPalindrom(s , low + 1 , high) 
                ||      isPalindrom(s , low, high - 1);
            }else{
                high--;
                low++;
            }
        }
        return true;
    }
    public boolean isPalindrom(String s , int start , int end ){
        while (start < end) {
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start ++;
            end --;
        }
        return true;
    }
}
// @lc code=end

