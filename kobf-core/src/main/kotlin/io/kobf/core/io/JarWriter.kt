package io.kobf.core.io

import proguard.classfile.ClassPool
import proguard.io.DataEntryClassWriter
import proguard.io.FixedFileWriter
import proguard.io.JarWriter as ProguardJarWriter
import proguard.io.ZipWriter
import java.io.File

// Writes every ProgramClass in a ClassPool back out to a JAR file.
// Uses the DataEntry pipeline: JarWriter → ZipWriter → FixedFileWriter.
class JarWriter {
    fun write(pool: ClassPool, jar: File) {
        val writer = ProguardJarWriter(ZipWriter(FixedFileWriter(jar)))
        pool.classesAccept(DataEntryClassWriter(writer))
        writer.close()
    }
}
