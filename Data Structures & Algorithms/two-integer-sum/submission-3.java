class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] result = new int[] {-1, -1};
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                result[1] = i;
                result[0] = map.get(diff);
            }
            map.put(nums[i], i);
        }
        return result;
    }
}
