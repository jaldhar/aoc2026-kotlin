// Solution by Jaldhar H. Vyas <jaldhar@braincells.com>
// Copyright (C) 2026, Consolidated Braincells Inc.  All rights reserved.
// "Do What Thou Wilt" shall be the whole of the license.

fun main() {
    fun countIds(input: List<String>) : MutableMap<Int, Int> {
        var count = mutableMapOf<Int, Int>()

        for (line in input) {
            var k = line.toInt() 
            count[k] = (count[k] ?: 0) + 1
        }

        return count;
    }

    fun part1(input: List<String>): Int {
        val count = countIds(input) 
        return count
            .keys
            .toList()
            .sortedWith(compareBy<Int> { count[it] }.reversed() )
            .slice(0..2)
            .reduce {acc, next -> acc * next}
    }

    fun part2(input: List<String>): Int {
        val count = countIds(input) 
        return count
            .keys
            .toList()
            .sortedWith(compareBy<Int> { count[it] } )
            .slice(0..2)
            .reduce {acc, next -> acc * next}
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    // val testInput = readInput("Day01_test")
    // check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
