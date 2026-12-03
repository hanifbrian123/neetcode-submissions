class Solution {
    List<List<String>> res = new ArrayList<>();
    List<String> part = new ArrayList<>();
    public List<List<String>> partition(String s) {
        backtrack(0, 0, s);
        return res;
    }
    private void backtrack(int i, int j, String s) {
        if (i == s.length()) {
            if (i==j) res.add(new ArrayList<>(part));
            return;
        }

        if (isPali(j, i, s)) {
            part.add(s.substring(j, i+1));
            backtrack(i+1, i+1, s);
            part.remove(part.size()-1);
        }
        backtrack(i+1, j, s);
    }
    private boolean isPali(int l, int r, String s) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            l++; r--;
        }
        return true;
    }
}

// aab

// aabaa

// a -> a -> b ->
//      ab -> 
// aa -> b -> 
// aab ->


// 10 -> 9 -> 8 -> ...
//    -> 8
//    -> 7