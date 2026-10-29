class Solution {
    public int singleNonDuplicate(int[] nums) {
        int l = 0;
        int h = nums.length - 1;
        while (l < h) {
            int m = l + (h - l) / 2;
            if (nums[m] == nums[m + 1]) {
                m = m - 1;
            }
            int leftpart = (m - l) + 1;
            if (leftpart % 2 == 1) {
                h = m;
            } else {
                l = m + 1;
            }
        }
        return nums[l];
    }
}