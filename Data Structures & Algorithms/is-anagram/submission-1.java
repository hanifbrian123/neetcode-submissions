class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> freqS = new HashMap<>();
        Map<Character, Integer> freqT = new HashMap<>();
        for (Character ch: s.toCharArray()) freqS.put(ch, freqS.getOrDefault(ch, 0) + 1);
        for (Character ch: t.toCharArray()) freqT.put(ch, freqT.getOrDefault(ch, 0) + 1);
        System.out.println(freqS +" "+ freqT);
        if (freqS.size() != freqT.size()) return false;
        for (var entry: freqS.entrySet()) {
            if (
                freqS.getOrDefault(entry.getKey(), 0) 
                != freqT.getOrDefault(entry.getKey(), 0)
            ) return false;
        }
        return true;
    }
}
