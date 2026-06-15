package io.kobf.core.pass

import io.kobf.core.config.KobfConfig
import proguard.classfile.ClassPool

class ControlFlowPass : ObfuscationPass {
    override val name = "control-flow"
    override fun apply(classPool: ClassPool, config: KobfConfig): Unit = TODO("Not yet implemented")
}
