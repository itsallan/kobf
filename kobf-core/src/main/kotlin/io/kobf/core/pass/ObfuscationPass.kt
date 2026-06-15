package io.kobf.core.pass

import io.kobf.core.config.KobfConfig
import proguard.classfile.ClassPool

interface ObfuscationPass {
    val name: String
    fun apply(classPool: ClassPool, config: KobfConfig)
}
