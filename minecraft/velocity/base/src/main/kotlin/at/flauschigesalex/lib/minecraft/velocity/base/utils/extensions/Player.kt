@file:Suppress("unused")

package at.flauschigesalex.lib.minecraft.velocity.base.utils.extensions

import com.velocitypowered.api.proxy.Player
import kotlin.uuid.Uuid
import kotlin.uuid.toKotlinUuid

val Player.uuid : Uuid
    get() = uniqueId.toKotlinUuid()