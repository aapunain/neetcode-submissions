class Solution {
    fun check(nums: IntArray): Boolean {
        // // can check last solution
        // if(nums.size <=2) return true

        // var i = 1
        // while (i < nums.size && nums[i] >= nums[i - 1]) {
        //     i++
        // }

        // if (i >= nums.size){
        //     return true
        // }

        // if(nums[i] > nums[0]) {
        //     return false
        // }
        // i++

        // while(i < nums.size) {
        //     if(nums[i] < nums[i-1] || nums[i] > nums[0]) {
        //         return false
        //     }
        //     i++
        // }

        // return true


        // rev 1

         // sorted and rotated
        
        if (nums.size <= 2 ) {
            return true
        }
        
        var i = 0 
        while (i + 1 < nums.size && nums[i+1] >= nums[i] ) {
            i++
        }
        
        if(i == nums.size-1) {
            return true
        }
        // till i its non-decreasing
        
        if(nums[0] < nums[nums.size - 1 ]) {
            return false
        }
        
        var j = i + 1
        while (j < nums.size ) {
            j++
            if(j < nums.size && nums[j-1] > nums[j]) {
                return false
            }
         }
        
        return true

    }
}