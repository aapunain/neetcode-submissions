class MedianFinder {
    // also check solution approach
    val maxHeap = PriorityQueue<Int>(reverseOrder())
    val minHeap = PriorityQueue<Int>()

    // 3 4 5 1 2 3 4 8 5 4 3 2 3 1
    // max heap -- min heap
    // 1 20   25 30

    fun addNum(num: Int) {
        if(maxHeap.size == minHeap.size) {
            if(maxHeap.isEmpty() || num < maxHeap.peek()) {
                maxHeap.add(num)
            } else {
                 minHeap.add(num)
            }
        } else if (maxHeap.size > minHeap.size) {
            if(num > maxHeap.peek()) {
                minHeap.add(num)
            } else {
                minHeap.add(maxHeap.poll())
                maxHeap.add(num)
            }
        } else { // maxHeap.size < minHeap.size
            if(num <= minHeap.peek()) {
                maxHeap.add(num)
            } else {
                maxHeap.add(minHeap.poll())
                minHeap.add(num)
            }
        }
    }

    fun findMedian(): Double {
        if (maxHeap.size == minHeap.size) {
            return (maxHeap.peek().toDouble() + minHeap.peek()) / 2
        } else if (maxHeap.size > minHeap.size) {
            return maxHeap.peek().toDouble()
        } else  {
            return minHeap.peek().toDouble()
        }
    }
}
