class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int r = target - nums[i];

            if (map.containsKey(r)) {
                return new int[] { i, map.get(r) };
            }
            map.put(num, i);
        }
        return new int[] {};
    }
}