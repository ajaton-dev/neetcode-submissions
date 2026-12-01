class Solution {
    public int[] getTopKKeys(HashMap<Integer, Integer> map, int k) {
        return map.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
    
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        return getTopKKeys(map , k);
        /*PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            pq.offer(new int[]{entry.getValue(), entry.getKey()});
            if (pq.size() > k) {
                pq.poll();
            }
        }
    
        int[] res = new int[pq.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = pq.poll()[1];
        }
        return res;*/
    }
}