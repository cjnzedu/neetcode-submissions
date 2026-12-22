class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String word: strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String result = new String(letters);
            if (!map.containsKey(result)) {
                List<String> list = new ArrayList<>();
                map.put(result, list);
            }
            map.get(result).add(word);
        }
        return new ArrayList<>(map.values()); 
    }
}
