/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun invertTree1(root: TreeNode?): TreeNode? {
        root ?: return null

        val left = invertTree(root?.left)
        val right = invertTree(root?.right)
        root?.left = root?.right
        root?.right = root?.left
        return root
    }

    fun invertTree(root: TreeNode?): TreeNode? {
        root ?: return null

        val left = invertTree(root?.left)
        val right = invertTree(root?.right)
        root?.left = right
        root?.right = left
        return root
    }
}
