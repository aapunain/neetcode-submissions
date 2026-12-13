class Solution {
    fun removeDuplicates(nums: IntArray): Int {
        
        if (nums.size == 1) {
            return 1
        }

        var c = 0
        var t = 1

        while(t < nums.size) {
            if(nums[t] == nums[c]) {
                t++
                continue
            }
            nums[++c] = nums[t++]
        }

        return c + 1
    }
}
