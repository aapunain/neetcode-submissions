class Solution {
    fun trap(height: IntArray): Int {
        if(height.size <= 2) {
            return 0
        }

        val leftMax = IntArray(height.size)
        val rightMax = IntArray(height.size)

        var max = 0
        for (i in height.indices) {
            leftMax[i] = max
            max = maxOf(max, height[i])
        }

        max = 0
        for (i in height.size - 1 downTo 0) {
            rightMax[i] = max
            max = maxOf(max, height[i])
        }

        var ans = 0 
        for (i in height.indices) {
            val atI = minOf(leftMax[i], rightMax[i]) - height[i]
            if(atI > 0) {
                ans = ans + atI
            }
        }

        return ans

    }
}
