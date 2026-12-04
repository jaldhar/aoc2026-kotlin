// Solution by Jaldhar H. Vyas <jaldhar@braincells.com>
// Copyright (C) 2026, Consolidated Braincells Inc.  All rights reserved.
// "Do What Thou Wilt" shall be the whole of the license.

fun main() {
    data class Point(val x: Int, val y: Int)

    fun getPoints(input: List<String>): MutableList<Point>  {
        var grid = mutableListOf<CharArray>()
        var points = mutableListOf<Point>()

        for (line in input) {
            grid.add(line.toCharArray())
        }

        for (i in grid.indices) {
            for (j in grid[i].indices) {
                if (grid[i][j] == '#') {
                    points.add(Point(i, j))
                }
            }
        }

        return points;
    }

    fun countSquares(points: List<Point>, i: Int, all: Boolean): Int {
        var matches = 0
        val a = points[i]

        for (j in i until points.size) {
            val c = points[j]
            val diagonal = Point(c.x - a.x, c.y - a.y)

            if (diagonal.x <= 0 || diagonal.y < 0) {
                continue
            }

            val b = Point(a.x - diagonal.y, a.y + diagonal.x)
            val d = Point(b.x + diagonal.x, b.y + diagonal.y)

            if  (points.contains(b) && points.contains(d)) {
                if (all && diagonal.y == 0) {
                    matches++;
                }
                if (!all) {
                    matches++
                }
            }
        }

        return matches
    }


    fun part1(input: List<String>): Int {
        val points = getPoints(input)
        var matches = 0

        for (i in points.indices) {
            matches += countSquares(points, i, true)
        }

        return matches
    }

    fun part2(input: List<String>): Int {
        val points = getPoints(input)
        var matches = 0

        for (i in points.indices) {
            matches += countSquares(points, i, false)
        }

        return matches
    }

    // Test if implementation meets criteria from the description, like:
    //check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day03_test.txt` file:
    // val testInput = readInput("Day03_test")
    // println(part1(testInput))
    // check(part1(testInput) == 2)

    // Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
