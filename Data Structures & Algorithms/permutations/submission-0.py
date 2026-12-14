class Solution:
    def permute(self, nums: list[int]) -> list[list[int]]:
        res = []
        used = [False] * len(nums) 
        path = []

        def backtrack():

            if len(path) == len(nums):
                res.append(path.copy())  
                return

            for i in range(len(nums)):
                
                if used[i]:
                    continue

                used[i] = True
                path.append(nums[i])

                backtrack()

                path.pop()
                used[i] = False

        backtrack()
        return res

        # Time Complexity : O(n! * n)