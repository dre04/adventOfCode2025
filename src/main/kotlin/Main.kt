package org.example

import java.io.File

const val inputPath = "src/main/resources/input.txt"
var dial = 50
var zeroCount = 0

fun main() {
    println(" Password is ${findPassword()}")
}

fun findPassword( input: File = File(inputPath)):Int {
    input.forEachLine {
        dial = turnDial(dial, it)
        if (dial == 0) zeroCount++
        println("The dial is rotated $it to point at $dial.")
        require(dial >= 0)
    }
    return zeroCount
}

fun turnDial(dial: Int, line: String): Int {
    val direction = line.subSequence(0, 1)
    val clicks = line.substring(1).toInt()

    return when (direction) {
        "R" -> turnRight(dial, clicks)
        "L" -> turnLeft(dial, clicks)
        else -> throw IllegalArgumentException()
    }
}

fun turnRight(dial: Int, clicks: Int): Int {
    val result = dial + clicks
    return if (result > 99) result.mod(100) else result
}

fun turnLeft(dial: Int, clicks: Int): Int {
    val result = dial - clicks
    return if (result < 0) result.mod(100) else result
}