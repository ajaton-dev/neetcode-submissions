class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        System.gc();
        // [-4 , -1 , -1 , 0 , 1 , 2]
        // [-3 , -3 , 1 , 2 , 3 , 4]
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;
            
            int low = i + 1;
            int high = nums.length - 1;
            int target = -nums[i];
            
            while (low < high) {
                int sum = nums[low] + nums[high];

                if (sum < target) {
                    low++;
                } else if (sum > target) {
                    high--;
                } else {
                    result.add(new ArrayList<>(Arrays.asList(nums[i] , nums[low], nums[high])));
                    low++;
                    high--;

                    while (low < high && nums[low] == nums[low - 1]) low++;
                    while (low < high && nums[high] == nums[high + 1]) high--;
                }
            }
            //System.out.println("test 1");
        }
        return result;
    }
}
