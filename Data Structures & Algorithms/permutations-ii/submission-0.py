class Solution:
    def permuteUnique(self, nums: list[int]) -> list[list[int]]:
        nums.sort()

        result = []
        isInPath = [False] * len(nums)
        path = []

        def backtrack():

            if(len(path) == len(nums)):
                result.append(path.copy())
                return

            for i in range(len(nums)):

                if(isInPath[i]):
                    continue
                if(i > 0 and nums[i] == nums[i-1] and not isInPath[i - 1]):
                    continue

                
                isInPath[i] = True
                path.append(nums[i])

                backtrack()

                path.pop()
                isInPath[i] = False

        backtrack()
        return result

    # Time:  O(n · T), T = nodes in the recursion tree
    #        worst case (all distinct)   O(n · n!)
    #        best  case (all equal)      O(n²)
    #        leaves = n! / ∏ c_i!, but internal nodes can exceed leaves