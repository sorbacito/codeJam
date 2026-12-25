package com.sorbac.adventOfCode.year2025.day

import com.sorbac.adventOfCode.util.AoCUtils
import com.sorbac.adventOfCode.util.numberOfDigits
import com.sorbac.adventOfCode.year2025.Day2025
import java.util.*
import java.util.stream.Stream
import kotlin.math.pow

class Day2 : Day2025 {
    constructor() : super(DAY)

    protected constructor(input: String?) : super(DAY, input)

    companion object {
        private val DAY: Int = Day2::class.java.getSimpleName().replaceFirst("Day".toRegex(), "").toInt()

        @JvmStatic
        fun main(args: Array<String>) {
            Day2().printParts()
            Day2(testInput1()).printPart1(1227775554L)
            Day2(testInput2()).printPart2(4174379265L)
        }

        fun getDigitRangeAsString(n: Long, x: Long, y: Long): String {
            val str = n.toString()
            require(!(x < 0 || y > str.length || x > y)) { "Invalid range" }
            return str.substring(x.toInt(), y.toInt())
        }

        @JvmStatic
        fun getDigitRangeAsInt(n: Long, x: Long, y: Long): Int {
            val rangeStr: String = getDigitRangeAsString(n, x, y)
            return rangeStr.toInt()
        }

        private fun findDivisors(n: Long): MutableList<Long?> {
            val small: MutableList<Long?> = ArrayList<Long?>()
            val large: MutableList<Long?> = ArrayList<Long?>()

            var i: Long = 1
            while (i * i <= n) {
                if (n % i == 0L) {
                    small.add(i)
                    if (i != n / i) {
                        large.add(n / i)
                    }
                }
                i++
            }

            // large currently holds divisors > sqrt(n) in descending order,
            // so reverse it to get ascending order overall
            Collections.reverse(large)
            small.addAll(large)
            return small
        }

        private fun testInput1(): String {
            return "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,\n" +
                    "1698522-1698528,446443-446449,38593856-38593862,565653-565659,\n" +
                    "824824821-824824827,2121212118-2121212124"
        }

        private fun testInput2(): String {
            return testInput1()
        }
    }

    override fun part1(): Any {
        return Stream.of(*day().split(",".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray())
            .mapToLong { line: String? ->
                val split: Array<String> =
                    line!!.replace("\n".toRegex(), "").split("-".toRegex()).dropLastWhile { it.isEmpty() }
                        .toTypedArray()
                val start: Long = split[0].toLong()
                val end: Long = split[1].toLong()
                findAllInvalidIds(start, end).sum()
            }.sum()
    }

    private fun findAllInvalidIds(start: Long, end: Long): List<Long> {
        return (start..end + 1).filter { isValid(it) }
    }

    private fun isValid(l: Long): Boolean {
        val numberOfDigits = l.numberOfDigits()
        if (numberOfDigits % 2 == 0) {
            val base = 10.0.pow(numberOfDigits.toDouble() / 2)
            val rest = l % base
            val div = l / base
            return rest == div
        }
        return false
    }

    override fun part2(): Any {
        return Stream.of(*day().split(",".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray())
            .mapToLong { line: String? ->
                val split: Array<String> =
                    line!!.replace("\n".toRegex(), "").split("-".toRegex()).dropLastWhile { it.isEmpty() }
                        .toTypedArray()
                val start: Long = split[0].toLong()
                val end: Long = split[1].toLong()
                val allInvalidIds2 = findAllInvalidIds2(start, end)
                allInvalidIds2.sum()
            }.sum()
    }

    fun findAllInvalidIds2(start: Long, end: Long): List<Long> {
        return (start..end + 1).filter { isValid2(it) }
    }

    private fun isValid2(l: Long): Boolean {
        val numberOfDigits = AoCUtils.numberOfDigits(l)
        val divisors = findDivisors(numberOfDigits.toLong())
        divisors.remove(1L)
        return divisors.stream().anyMatch { div: Long? ->
            val groupSize = (numberOfDigits / div!!).toInt()
            for (i in 0..<div - 1) {
                val first: Int = getDigitRangeAsInt(l, i * groupSize, (i + 1) * groupSize)
                val second: Int = getDigitRangeAsInt(l, (i + 1) * groupSize, (i + 2) * groupSize)
                if (first != second) {
                    return@anyMatch false
                }
            }
            true
        }
    }
}
