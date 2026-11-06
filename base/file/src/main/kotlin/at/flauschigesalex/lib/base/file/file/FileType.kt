@file:Suppress("unused")

package at.flauschigesalex.lib.base.file.file

import at.flauschigesalex.lib.base.file.json.JsonManager
import java.io.File as JavaFile

sealed class FileType(
    private val invocation: JavaFile.() -> Boolean
) {
    internal fun create(file: JavaFile) = file.invocation()
}

object FileTypes {
    /**
     * Represents a directory.
     */
    data object Directory : FileType(directory@{
        if (this.exists && this.isDirectory)
            return@directory true

        this.mkdirs()
    })

    /**
     * Represents a file.
     */
    data class File<C: Any>(
        val extension: FileExtension<C>,
    ) : FileType(file@{
        this.parentFile?.create(Directory)
        return@file this.createNewFile().also {
            extension.defaultContent?.let { default ->
                extension.writer.invoke(this, default)
            }
        }
    })
}

/**
 * Used to create and write files.
 */
data class FileExtension<C: Any>(
    val extension: String,
    internal val defaultContent: C? = null,
    internal val writer: JavaFile.(C) -> Unit,
) {
    companion object {
        val FILE = FileExtension<Any>("", null) {
            this.writeText(it.toString())
        }
        
        val ENV = FileExtension<Map<String, Any>>("env", null) { entries ->
            this.writeText(entries.map { "${it.key.trim()}=${it.value.toString().trim()}" }.joinToString(System.lineSeparator()))
        }
        val JSON = FileExtension("json", JsonManager()) {
            this.writeText(it.toString())
        }
        val TXT = FileExtension<String>("txt", null) {
            this.writeText(it)
        }
    }
}