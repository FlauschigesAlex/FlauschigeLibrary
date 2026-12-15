package at.flauschigesalex.lib.discord.listener

import net.dv8tion.jda.api.hooks.ListenerAdapter

/**
 * The base class for all Discord-listeners.
 * All classes extending this class will be automatically registered.
 */
abstract class DiscordListener : ListenerAdapter()