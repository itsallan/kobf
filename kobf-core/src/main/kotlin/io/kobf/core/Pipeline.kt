package io.kobf.core

import io.kobf.core.config.KobfConfig
import io.kobf.core.pass.ObfuscationPass
import proguard.classfile.ClassPool

class Pipeline(private val passes: List<ObfuscationPass>) {
    fun run(classPool: ClassPool, config: KobfConfig) {
        passes.forEach { it.apply(classPool, config) }
    }
}
