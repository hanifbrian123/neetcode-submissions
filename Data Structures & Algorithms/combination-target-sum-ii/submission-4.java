class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(0, 0, new ArrayList<>(), res, candidates, target);
        return res;
    }
    private void dfs(int i, int total, List<Integer> cur, List<List<Integer>> res, int[] candidates, int target) {
        if (total == target) {
            List<Integer> subres = new ArrayList<>();
            for (int idx=0; idx<cur.size(); idx++) subres.add(cur.get(idx));
            res.add(subres);
            return;
        }
        if (total > target) return;
        if (i >= candidates.length) return;

        int j = i+1;
        while (j+1<candidates.length && candidates[j] == candidates[i]) j++;

        cur.add(candidates[i]);
        dfs(i+1, total + candidates[i], cur, res, candidates, target);
        cur.remove(cur.size()-1);
        dfs(j, total, cur, res, candidates, target);
    }
}

// 1 1 2 2 2 3 4
// 1 2 3 4