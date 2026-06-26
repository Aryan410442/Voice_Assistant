package com.example.llama.util

data class ParsedTime(
    val hour: Int,
    val minute: Int
)

object TimeParser {

    fun parse(time: String): ParsedTime {

        val normalizedTime =
            time.lowercase()
                .replace(".", "")
                .replace(" ", "")

        val regex =
            Regex("(\\d{1,2}):(\\d{2})(am|pm)?")

        val match =
            regex.find(normalizedTime)
                ?: return ParsedTime(0, 0)

        var hour =
            match.groupValues[1].toInt()

        val minute =
            match.groupValues[2].toInt()

        val meridian =
            match.groupValues[3]

        if (meridian == "pm" && hour < 12)
            hour += 12

        if (meridian == "am" && hour == 12)
            hour = 0

        return ParsedTime(
            hour,
            minute
        )
    }
}
