@file:Suppress("unused")

package at.flauschigesalex.lib.base.time.extensions

import kotlin.time.Clock
import kotlin.time.Instant

/**
 * @since 2.1.0
 */
companion fun Instant.now(): Instant = Clock.System.now()