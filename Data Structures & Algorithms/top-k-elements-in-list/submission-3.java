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

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        
        return getTopKKeys((HashMap<Integer, Integer>) map, k);
    }
}