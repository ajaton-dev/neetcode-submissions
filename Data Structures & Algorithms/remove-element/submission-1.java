class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for(int i = 0 ; i<nums.length ; i++){
            int j = i;
            while(j<nums.length && nums[j] == val){
                j++;
            }
            if (j < nums.length) {
                // swap nums[i] with the first non-val found
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                k++; // we kept this non-val element
            }
        }    
        System.out.println(Arrays.toString(nums) + " k = "+k);
        return k;
    }
}
