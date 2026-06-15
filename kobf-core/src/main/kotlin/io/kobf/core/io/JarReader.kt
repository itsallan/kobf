package io.kobf.core.io

import proguard.classfile.ClassPool
import proguard.classfile.visitor.ClassPoolFiller
import proguard.io.ClassFilter
import proguard.io.ClassReader
import proguard.io.FileSource
import proguard.io.JarReader as ProguardJarReader
import java.io.File

// Reads a JAR into a ProGuard-CORE ClassPool using the streaming DataEntry pipeline:
//   FileSource → JarReader → ClassFilter → ClassReader → ClassPoolFiller
// All classes are loaded as ProgramClass (isLibrary = false) so they are mutable.
class JarReader {
    fun read(jar: File): ClassPool {
        val pool = ClassPool()
        FileSource(jar).pumpDataEntries(
            ProguardJarReader(
                false,
                ClassFilter(
                    ClassReader(false, false, false, false, null, ClassPoolFiller(pool))
                )
            )
        )
        return pool
    }
}
