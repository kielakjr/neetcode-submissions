class Solution {
    public int[] twoSum(int[] nums, int target) {
        final var remainders = new HashMap<Integer, Integer>();
        for (var i = 0; i < nums.length; i++)
        {
            final var num = nums[i];
            final var remainder = target - num;
            if (remainders.containsKey(remainder))
            {
                return new int[]{remainders.get(remainder), i};
            }
            remainders.put(num, i);
        }
        return new int[2];
    }
}
