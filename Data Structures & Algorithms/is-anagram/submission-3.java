class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> freqS = new HashMap<>();
        Map<Character, Integer> freqT = new HashMap<>();
        for (Character ch: s.toCharArray()) freqS.put(ch, freqS.getOrDefault(ch, 0) + 1);
        for (Character ch: t.toCharArray()) freqT.put(ch, freqT.getOrDefault(ch, 0) + 1);
        if (freqS.size() != freqT.size()) return false;
        for (var entry: freqS.entrySet()) {
            int countS = freqS.getOrDefault(entry.getKey(), 0);
            int countT = freqT.getOrDefault(entry.getKey(), 0);
            if ( countS != countT ) return false;
        }
        return true;
    }
}
