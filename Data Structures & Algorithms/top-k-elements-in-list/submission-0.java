class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final var buckets = new HashMap<Integer, ArrayList<Integer>>();
		final var counts = new HashMap<Integer, Integer>();
		for (final var num : nums)
		{
			counts.merge(num, 1, Integer::sum);
		}
		for (final var count : counts.entrySet())
		{
			buckets.computeIfAbsent(count.getValue(), x -> new ArrayList<>()).add(count.getKey());
		}
		final var result = new int[k];
		var found = 0;
		for (var i = nums.length; i >= 0; i--)
		{
			final var x = buckets.get(i);
			if  (x == null)
			{
				continue;
			}
			for (final var num : x)
			{
				result[found++] = num;
			}
			if (found == k)
			{
				break;
			}
		}
		return result;
    }
}
