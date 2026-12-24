class Solution {

    public String encode(List<String> strs) {
		final var result = new StringBuilder();
		for (var str : strs)
		{
			final var len = str.length();
			result.append(len);
			result.append("$");
			result.append(str);
		}
		return result.toString();
    }

    public List<String> decode(String str) {
		final var result = new ArrayList<String>();
		var i = 0;
		while (i < str.length()) {
			final var delim = str.indexOf('$', i);
			final var len = Integer.parseInt(str.substring(i, delim));
			final var start = delim + 1;
			final var end = start + len;
			result.add(str.substring(start, end));
			i = end;
		}
		return result;
    }
}
