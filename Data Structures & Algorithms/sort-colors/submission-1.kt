class Solution {


    fun sortColors(nums: IntArray) {
       
        // 00 111  2222
        // 11 00 11 22
        // 011 0222 0002
        
        var s = 0
        var e = nums.size -1 
        var i = 0
      
        
        while (i < nums.size && i <= e) {
            if (nums[i]==0) {
                if(nums[s] == nums[i]) {
                    s++
                } else {
                    nums.swap(i , s)
                    s++
                }
                if(s>i) {
                    i = s
                }
            } else if (nums[i]==1) {
                i++
            } else if (nums[i]==2) {
                if(nums[e] == nums[i]) {
                    e--
                } else {
                    nums.swap(i , e)
                    e--
                }

                
            }
        }
        
    }

    fun IntArray.swap(a:Int, b:Int) {
        this[a] = this[b].also {
            this[b] = this[a]
        }
    }
}
