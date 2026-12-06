class Solution {
    fun isAnagram(s: String, t: String): Boolean {

        if(s.length != t.length) return false
        
        val freqs = IntArray(26)

        s.forEach {c->
            freqs[c-'a']++
        }

        t.forEach{ c -> 
            freqs[c-'a']--
            if(freqs[c-'a'] <0) {
                return false
            }
        }

          // also ok
        // for (idx in 0 until s.length) {
            // freqArray[s[idx] - 'a']++
            // freqArray[t[idx] - 'a']--
        // }

        for (f in freqs) {
            if(f != 0) {
                return false
            }
        }

        return true

    }
}
