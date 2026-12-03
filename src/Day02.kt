// Solution by Jaldhar H. Vyas <jaldhar@braincells.com>
// Copyright (C) 2026, Consolidated Braincells Inc.  All rights reserved.
// "Do What Thou Wilt" shall be the whole of the license.

fun main() {

    fun travel(instructions: List<Char>): Int {
        var position = 0
        var current: Char = 'r'
        val colors = listOf('r', 'o', 'y', 'g', 'b', 'v')

        for (instruction in instructions) {
            if (instruction == current) {
                position += 6
            } else {
                while (colors[position % 6] != instruction) {
                    position++
                } 
            }
            current = instruction
        }

        return position
    }

    fun part1(input: List<String>): Int {
        val instructions = input[0].toList()
        return travel(instructions)
    }

    fun part2(input: List<String>): Int {
        var weight = mapOf(
            'o' to 1,
            'y' to 2,
            'g' to 3,
            'b' to 4,
            'v' to 5,
            'r' to 6
        )
        val instructions = input[0].toList()
            .sortedWith(compareBy<Char> { weight[it] }.reversed() )
        return travel(instructions)
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    // val testInput = readInput("Day02_test")
    // check(part1(testInput) == 1)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
