class Solution {
    fun trap(height: IntArray): Int {
        // return trapDoubleTraversal(height)
        return trapSpace1TwoPointer(height)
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
        if(height.size <= 2) {
            return 0
        }


        var l = 1
        var r = height.size - 2
        var leftMax = height[0]
        var rightMax = height[height.size - 1]
        var res = 0

        while (l <= r) {
            if (leftMax < rightMax) {
                res += (leftMax - height[l]).let{
                    if(it > 0) it else 0
                }
                leftMax = maxOf(leftMax, height[l])
                l++
            } else {
                res += (rightMax - height[r]).let{
                    if(it > 0) it else 0
                }
                rightMax = maxOf(rightMax, height[r])
                r--
            }
        }
        return res
    }
}
