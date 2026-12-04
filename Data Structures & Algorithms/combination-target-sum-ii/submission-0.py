class Solution:
    def combinationSum2(self, candidates: list[int], target: int) -> list[list[int]]:
        result : list[list[int]] = []
        path : list[int] = []

        candidates.sort()

        def backtrack(start , remaining) :
            if(remaining == 0):
                result.append(path.copy())
                return

            if(start >= len(candidates) ):
                return

            for i in range(start , len(candidates)):
                if(candidates[i] > remaining):
                    break

                #! After path.pop() un-selects the previous element , if the next element has the SAME value when i > start then--
                #! skip it. we already did the exact same work on the rest of the array in the itteration before this
                if(i>start and candidates[i] == candidates[i-1]):
                    continue

                path.append(candidates[i])

                backtrack(i + 1 , remaining - candidates[i])

                path.pop()

        backtrack(0,target)
        return result

        """ (Worst case)
            Time Complexity O(2^N * N) : up to 2^N combinations with each taking O(N) to copy
            Auxilary Space Complexity O(N) : recursion stack O(N) and current           path depth O(n)
            Output Space Complexity O(n * 2^n) : to hold all ~2^n results with          ~n size  
        """