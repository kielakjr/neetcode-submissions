class Solution {
    public boolean hasDuplicate(int[] nums) {
		final var counts = new HashMap<Integer, Integer>();
		for (var num : nums)
		{
			final var count = counts.getOrDefault(num, 0) + 1;
			if (count > 1)
			{
				return true;
			}
			counts.put(num, count);
		}
		return false;
    }
}