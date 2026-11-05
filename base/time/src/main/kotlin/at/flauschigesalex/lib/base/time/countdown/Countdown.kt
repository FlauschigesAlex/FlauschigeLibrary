package at.flauschigesalex.lib.base.time.countdown

import at.flauschigesalex.lib.base.time.TimeHandler
import at.flauschigesalex.lib.base.time.countdown.CountdownFormat.Companion.default
import java.time.Duration

@Suppress("unused")
@Deprecated("Legacy countdown implementation", ReplaceWith("Duration.format(DurationFormatter)", "kotlin.time.Duration"))
fun Duration.toCountdown(formatter: CountdownFormat = default): String {
    return formatter.format(this)
}

@Suppress("unused")
@Deprecated("Legacy countdown implementation", ReplaceWith("Duration.format(DurationFormatter)", "kotlin.time.Duration"))
object Countdown {

    /**
     * Creates a countdown with the current time as start.
     * @see [CountdownFormat]
     */
    @Deprecated("Legacy countdown implementation", ReplaceWith("Duration.format(DurationFormatter)", "kotlin.time.Duration"))
    fun nowUntil(end: TimeHandler, formatter: CountdownFormat = default): String {
        return TimeHandler.now().toCountdown(end, formatter)
    }

    /**
     * @see [CountdownFormat]
     */
    @Deprecated("Legacy countdown implementation", ReplaceWith("Duration.format(DurationFormatter)", "kotlin.time.Duration"))
    fun create(start: TimeHandler, end: TimeHandler, formatter: CountdownFormat = default): String {
        return start.toCountdown(end, formatter)
    }

    /**
     * @see [Duration.toCountdown]
     * @see [CountdownFormat]
     */
    @Deprecated("Legacy countdown implementation", ReplaceWith("Duration.format(DurationFormatter)", "kotlin.time.Duration"))
    fun create(duration: Duration, formatter: CountdownFormat = default): String {
        return formatter.format(duration)
    }
}