#
# @lc app=leetcode id=78 lang=python
#
# [78] Subsets
#

# @lc code=start
class Solution(object):
    def subsets(self, nums) :

        path = []
        result = []
        def backtrack(i) : 
            if(i == len(nums)):
                result.append(path.copy())
                return 

            path.append(nums[i])
            backtrack(i+1)
            path.pop()

            backtrack(i+1)
        
        backtrack(0)
        return result
    


        
# @lc code=end

