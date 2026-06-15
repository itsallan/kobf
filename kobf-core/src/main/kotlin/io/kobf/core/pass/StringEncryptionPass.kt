package io.kobf.core.pass

import io.kobf.core.config.KobfConfig
import proguard.classfile.ClassPool

class StringEncryptionPass(private val key: Int = 0xAB) : ObfuscationPass {
    override val name = "string-encryption"
    override fun apply(classPool: ClassPool, config: KobfConfig): Unit = TODO("Not yet implemented")
}
