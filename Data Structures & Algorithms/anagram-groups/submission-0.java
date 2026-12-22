class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
		final var map = new HashMap<String, List<String>>();
		for (var str : strs)
		{
			final var sorted = y(str);
			if (map.containsKey(sorted))
			{
				final var list = new ArrayList<>(map.get(sorted));
				list.add(str);
				map.put(sorted, list);
			}
			else
			{
				map.put(sorted, List.of(str));
			}
		}
        return new ArrayList<>(map.values());
    }

    public String y(String str)
	{
		var chars = str.toCharArray();
		Arrays.sort(chars);
		return Arrays.toString(chars);
	}
}
