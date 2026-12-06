import java.util.Queue

// Solution by Jaldhar H. Vyas <jaldhar@braincells.com>
// Copyright (C) 2026, Consolidated Braincells Inc.  All rights reserved.
// "Do What Thou Wilt" shall be the whole of the license.

fun main() {

    data class QueueItem (val n: Int, val level: Int)

    fun makeOperations(instructions: List<String>): Map <String, (Int) -> Int> {
        var operations = mutableMapOf<String, (Int) -> Int> ()
        var pattern: Any

        for (instruction in instructions) {
            pattern = Regex("""\[ (?<a>\d+) \]""", RegexOption.COMMENTS)
            if (pattern.matches(instruction)) {
                val (a) = pattern.find(instruction)!!.destructured
                operations[instruction] = { n -> (n.toString() + a).toInt() }
            }

            pattern = Regex("""\[\* (?<a>\d+) \]""", RegexOption.COMMENTS)
            if (pattern.matches(instruction)) {
                val (a) = pattern.find(instruction)!!.destructured
                operations[instruction] = { n -> n * a.toInt() }
            }

            pattern = Regex("""\[/ (?<a>\d+) \]""", RegexOption.COMMENTS)
            if (pattern.matches(instruction)) {
                val (a) = pattern.find(instruction)!!.destructured
                operations[instruction] = { n -> n / a.toInt() }
            }

            pattern = Regex("""\[ (?<a>\d+) -> (?<b>\d+) \]""", RegexOption.COMMENTS)
            if (pattern.matches(instruction)) {
                val (a, b) = pattern.find(instruction)!!.destructured
                operations[instruction] = { n ->
                    var temp = n.toString().replace(a, b)
                    temp.toInt()
                }
            }

            pattern = Regex("""\[oct\]""")
            if (pattern.matches(instruction)) {
                operations[instruction] = { n ->
                    var temp = n.toString(8)
                    temp.toInt()
                }
            }

            pattern = Regex("""\[bksp\]""")
            if (pattern.matches(instruction)) {
                operations[instruction] = { n ->
                    var temp = n.toString().dropLast(1)
                    if (temp.isEmpty()){ 0 } else { temp.toInt() }
                }
            }
        }

        return operations
    }

    fun findSum(operations: Map<String, (Int) -> Int>, maxLevel: Int = 0): Int {
        var numbers = mutableSetOf<Int>()

        numbers.add(0)
        val n = 0
        val level = 0
        var q = mutableListOf<QueueItem>()
        q.add (QueueItem(n, level))

        while ( q.isNotEmpty() ) {
            val (n, level) = q.removeFirst()
            if (maxLevel != 0 && level == maxLevel) {
                continue
            }

            for (op in operations.values) {
                val nextn = op(n)

                if (numbers.contains(nextn)) {
                    continue
                }

                if(nextn > 9_999) {
                    continue
                }

                numbers.add(nextn)
                q.add (QueueItem(nextn, level + 1))
            }
        }

        return numbers.sum()
    }

    fun part1(input: List<String>): Int {
        val buttons = input[0].split(" ")
        val operations = makeOperations(buttons)
        return findSum(operations, 3)
    }

    fun part2(input: List<String>): Int {
        val buttons = input[0].split(" ")
        val operations = makeOperations(buttons)
        return findSum(operations)
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day05_test.txt` file:
    // val testInput = readInput("Day05_test")
    // check(part1(testInput) == 1)

    // Read the input from the `src/Day05.txt` file.
    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
