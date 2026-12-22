class Solution {
    val res = mutableListOf<List<Int>>()
    val currentSelected = mutableListOf<Int>()
    var currentTotal = 0
    fun combinationSum2(candidates: IntArray, target: Int): List<List<Int>> {
        candidates.sort()
        bt(candidates, target, 0)
        return res
    }

    fun bt(candidates: IntArray, target: Int, idx:Int) {

        if (currentTotal == target) {
            res.add(currentSelected.toList())
            return
        }

        if (currentTotal > target || idx == candidates.size) {
            return
        }

        var count = 0
        for (i in idx until candidates.size) {
            if(candidates[idx] == candidates[i]) {
                count++
            } else {
                break
            }
        }

        for (c in 0..count) {
            if (currentTotal + candidates[idx] * c  > target) {
                break;
            }
            for (i in 1..c) {
                currentSelected.add(candidates[idx])
                currentTotal += candidates[idx]
            }

            bt(candidates, target, idx + count)

            for (i in 1..c) {
                currentSelected.removeLast()
                currentTotal -= candidates[idx]
            }
        }
    }
}
