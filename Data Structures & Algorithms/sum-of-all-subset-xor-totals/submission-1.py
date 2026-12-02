#
# @lc app=leetcode id=1863 lang=python3
#
# [1863] Sum of All Subset XOR Totals
#

# @lc code=start
class Solution:
    def subsetXORSum(self, nums: list[int]) -> int:

        path = []
        results = []
        def backtrack(i):

            if(i == len(nums)):
                result = 0
                for num in path : 
                    result = result ^ num
                results.append(result)
                return 

            path.append(nums[i])
            backtrack(i+1)

            path.pop()

            backtrack(i+1)

        backtrack(0)

        return sum(results)
        
    #* Time Complexity: O(n * 2^n)
            #? At each index i, we make 2 recursive calls, creating a binary decision tree of height n with 2^n leaf nodes.
            #? At each leaf node, we iterate over path to compute its XOR total, which is an O(n) operation in the worst case.
            #? Multiplying the 2^n leaf nodes by O(n) XOR computation time gives O(n * 2^n) total time (plus O(2^n) to sum results at the end).
    
    #* Total Space Complexity: O(2^n) [Auxiliary Space: O(n)]
        #? Auxiliary space: path list O(n) + recursion call stack O(n) = O(n).
        #? Input space: nums = O(n).
        #? Storage space: results = O(2^n), since we store 2^n integer XOR totals (one per subset) rather than full subset lists.

    #! Note that this can be optimized to O(n) time complexity and O(1) space using Bit manipulation techniques.
# @lc code=end

    

