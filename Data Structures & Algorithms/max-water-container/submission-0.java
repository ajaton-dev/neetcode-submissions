class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length ;
        int maxwater = 0;
        for(int i = 0; i<n; i++){
            for(int j = i ; j<n ; j++){
                int water = (Math.min(heights[i] , heights[j]))*(j-i);
                if(maxwater < water)maxwater = water;
            }
        }
        return maxwater;
    }
}