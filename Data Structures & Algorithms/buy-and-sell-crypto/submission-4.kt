class Solution {
    fun maxProfit(prices: IntArray): Int {
        if (prices.size <= 1) {
            return 0
        }

        var profit = 0
        var minPrice = prices[0]

        for (p in prices) {
            if(p <= minPrice) {
                minPrice = p
                continue
            } else {
                profit = maxOf(profit, p - minPrice)
            }
        }
        return profit
    }
}
