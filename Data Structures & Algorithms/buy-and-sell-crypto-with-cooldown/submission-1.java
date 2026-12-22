class Solution {
    public int maxProfit(int[] prices) {
        int buy1 = 0, buy2 = 0, maxv = 0, n = prices.length;
        for (int i=n-1; i>=0; i--) {
            int temp = buy1;
            buy1 = Math.max(buy1, (maxv-prices[i]));
            maxv = Math.max(maxv, prices[i]+buy2);
            buy2 = temp;
        }
        return buy1;
    }
}



/*

1  3  4  0  4  0  0
   
   B  S
4: 0  0
0: 4  0
4: 4  0
3: 4  4
1: 6  4



i -> best buy = max -> {(aj-ai) + max_buy(a_j+2), max_buy(a_i+1)}
i -> best sell = max_buy(a_i+2)


*/ 