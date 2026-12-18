class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num:nums) {
            frequency.merge(num, 1, Integer::sum);
        }

        List<Integer>[] buckets = new ArrayList[n + 1];

        for (int num : frequency.keySet()) {
            int freq = frequency.get(num);

            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(num);
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = buckets.length - 1; i >= 0; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    result[index++] = num;
                    if (index == k)
                        return result;
                }
            }
        }
        return result;
    }
}
