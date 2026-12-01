class Solution {
    public int[] getTopKKeys(HashMap<Integer, Integer> map, int k) {
        return map.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
    
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int key = nums[i];
            // FIX 1: Remove the incomplete putIfAbsent() line
            // FIX 2: Correctly increment the count - don't use ++ inside getOrDefault
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        
        return getTopKKeys((HashMap<Integer, Integer>) map, k);
    }
}