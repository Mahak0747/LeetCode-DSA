class Solution {
    public long extremumRatioSum(int[] nums) {
        long totalSum = 0;
        long streak = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                streak++;
            } else {
                streak = 1;
            }
            totalSum += streak;
        }
        return totalSum;
    }
}