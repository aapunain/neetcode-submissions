class Solution {
    fun maxProfit(prices: IntArray): Int {
        if (prices.size <= 1) {
            return 0
        }

        var profit = 0
        var minPrice = prices[0]

        for (i in prices.indices) {
            if(prices[i] <= minPrice) {
                minPrice = prices[i]
                continue
            } else {
                profit = maxOf(profit, prices[i] - minPrice)
            }
        }
        return profit
    }
}
