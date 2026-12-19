package at.flauschigesalex.lib.base.time.duration

import java.util.concurrent.TimeUnit
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.microseconds
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Duration as KDuration

/**
 * @since 2.1.0
 */
typealias DurationFormatterEntry = Triple<TimeUnit, Long, String>

/**
 * @param display A map of time units paired to their display strings.
 * @param dropRule Rules for dropping empty fields.
 * @param separator Separator between fields.
 * @param formatting Formatting function for each field.
 *
 * @since 2.1.0
 */
data class DurationFormatter(
    val display: Map<TimeUnit, String>,
    val dropRule: DurationFormatterDropRule,
    val separator: String = " ",
    val formatting: (DurationFormatterEntry) -> String = { [_, value, suffix] -> "$value$suffix" },
) {
    companion object {
        /**
         * Examples for ISO-8601 durations formatted with the default formatter:
         * - PT2H0M4.005S -> 2h 0m 4s 5ms
         * - PT24H0M3S -> 1d 0h 0m 3s
         * - PT26H -> 1d 2h
         * 
         * [DurationFormatterDropRule.HIDE_ZERO_BEGIN_AND_END]
         * 
         * Displayed fields:
         * - [TimeUnit.DAYS]
         * - [TimeUnit.HOURS]
         * - [TimeUnit.SECONDS]
         * - [TimeUnit.MILLISECONDS]
         * - [TimeUnit.NANOSECONDS]
         * 
         * @see DurationFormatterDropRule
         * @see DurationFormatter
         */
        @JvmStatic val DEFAULT_NS: DurationFormatter = DurationFormatter(mapOf(
            TimeUnit.DAYS to "d",
            TimeUnit.HOURS to "h",
            TimeUnit.MINUTES to "m",
            TimeUnit.SECONDS to "s",
            TimeUnit.MILLISECONDS to "ms",
            TimeUnit.NANOSECONDS to "ns",
        ), DurationFormatterDropRule.HIDE_ZERO_BEGIN_AND_END)
        
        /**
         * Examples for ISO-8601 durations formatted with the default formatter:
         * - PT2H0M4.005S -> 2h 0m 4s 5ms
         * - PT24H0M3S -> 1d 0h 0m 3s
         * - PT26H -> 1d 2h
         * 
         * [DurationFormatterDropRule.HIDE_ZERO_BEGIN_AND_END]
         * 
         * Displayed fields:
         * - [TimeUnit.DAYS]
         * - [TimeUnit.HOURS]
         * - [TimeUnit.SECONDS]
         * - [TimeUnit.MILLISECONDS]
         * 
         * @see DurationFormatterDropRule
         * @see DurationFormatter
         */
        @JvmStatic val DEFAULT: DurationFormatter = DurationFormatter(mapOf(
            TimeUnit.DAYS to "d",
            TimeUnit.HOURS to "h",
            TimeUnit.MINUTES to "m",
            TimeUnit.SECONDS to "s",
            TimeUnit.MILLISECONDS to "ms",
        ), DurationFormatterDropRule.HIDE_ZERO_BEGIN_AND_END)
    }

    /**
     * @return A map of time units paired to their values.
     */
    fun spliced(
        duration: KDuration
    ): Map<TimeUnit, Long> {
        var durationToDisplay = duration
        val entries = mutableMapOf<TimeUnit, Long>()
        
        if (TimeUnit.DAYS.isVisible) {
            val value = durationToDisplay.inWholeDays
            entries[TimeUnit.DAYS] = value
            durationToDisplay -= value.days
        }
        if (TimeUnit.HOURS.isVisible) {
            val value = durationToDisplay.inWholeHours
            entries[TimeUnit.HOURS] = value
            durationToDisplay -= value.hours
        }
        if (TimeUnit.MINUTES.isVisible) {
            val value = durationToDisplay.inWholeMinutes
            entries[TimeUnit.MINUTES] = value
            durationToDisplay -= value.minutes
        }
        if (TimeUnit.SECONDS.isVisible) {
            val value = durationToDisplay.inWholeSeconds
            entries[TimeUnit.SECONDS] = value
            durationToDisplay -= value.seconds
        }
        if (TimeUnit.MILLISECONDS.isVisible) {
            val value = durationToDisplay.inWholeMilliseconds
            entries[TimeUnit.MILLISECONDS] = value
            durationToDisplay -= value.milliseconds
        }
        if (TimeUnit.MICROSECONDS.isVisible) {
            val value = durationToDisplay.inWholeMicroseconds
            entries[TimeUnit.MICROSECONDS] = value
            durationToDisplay -= value.microseconds
        }
        if (TimeUnit.NANOSECONDS.isVisible) {
            val value = durationToDisplay.inWholeNanoseconds
            entries[TimeUnit.NANOSECONDS] = value
        }
        
        return entries
    }

    /**
     * @return A formatted string representation of the given duration.
     */
    fun format(duration: KDuration): String {
        val entries = spliced(duration)
        
        var str = ""
        
        this.display.entries.forEach { (unit, display) ->
            val value = entries[unit] ?: 0
            val entry = Triple(unit, value, display)
            
            if (dropRule.invoke(entries, entry))
                return@forEach

            if (str.isNotBlank())
                str += separator
            
            str += formatting(entry)
        }
        
        return str
    }
    
    private val TimeUnit.isVisible: Boolean
        get() = display.containsKey(this)
}