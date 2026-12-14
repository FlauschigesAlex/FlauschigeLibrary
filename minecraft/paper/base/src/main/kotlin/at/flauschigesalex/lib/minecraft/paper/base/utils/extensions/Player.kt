@file:Suppress("unused")

package at.flauschigesalex.lib.minecraft.paper.base.utils.extensions

import org.bukkit.entity.Player
import kotlin.uuid.Uuid
import kotlin.uuid.toKotlinUuid

val Player.uuid : Uuid
    get() = uniqueId.toKotlinUuid()