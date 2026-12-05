// Solution by Jaldhar H. Vyas <jaldhar@braincells.com>
// Copyright (C) 2026, Consolidated Braincells Inc.  All rights reserved.
// "Do What Thou Wilt" shall be the whole of the license.

fun main() {

    fun minimum(line: String): Int {
        val chars  = line.toCharArray()

        for (n in 1 .. chars.size) {
            var valid = true

            for (i in 0 .. n) {
                var known = mutableSetOf<Char>()

                for ((j, char) in chars.withIndex()) {
                    if (j % n != i) {
                        continue
                    }

                    if (char == '?') {
                        continue
                    }

                    known.add(char)
                }

                if (known.size > 1) {
                    valid = false
                    break
                }
            }

            if (valid) {
                return n
            }
        }

        return 1
    }

    fun part1(input: List<String>): Int {
        var result = 0

        for (line in input) {
            result += minimum(line)
        }

        return result
    }

    fun part2(input: List<String>): Int {

        return minimum(input.joinToString(""))
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day03_test.txt` file:
    // val testInput = readInput("Day04_test")
    // println(part1(testInput))
    // check(part1(testInput) == 1)

    // Read the input from the `src/Day04.txt` file.
    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
