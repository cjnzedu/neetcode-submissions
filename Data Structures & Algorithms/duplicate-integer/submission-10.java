class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (Integer num: nums) {
            if (!set.contains(num)) {
                set.add(num);
            }
        }
        return !(set.size() == nums.length);
    }
}