class Solution {
    public int majorityElement(int[] nums) {
       int candidate = nums[0];
        int count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i]; // reset candidate
                count = 1;
            } else if (nums[i] == candidate) {
                count++;             // reinforce candidate
            } else {
                count--;             // cancel out one occurrence
            }
        }

        return candidate;
    }
}