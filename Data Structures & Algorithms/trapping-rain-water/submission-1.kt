class Solution {
    fun trap(height: IntArray): Int {
        return trapDoubleTraversal(height)
    }
    fun trapDoubleTraversal(height: IntArray): Int {
        if(height.size <= 2) {
            return 0
        }

        // refer two pointer solution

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

    fun trapSpace1TwoPointer(height: IntArray): Int {
        if (height.isEmpty()) return 0

        var l = 0
        var r = height.size - 1
        var leftMax = height[l]
        var rightMax = height[r]
        var res = 0

        while (l < r) {
            if (leftMax < rightMax) {
                l++
                leftMax = maxOf(leftMax, height[l])
                res += leftMax - height[l]
            } else {
                r--
                rightMax = maxOf(rightMax, height[r])
                res += rightMax - height[r]
            }
        }
        return res
    }
}
