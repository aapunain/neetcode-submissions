class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {

/*
        val map = mutableMapOf<String, MutableList<String>>()
        strs.forEach {str ->
            val sortedStr = str.toCharArray().sorted().joinToString("")
            map.getOrPut(sortedStr) { mutableListOf()}.add(str)
        }
*/

        val map = mutableMapOf<List<Int>, MutableList<String>>()
        
        strs.forEach {
            val list = MutableList<Int>(26) {0}
            it.forEach {c -> 
            	list[c-'a']++
            }
            map.getOrPut(list){mutableListOf<String>()}.add(it)
        }
        
        return map.values.toList()
    }
}
