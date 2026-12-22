class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
		final var map = new HashMap<HashMap<Character, Integer>, ArrayList<String>>();
		for (var str : strs)
		{
			final var counts = new HashMap<Character, Integer>();
			for (var c : str.toCharArray())
			{
				counts.put(c, counts.getOrDefault(c, 0) + 1);
			}
			if (map.containsKey(counts))
			{
				map.get(counts).add(str);
			}
			else
			{
				map.put(counts, new ArrayList<>(List.of(str)));
			}
		}
        return new ArrayList<>(map.values());
    }
}
