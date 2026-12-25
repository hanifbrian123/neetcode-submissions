class Solution {
    private HashMap<String, Boolean> curMap = new HashMap<>();
    private String endWord;
    private List<String> wordList;
    private Set<String> falseWords = new HashSet<>(); // DP
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        this.endWord = endWord;
        this.wordList = wordList;
        for (String w: wordList) curMap.put(w, false);
        
        return dfs(beginWord);
    }

    private int dfs(String w) {
        if (w.equals(endWord)) return 1;
        // System.out.println(w);
        
        curMap.put(w, true);
        int ret = Integer.MAX_VALUE;
        for (String neiW: wordList) {
            if (curMap.get(neiW) || falseWords.contains(neiW) || !match(w, neiW)) {
                continue;
            }
            int res = dfs(neiW);
            // System.out.println(neiW +' '+ res);
            if (res > 0) ret = Math.min(res, ret);
        }
        curMap.put(w, false);

        if (ret == Integer.MAX_VALUE) {
            falseWords.add(w);
            return 0;
        }
        return ret + 1;
    }

    private boolean match(String a, String b) {
        int l = a.length();
        int t = 0;
        for (int i=0; i<l; i++) {
            if (a.charAt(i) != b.charAt(i)) t++;
        }
        return t == 1;
    }
}



/*

cat
    - bat
    - bag
    - bat


L = N
EACH NODE = (M * N) * N


L = M

bat bag sag dag dot cot bab

cat -> cab
        -> dot
            -> ???
    -> bat
        -> bab
        -> bag
            -> sag +1

*/ 