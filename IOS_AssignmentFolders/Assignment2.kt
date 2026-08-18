// Assignment 2 - Kotlin Code Challenges
// MWD3B - Android Development

fun main() {
    // quick tests to make sure everything works before I commit

    // A
    println("Encrypted 'hello' with key 1 = " + encryptString("hello", 1))
    println("Encrypted 'xyz' with key 3 = " + encryptString("xyz", 3))

    // B
    println("dusty/study anagrams? = " + areAnagrams("dusty", "study"))
    println("dusty/dust anagrams? = " + areAnagrams("dusty", "dust"))

    // C
    println("'kotlin' contains 'otli'? = " + containsSubstring("kotlin", "otli"))
    println("'kotlin' contains 'java'? = " + containsSubstring("kotlin", "java"))

    // D
    println("Longest word = " + longestWord("this assignment is pretty challenging"))
}

// A. Shifts every letter in the string by "key" positions in the alphabet
// wraps around so z + 1 = a, and it works with negative keys too
// non-letter characters (spaces, numbers, punctuation) are left as is
fun encryptString(text: String, key: Int): String {
    val result = StringBuilder()
    for (char in text) {
        if (char.isLetter()) {
            val base = if (char.isUpperCase()) 'A' else 'a'
            var offset = (char - base + key) % 26
            if (offset < 0) {
                offset += 26
            }
            result.append(base + offset)
        } else {
            result.append(char)
        }
    }
    return result.toString()
}

// B. Two words are anagrams if they have the exact same letters,
// just in a different order. Easiest way: sort the letters of both
// words and compare - if they match, it's an anagram
fun areAnagrams(word1: String, word2: String): Boolean {
    val sorted1 = word1.lowercase().toCharArray().sorted()
    val sorted2 = word2.lowercase().toCharArray().sorted()
    return sorted1 == sorted2
}

// C. Checks if "sub" shows up somewhere inside "text", without using
// String.contains(). Slides a window across text and compares
// characters one by one at each position
fun containsSubstring(text: String, sub: String): Boolean {
    if (sub.isEmpty()) return true
    if (sub.length > text.length) return false

    for (i in 0..text.length - sub.length) {
        var matched = true
        for (j in sub.indices) {
            if (text[i + j] != sub[j]) {
                matched = false
                break
            }
        }
        if (matched) {
            return true
        }
    }
    return false
}

// D. Splits the string into words on spaces, then keeps track of
// whichever word is the longest as we go through the list
fun longestWord(text: String): String {
    val words = text.split(" ")
    var longest = ""
    for (word in words) {
        if (word.length > longest.length) {
            longest = word
        }
    }
    return longest
}
