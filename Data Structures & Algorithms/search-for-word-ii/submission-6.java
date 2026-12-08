class TrieNode {
    TrieNode[] childern = new TrieNode[26];
}
class Solution {
    private char[][] board;
    private String[] words;
    private int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    private int maxLen = 0;
    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        this.words = words;
        TrieNode root = new TrieNode();
        int n=board.length, m=board[0].length;

        // search for max len
        for (var w: words) {
            if (w.length() > maxLen) maxLen = w.length();
        }


        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                // System.out.println(i +" "+ j);
                buildTrie(root, i, j, new HashSet<>(), 0);
            }
        }
        var res = new ArrayList<String>();
        for (String w: words) {
            if (match(0, w, root)) {
                res.add(w);
            }
        }
        return res;
    }
    private void buildTrie(TrieNode node, int i, int j, Set<List<Integer>> cur, int depth) {
        char c = board[i][j];
        TrieNode newNode;
        cur.add(List.of(i, j));
        // System.out.println(" ");
        // printcur(cur);
        // System.out.println(i +" "+ j);
        
        if (node.childern[c - 'a'] != null) {
            newNode = node.childern[c - 'a'];
        } else {
            newNode = new TrieNode();
            node.childern[c - 'a'] = newNode;
        }

        for (int[] d: directions) {
            int neiI = i+d[0];
            int neiJ = j+d[1];
            // System.out.println(neiI +" "+ neiJ +" "+ cur.contains(List.of(neiI, neiJ)));
            if (
                neiI < 0 || neiJ < 0 || neiI >= board.length || neiJ >= board[0].length 
                || depth + 1 > maxLen || cur.contains(List.of(neiI, neiJ))
            ) continue;

            buildTrie(newNode, neiI, neiJ, cur, depth+1);
        }
        cur.remove(List.of(i, j));
    }

    // private void printcur(Set<List<Integer>> cur) {
    //     for (var c: cur) {
    //         // System.out.println(board[c.get(0)][c.get(1)] +" "+ c.toString());
    //     }
    //     // System.out.println(" ");
        

    // }


    private boolean match(int i, String w, TrieNode node) {
        
        if (i >= w.length()) return true;
        if (node.childern[w.charAt(i) - 'a'] == null) return false;
        return match(i+1, w, node.childern[w.charAt(i) - 'a']);
    }

    
}
