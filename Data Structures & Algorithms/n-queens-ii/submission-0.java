class Solution {
    boolean[] visitedJ;
    Set<List<Integer>> leftCor = new HashSet<>();
    Set<List<Integer>> rightCor = new HashSet<>();

    public int totalNQueens(int n) {
        visitedJ = new boolean[n];
        return dfs(0, n);
    }

    private int dfs(int i, int n) {
        if (i==n) return 1;
        
        int total = 0;
        for (int neiJ=0; neiJ<n; neiJ++) {
            List<Integer> leftOri = getLeftCor(i, neiJ, n);
            List<Integer> rightOri = getRightCor(i, neiJ, n);
            if (
                visitedJ[neiJ] ||
                leftCor.contains(leftOri) || rightCor.contains(rightOri)
            ) continue;
            
            visitedJ[neiJ] = true;
            leftCor.add(leftOri);
            rightCor.add(rightOri);
            
            total += dfs(i + 1, n);
            
            visitedJ[neiJ] = false;
            leftCor.remove(leftOri);
            rightCor.remove(rightOri);
        }
        return total;
    }

    private List<Integer> getLeftCor(int i, int j, int n) {
        int minD = Math.min(i - 0, j - 0);
        return Arrays.asList(i - minD, j - minD);
    }

    private List<Integer> getRightCor(int i, int j, int n) {
        int minD = Math.min(i - 0, n - 1 - j);
        return Arrays.asList(i - minD, j + minD);
    }
}