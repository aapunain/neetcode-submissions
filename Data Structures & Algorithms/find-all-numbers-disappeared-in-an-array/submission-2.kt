class Solution {
    fun findDisappearedNumbers(nums: IntArray): List<Int> {
        // mine is good but same in solutions is better

         // nums - 1 2 3 4 5.... n - size n
        for (i in nums.indices) {
            var n = nums[i]
            while(n != -1) {
                val t = nums[n-1] 
                nums[n-1] = -1
                n = t
            }
        }
        
        val res = mutableListOf<Int>()
        for (i in nums.indices) {
            if(nums[i] != -1) {
                res.add(i+1)
            }
        }
        return res

    }
}
