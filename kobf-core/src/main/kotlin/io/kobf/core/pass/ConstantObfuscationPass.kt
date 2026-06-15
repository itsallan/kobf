package io.kobf.core.pass

import io.kobf.core.config.KobfConfig
import proguard.classfile.ClassPool

class ConstantObfuscationPass : ObfuscationPass {
    override val name = "constant-obfuscation"
    override fun apply(classPool: ClassPool, config: KobfConfig): Unit = TODO("Not yet implemented")
}
