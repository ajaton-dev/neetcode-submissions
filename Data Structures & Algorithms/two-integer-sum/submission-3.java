class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i<nums.length ; i++){
            map.put(nums[i], i);
        }
        for(int i = 0 ; i<nums.length ; i++){
            int diff = target - nums[i];
            if(map.get(diff) != null && map.get(diff) != i){
                int j = map.get(diff);
                return new int[]{i , j};
            }
        }
        return null;
    }
}
