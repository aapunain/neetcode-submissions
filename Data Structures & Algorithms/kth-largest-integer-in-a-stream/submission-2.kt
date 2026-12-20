class KthLargest(kth: Int, nums: IntArray) {
    val minHeap = PriorityQueue<Int>()
    val k = kth

    init {
        for (n in nums) {
            add(n)
        }
    }

    fun add(value: Int): Int {
        if(minHeap.size < k ) {
            minHeap.add(value)
        } else {
            if(value <= minHeap.peek()) {
                // do noting
            } else {
                minHeap.poll()
                minHeap.add(value)
            }
        }
        return minHeap.peek()
    }
}
