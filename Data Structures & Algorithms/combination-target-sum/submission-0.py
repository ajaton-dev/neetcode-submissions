class Solution:
    def combinationSum(self, candidates: list[int], target: int) -> list[list[int]]:
        '''
            Solving Pick/No-Pick Backtracking problem
            candidates elements can be repeated or Not repeated 
        '''
        res: list[list[int]] = []
        p: list[int] = []

        def backtrack(index , remaining) : 
            if(remaining == 0):
                res.append(p.copy())
                return 
            if(index >= len(candidates) or remaining < 0):
                return 

            p.append(candidates[index])

            backtrack(index , remaining - candidates[index])

            p.pop()

            backtrack(index + 1 , remaining)

        backtrack(0 , target)
        return res

        #TODO Analyze the complexity of this approach