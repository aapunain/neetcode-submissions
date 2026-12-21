/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    // check solutions - particularly - 2nd , mine is also ok but it giving Stackoverflow , veery rec can give stackoverflow depending on input - in that case best is iterative approach
    fun isValidBST(root: TreeNode?): Boolean {
        root ?: return true
        return isValid(root).first
    }

    fun isValid(root: TreeNode) : Triple<Boolean, Int, Int> { // is valid, min, max
        if (root.left == null && root.right == null) {
            return Triple(true, root.`val`, root.`val`)
        }

        val left = root.left?.let { isValid(it) }

        if (left?.first == false) {
            return Triple(false, 0, 0)
        }

        val right = root.right?.let { isValid(it) }

        if (right?.first == false) {
            return Triple(false, 0, 0)
        }

        val isValid = if((left != null && root.`val` <= left.third) ||
            (right != null && root.`val` >= right.second)) {
            false
        } else {
            true
        }

        return Triple (
            isValid,
            minOf(root.`val`, left?.second ?: Int.MAX_VALUE, right?.second ?: Int.MAX_VALUE),
            maxOf(root.`val`, left?.third ?: Int.MIN_VALUE, right?.third ?: Int.MIN_VALUE)
        )
    }
}
