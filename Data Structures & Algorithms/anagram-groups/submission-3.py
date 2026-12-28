class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        map = {}
        for word in strs:
            arr = list(word)
            arr.sort()
            s = "".join(arr)
            if s not in map:
                map[s] = []
            map[s].append(word)
        return list(map.values())
