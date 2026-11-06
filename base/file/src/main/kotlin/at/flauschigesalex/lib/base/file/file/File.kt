@file:Suppress("unused")

package at.flauschigesalex.lib.base.file.file

import java.io.File
import at.flauschigesalex.lib.base.file.file.FileTypes.File as LibFile

/**
 * Purges the file or directory.
 */
fun File.purge(): Boolean? {
    if (this.exists().not()) return null
    return runCatching { this.delete() || this.deleteRecursively() }.getOrDefault(false)
}

/**
 * @return Whether the file or directory exists.
 */
val File.exists: Boolean
    get() = this.exists()

/**
 * @return Whether the file is readable.
 */
val File.isReadable: Boolean
    get() = this.exists && this.isFile && this.canRead()

/**
 * @return Whether the file is writable.
 */
val File.isWritable: Boolean
    get() = this.isReadable && this.canWrite()

/**
 * Creates the file or directory.
 * @see FileTypes
 */
fun File.create(type: FileType): File? = runCatching { type.create(this) }.fold({ this }, { null })

/**
 * Creates the file and writes the content.
 * @see LibFile
 * @see FileTypes
 */
fun <C: Any> File.create(type: LibFile<C>, write: C? = null): File? = runCatching {
    type.create(this) && (write?.let { this.write(type, it) } ?: true)
}.fold({ this }, { null })

/**
 * Writes the content of a file.
 * @see LibFile
 */
fun <C: Any> File.write(type: LibFile<C>, write: C) = runCatching {
    type.extension.writer(this, write)
}.isSuccess

/**
 * Copies the file or directory to another location.
 */
fun File.copy(to: File): File? = runCatching { 
    this.copyRecursively(to)
    return@runCatching this
}.getOrNull()

/**
 * Lists the files and directories in this directory.
 */
val File.listFiles: List<File>
    get() = this.listFiles()?.toList() ?: emptyList()

/**
 * Lists the file and directory paths in this directory.
 */
val File.list: List<String>
    get() = this.list()?.toList() ?: emptyList()