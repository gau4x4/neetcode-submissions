class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> mapS = new HashMap<>();
        HashMap<Character, Integer> mapT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            mapS.put(s.charAt(i),mapS.getOrDefault(s.charAt(i),0)+1);
        }
        
        for(int i = 0; i < t.length(); i++){
            mapT.put(t.charAt(i),mapT.getOrDefault(t.charAt(i),0)+1);
        }
        
        if (mapS.size() != mapT.size()) {
            return false;
        }

        for (char c : mapS.keySet()) {
            if (!mapT.containsKey(c) || !mapT.get(c).equals(mapS.get(c))) {
                return false;
            }
        }
        return true;
    }
}
