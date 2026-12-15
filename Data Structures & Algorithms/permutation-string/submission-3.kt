class Solution {
    fun checkInclusion(s1: String, s2: String): Boolean {

        if(s1.length > s2.length) {
            return false
        }

        val freq = IntArray(26)
        val has = IntArray(26)
        s1.forEach {
            freq[it - 'a']++
            has[it - 'a']++
        }

        var s = 0
        var e = 0


        while(e <= s2.length) {
            if(e - s == s1.length) {
                return true
            }
            if(e == s2.length) {
                return false
            }
            val c = s2[e] - 'a'

            if (e - s < s1.length && freq[c] > 0) {
                e++
                freq[c]--
                continue
            }

            if(freq[c] == 0) {
                if(has[c] == 0) {
                    s = e+1
                    e = e+1
                    (0..25).forEach {
                        freq[it] = has[it]
                    }
                    continue
                } else {
                    while(freq[c] == 0) {
                        freq[s2[s++] - 'a']++
                    }
                }
            }
        }
        return false
    }






















    fun checkInclusionBefore_rev1(s1: String, s2: String): Boolean {
// ours is also great , check solution last also , seems simpler
        val freq = IntArray(26)
        s1.forEach {
            freq[it - 'a'] = freq[it - 'a'] + 1
        }

        var ws = 0
        val freqCheck = IntArray(26)
        var we = 0
        // here we are shringking and xpanding window on basis of freqcheck and once size reaches same as s1 means - we got it
        while (we <= s2.length ) {
            if(we - ws == s1.length) {
                return true
            }

            if(we == s2.length) {
                return false
            }

            val char = s2[we] - 'a'
            
            if(freqCheck[char] < freq[char]) {
                freqCheck[char]++
                we++
            } else {
                if( ws < we ) {
                    freqCheck[s2[ws] - 'a']--
                    ws++
                } else {
                    ws++
                    we++
                }
            }
        }

        return false

    }
}
