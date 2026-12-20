/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun invertTree(root: TreeNode?): TreeNode? {
        root ?: return null

        root?.left = root?.right.also {
            root?.right = root?.left
        }
        invertTree(root?.left)
        invertTree(root?.right)
        return root
    }

    fun invertTree2(root: TreeNode?): TreeNode? {
        root ?: return null

        val left = invertTree(root?.left)
        val right = invertTree(root?.right)
        root?.left = right
        root?.right = left
        return root
    }
}
