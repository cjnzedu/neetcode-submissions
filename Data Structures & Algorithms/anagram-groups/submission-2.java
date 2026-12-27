class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String word: strs) {
            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String str = new String(arr);
            if (!map.containsKey(str)) {
                List<String> list = new ArrayList<>();
                map.put(str, list);
            }
            map.get(str).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
