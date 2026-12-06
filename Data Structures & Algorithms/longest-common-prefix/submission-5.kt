class Solution {
    fun longestCommonPrefix(strs: Array<String>): String {  
        // trie is over engineering for it
  if (strs.isEmpty()) {
            return ""
        }
        
        if(strs.size == 1){
            return strs[0]
        }
        
        val first = strs[0]
        
        
        
        for (i in first.indices) {
            strs.forEach {
                if(i >= it.length || it[i] != first[i]) {
                    return first.substring(0, i)
                }
            }
        }
        return first

    }
}
