class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length ;
        int left = 0;
        int right = n - 1;
        int maxArea = 0;
        while(left < right){
            int area = (right - left) * ((heights[left] < heights[right])?heights[left]:heights[right]);;
            if(maxArea < area) maxArea = area;

            if(heights[left] < heights[right]){
                left++;
            }else /*if(heights[left] >= heights[right])*/{
                right --;
            }/*else{
                if(heights[left + 1] < heights[right - 1]){
                    right --;
                }else{
                    left++;
                }
            }*/
        }
        return maxArea;
    }
}