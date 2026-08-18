// Assignment 1 - Kotlin Code Challenges
// MWD3B - Android Development

fun main() {
    // quick tests to make sure everything works before I commit
    println("Sum from 1 to 10 = " + sumUpTo(10))
    println("Factorial of 5 (iterative) = " + factorialIterative(5))
    println("Factorial of 5 (lambda) = " + factorialLambda(5))
    println("Factorial of 5 (recursive) = " + factorialRecursive(5))
}

// A. Adds all the integers from 1 up to the number the user gives us
// example: sumUpTo(5) should return 1+2+3+4+5 = 15
fun sumUpTo(max: Int): Int {
    var total = 0
    for (i in 1..max) {
        total += i
    }
    return total
}

// B. Finds the factorial of a number the "normal" way, using a loop
// example: factorialIterative(5) = 5*4*3*2*1 = 120
// using Long instead of Int because factorials get big fast
fun factorialIterative(number: Int): Long {
    var result = 1L
    for (i in 1..number) {
        result *= i
    }
    return result
}

// C. This is the same thing as B, but written as a lambda expression
// instead of a regular function. fold() takes a starting value (1L)
// and a lambda that runs for every number in the range, multiplying
// it into the running total
val factorialLambda: (Int) -> Long = { number ->
    (1..number).fold(1L) { acc, i -> acc * i }
}

// D. Same as B again, but recursive this time (function calls itself)
// base case: 1! = 1, otherwise n! = n * (n-1)!
fun factorialRecursive(number: Int): Long {
    return if (number <= 1) {
        1L
    } else {
        number * factorialRecursive(number - 1)
    }
}
