@file:Suppress("unused", "DeprecatedCallableAddReplaceWith")

package at.flauschigesalex.lib.base.file

import java.io.File
import java.io.InputStream

@Suppress("MemberVisibilityCanBePrivate", "DEPRECATION")
@Deprecated("Replaced with file extensions.")
class FileManager(val file: File) : DataManager(file.toURI()) {

    @Deprecated("Replaced with file extensions.")
    constructor(path: String) : this(File(path))
    @Deprecated("Replaced with file extensions.")
    constructor(parent: File?, path: String) : this(File(parent, path))
    @Deprecated("Replaced with file extensions.")
    constructor(parent: FileManager?, path: String) : this(parent?.file, path)

    @Deprecated("Replaced with file extensions.")
    fun createFile(): File? = runCatching {
        if (file.exists())
            return@runCatching file.takeIf { it.isFile }

        val parent = file.parentFile
        if (parent != null && !parent.isDirectory && !parent.mkdirs() && !parent.isDirectory)
            return@runCatching null

        if (!file.createNewFile() && !file.isFile)
            return@runCatching null

        file.takeIf { it.isFile }
    }.getOrNull()
    
    @Deprecated("Replaced with file extensions.")
    fun createDirectory(): File? = runCatching {
        if (!file.isDirectory && !file.mkdirs() && !file.isDirectory)
            return@runCatching null

        file.takeIf { it.isDirectory }
    }.getOrNull()

    @Deprecated("Replaced with file extensions.")
    override fun readStream(): InputStream? = runCatching {
        file.inputStream()
    }.getOrNull()

    @Deprecated("Replaced with file extensions.")
    fun write(obj: Any): Boolean {
        return write(obj.toString().toByteArray())
    }
    @Deprecated("Replaced with file extensions.")
    fun write(stream: InputStream): Boolean {
        return this.write(stream.readAllBytes())
    }
    @Deprecated("Replaced with file extensions.")
    fun write(bytes: ByteArray): Boolean {
        if (!this.isWritable)
            return false

        runCatching { 
            file.writeBytes(bytes)
            return true
        }
        return false
    }

    @Deprecated("Replaced with file extensions.")
    private fun delete(file: File): Boolean? {
        if (!file.exists())
            return null

        return file.delete() || file.deleteRecursively()
    }

    @Deprecated("Replaced with file extensions.")
    fun delete(): Boolean? {
        return this.delete(file)
    }

    @Deprecated("Replaced with file extensions.")
    fun move(newFile: File): Boolean {
        return file.renameTo(newFile)
    }
    @Deprecated("Replaced with file extensions.")
    fun copy(newFile: File): File? {
        val success = file.copyRecursively(newFile, overwrite = true)
        return if (success) newFile else null
    }

    @Deprecated("Replaced with file extensions.")
    val exists: Boolean
        get() = file.exists()
    @Deprecated("Replaced with file extensions.")
    override val isReadable: Boolean
        get() = exists && file.isFile && file.canRead()
    @Deprecated("Replaced with file extensions.")
    override val isWritable: Boolean
        get() = isReadable && file.canWrite()

    @Deprecated("Replaced with file extensions.")
    val listFiles: List<FileManager> 
        get() = file.listFiles.map { FileManager(it) }

    override fun toString(): String {
        return file.toString()
    }
}

@Deprecated("Legacy Codeblock", ReplaceWith("file.listFiles"))
val File.listFiles: List<File>
    get() = this.listFiles()?.toList() ?: emptyList()

@Deprecated("Legacy Codeblock", ReplaceWith("file.list"))
val File.list: List<String>
    get() = this.list()?.toList() ?: emptyList()