class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        // brute force - n2, 1

        // sorted - nlogn, n

        // hashmap - n, n

        val imap = mutableMapOf<Int, Int>()
        
        for (i in nums.indices) {
            if(target - nums[i] in imap) {
                return intArrayOf(imap[target - nums[i]]!!, i)
            } 
            imap[nums[i]] = i
        }

        return intArrayOf()

    }

}
