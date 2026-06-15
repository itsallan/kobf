package io.kobf.core

import io.kobf.core.config.KobfConfig
import io.kobf.core.fixtures.Fixture
import io.kobf.core.io.JarReader
import io.kobf.core.pass.NoOpPass
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import proguard.classfile.Clazz
import proguard.classfile.ClassPool
import proguard.classfile.visitor.ClassVisitor
import java.io.File
import java.io.FileOutputStream
import java.net.URLClassLoader
import java.util.jar.JarEntry
import java.util.jar.JarOutputStream

class ObfuscatorTest {

    private val reader = JarReader()

    @Test
    fun `no-op pipeline preserves the full class set`() {
        val inputJar  = buildFixtureJar()
        val outputJar = tempJar("kobf-noop-out")

        Obfuscator(Pipeline(listOf(NoOpPass())))
            .obfuscate(inputJar, outputJar, KobfConfig())

        val inputNames  = classNames(reader.read(inputJar))
        val outputNames = classNames(reader.read(outputJar))
        assertFalse(outputNames.isEmpty(), "output JAR must contain at least one class")
        assertEquals(inputNames, outputNames, "class set must be identical after a no-op pipeline")
    }

    @Test
    fun `no-op pipeline output is loadable by the JVM`() {
        val inputJar  = buildFixtureJar()
        val outputJar = tempJar("kobf-noop-loadable")

        Obfuscator(Pipeline(listOf(NoOpPass())))
            .obfuscate(inputJar, outputJar, KobfConfig())

        URLClassLoader(arrayOf(outputJar.toURI().toURL())).use { loader ->
            for (name in classNames(reader.read(outputJar))) {
                assertDoesNotThrow("$name must be loadable after no-op pipeline") {
                    loader.loadClass(name.replace('/', '.'))
                }
            }
        }
    }

    // ---- helpers ----

    private fun buildFixtureJar(): File {
        val resourcePath = Fixture::class.java.name.replace('.', '/') + ".class"
        val classBytes   = Fixture::class.java.classLoader
            .getResourceAsStream(resourcePath)
            ?.readBytes()
            ?: error("cannot find $resourcePath on the test classpath")

        val jar = tempJar("kobf-fixture")
        JarOutputStream(FileOutputStream(jar)).use { out ->
            out.putNextEntry(JarEntry(resourcePath))
            out.write(classBytes)
            out.closeEntry()
        }
        return jar
    }

    private fun tempJar(prefix: String): File =
        File.createTempFile(prefix, ".jar").also { it.deleteOnExit() }

    private fun classNames(pool: ClassPool): Set<String> {
        val names = mutableSetOf<String>()
        pool.classesAccept(object : ClassVisitor {
            override fun visitAnyClass(clazz: Clazz) { names.add(clazz.name) }
        })
        return names
    }
}
