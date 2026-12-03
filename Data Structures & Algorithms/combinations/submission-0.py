class Solution:
    def combine(self, n: int, k: int) -> list[list[int]]:
        result = []
        path = []

        def backtrack(i) :
            if(len(path) == k):
                result.append(path.copy())
                return 

            #! Pruning: stop if current path + all remaining numbers < k (cannot make a valid path)
            if(len(path) + n - i + 1 < k): 
                return

            path.append(i)

            backtrack(i+1)

            path.pop()

            backtrack(i+1)

        backtrack(1)
        return result

    #* Time Complexity: O(k * C(n, k)) [O(k * 2^n) if not using pruning]
        #? With pruning , every branch is guaranteed to lead to a valid combination (no wasted deadend paths)
        #? There are exactly C(n, k) valid leaf nodes and each leaf executes path.copy() in O(k) time

    #* Total Space Complexity: O(k * C(n, k))  [Auxiliary Space: O(n)]
        #? Auxiliary space: path list O(k) + call stack O(n) = O(n) (eg : if k = 1 , we will call backtrack() n times in order to form all n results) 
        #? Input space: O(1) 
        #? Output space: result = O(k * C(n, k)) , storing C(n, k) lists of length k
