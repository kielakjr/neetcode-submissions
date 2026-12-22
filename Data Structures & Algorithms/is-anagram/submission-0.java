class Solution {
    public boolean isAnagram(String s, String t) {
        final var z = Arrays.stream(s.split("")).sorted().toList();
		final var z2 = Arrays.stream(t.split("")).sorted().toList();
		return z.equals(z2);
    }
}
