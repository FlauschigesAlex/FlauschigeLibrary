@file:Suppress("unused")

package at.flauschigesalex.lib.base.time.duration

import kotlin.time.toKotlinDuration
import java.time.Duration as JDuration
import kotlin.time.Duration as KDuration

/**
 * @return A map of time units paired to their values.
 * @since 2.1.0
 */
fun JDuration.splice(formatter: DurationFormatter = DurationFormatter.DEFAULT) = this.toKotlinDuration()::splice
/**
 * @return A map of time units paired to their values.
 * @since 2.1.0
 */
fun KDuration.splice(formatter: DurationFormatter = DurationFormatter.DEFAULT) = formatter.spliced(this)

/**
 * @return A formatted string representation using the provided formatter.
 * @since 2.1.0
 */
fun JDuration.format(formatter: DurationFormatter = DurationFormatter.DEFAULT) = this.toKotlinDuration()::format
/**
 * @return A formatted string representation using the provided formatter.
 * @since 2.1.0
 */
fun KDuration.format(formatter: DurationFormatter = DurationFormatter.DEFAULT) = formatter.format(this)