package io.kobf.core

import io.kobf.core.config.KobfConfig
import io.kobf.core.io.JarReader
import io.kobf.core.io.JarWriter
import java.io.File

class Obfuscator(private val pipeline: Pipeline) {
    fun obfuscate(input: File, output: File, config: KobfConfig) {
        val pool = JarReader().read(input)
        pipeline.run(pool, config)
        JarWriter().write(pool, output)
    }
}
