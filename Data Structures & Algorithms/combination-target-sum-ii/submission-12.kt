class Solution {
    val res = mutableListOf<List<Int>>()
    val currentSelected = mutableListOf<Int>()

    fun combinationSum2(candidates: IntArray, target: Int): List<List<Int>> {
        candidates.sort()
        bt(candidates, target, 0)
        return res
    }

    fun bt(candidates: IntArray, target: Int, idx:Int) {

        if (target == 0) {
            res.add(currentSelected.toList())
            return
        }

        if (target < 0 || idx == candidates.size) {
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
            if (target < candidates[idx] * c) {
                break;
            }
            repeat(c) {
                currentSelected.add(candidates[idx])
            }

            bt(candidates, target - candidates[idx] * c, idx + count)

            repeat(c) {
                currentSelected.removeLast()
            }
        }
    }
}
