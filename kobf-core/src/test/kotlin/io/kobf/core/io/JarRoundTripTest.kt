package io.kobf.core.io

import io.kobf.core.fixtures.Fixture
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

class JarRoundTripTest {

    private val reader = JarReader()
    private val writer = JarWriter()

    @Test
    fun `class set is identical after read-write round-trip`() {
        val inputJar  = buildFixtureJar()
        val outputJar = tempJar("kobf-out")

        val inputPool = reader.read(inputJar)
        val inputNames = collectNames(inputPool)
        assertFalse(inputNames.isEmpty(), "fixture JAR must contain at least one class")

        writer.write(inputPool, outputJar)

        val outputNames = collectNames(reader.read(outputJar))
        assertEquals(inputNames, outputNames, "class names must be identical after round-trip")
    }

    @Test
    fun `round-trip output is loadable by the JVM`() {
        val outputJar = tempJar("kobf-loadable")
        writer.write(reader.read(buildFixtureJar()), outputJar)

        URLClassLoader(arrayOf(outputJar.toURI().toURL())).use { loader ->
            for (name in collectNames(reader.read(outputJar))) {
                assertDoesNotThrow("$name should load without error") {
                    loader.loadClass(name.replace('/', '.'))
                }
            }
        }
    }

    // ---- helpers ----

    // Packages the compiled Fixture.class (already on the test classpath) into a temp JAR.
    // Avoids any separate compile step — we reuse what the test build already produced.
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

    // In ProGuard-CORE 9.x, visitAnyClass is the abstract root; visitProgramClass and
    // visitLibraryClass delegate to it by default.
    private fun collectNames(pool: ClassPool): Set<String> {
        val names = mutableSetOf<String>()
        pool.classesAccept(object : ClassVisitor {
            override fun visitAnyClass(clazz: Clazz) {
                names.add(clazz.name)
            }
        })
        return names
    }
}
