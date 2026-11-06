package at.flauschigesalex.lib.base.file.env

import at.flauschigesalex.lib.base.file.ResourceManager
import at.flauschigesalex.lib.base.file.file.FileExtension
import at.flauschigesalex.lib.base.file.file.FileTypes
import at.flauschigesalex.lib.base.file.file.create
import at.flauschigesalex.lib.base.file.file.exists
import at.flauschigesalex.lib.base.file.file.write
import java.io.File

@Suppress("unused")
object Environment {
    private val file = File(".env")

    private val resourceResource = HashMap<String, String>()
    private val resourceFile = HashMap<String, String>()

    init {
        if (file.exists.not())
            file.create(FileTypes.File(FileExtension.FILE))

        read(file.readText(), true)
        read(ResourceManager(".env")?.readString(), false)
    }

    private fun read(string: String?, file: Boolean) {
        string ?: return
        
        string.split(System.lineSeparator()).mapNotNull {
            if (it.contains('=').not()) return@mapNotNull null
            
            val key = it.substringBefore('=').trim()
            val value = it.substringAfter('=').trim()
            
            return@mapNotNull key to value
        }.toMap().apply {
            if (file) resourceFile.putAll(this)
            else resourceResource.putAll(this)
        }
    }

    operator fun get(key: String) = System.getenv(key) ?: resourceResource[key] ?: resourceFile[key]
    fun getOrDefault(key: String, default: String) = get(key) ?: default
    fun getOrElse(key: String, default: () -> String) = get(key) ?: default()

    operator fun set(key: String, value: String) {
        resourceFile[key] = value
        file.write(FileTypes.File(FileExtension.ENV), resourceFile)
    }
}