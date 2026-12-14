package at.flauschigesalex.lib.base.time.duration

import java.util.concurrent.TimeUnit

/**
 * Used to override field visibility for a duration formatter entry.
 * @see DurationFormatter
 * 
 * @since 2.1.0
 */
@Suppress("unused")
enum class DurationFormatterDropRule(
    private val invocation: (Map<TimeUnit, Long>, DurationFormatterEntry) -> Boolean
) {
    /**
     * Hides all zero values
     */
    HIDE_ZERO({ _, [_, value, _] ->
        value <= 0
    }),

    /**
     * Hides all zero values at the end
     */
    HIDE_ZERO_END({ map, [unit, value, _] ->
        (map.isNotEmpty() && map.toList().let { list ->
            val index = list.indexOfFirst { it.first == unit }.takeIf { it != -1 }
                ?: return@let false
            
            list.drop(index).all { it.second <= 0 }
        }) && value <= 0
    }),

    /**
     * Hides all zero values at the beginning
     */
    HIDE_ZERO_BEGIN({ map, [unit, value, _] ->
        (map.isNotEmpty() && map.toList().let { list ->
            val index = list.indexOfFirst { it.first == unit }.takeIf { it != -1 }
                ?: return@let false

            list.take(index).all { it.second <= 0 }
        }) && value <= 0
    }),

    /**
     * Hides all zero values at the beginning and end
     */
    HIDE_ZERO_BEGIN_AND_END({ map, [unit, value, _] ->
        (map.isNotEmpty() && map.toList().let { list ->
            val index = list.indexOfFirst { it.first == unit }.takeIf { it != -1 }
                ?: return@let false

            list.drop(index).all { it.second <= 0 } || list.take(index).all { it.second <= 0 }
        }) && value <= 0
    }),

    /**
     * Show all values
     */
    NEVER({ _, [_, _, _] ->
        false
    }),
    ;

    /**
     * @return true if the field should be hidden
     */
    internal fun invoke(
        display: Map<TimeUnit, Long>,
        entry: DurationFormatterEntry,
    ): Boolean = invocation(display, entry)
}