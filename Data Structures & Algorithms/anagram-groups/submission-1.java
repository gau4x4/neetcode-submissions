class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs.length == 0)
            return null;
        Map<String, List<String>> groups = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            if (groups.containsKey(key)) {
                groups.get(key).add(str);
            } else {
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
            }
        }
        return new ArrayList<>(groups.values());
    }
}
