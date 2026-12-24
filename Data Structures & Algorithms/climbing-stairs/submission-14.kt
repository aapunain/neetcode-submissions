class Solution {
    fun climbStairs(n: Int): Int {
        // val memory = IntArray(n+1).apply {
            // this[0] = 1
            // this[1] = 2
        // }
        // return climbInternal(n, memory)

        if(n < 3) {
            return n
        }

        // fn = fn-1 + fn-2 1 2 3

        var fn2 = 1
        var fn1 = 2

        for (i in 3..n) {
            fn1 = (fn1 + fn2).also {
                fn2 = fn1
            }
        }

        return fn1

    }

    fun climbInternal(n:Int, memory: IntArray) :Int {
        if (n < 1) {
            return 0
        }

        if (n == 1 || n == 2) {
            return n
        }

        if (memory[n-1] != 0) {
            return memory[n-1]
        }

        return (climbInternal(n-1, memory) + climbInternal(n-2, memory)).also {
            memory[n-1] = it
        }
    }
}
