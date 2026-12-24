class Solution {
    public int[] productExceptSelf(int[] nums) {
        final var numsList = Arrays.stream(nums).boxed().toList();
		final var zeroCount = numsList.stream().filter(x -> x == 0).count();
		if (zeroCount > 1)
		{
			return new int[nums.length];
		}
		final var all = numsList.stream().filter(x -> x != 0).reduce(1, (a, b) -> a * b);
		if (zeroCount == 1)
		{
			final var result = numsList.stream().map(value -> value == 0 ? all : 0).toList();
			return result.stream().mapToInt(Integer::intValue).toArray();
		}
		final var result = numsList.stream().map(value -> all / value).toList();
		return result.stream().mapToInt(Integer::intValue).toArray();
    }
}  
