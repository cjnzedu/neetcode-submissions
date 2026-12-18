class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> counts = new HashMap<>();
        HashMap<Character, Integer> counts2 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            counts.put(s.charAt(i), counts.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            counts2.put(t.charAt(i), counts2.getOrDefault(t.charAt(i), 0) + 1);
        }
        return counts.equals(counts2);
    }
}
