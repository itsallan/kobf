package io.kobf.core.pass

import io.kobf.core.config.KobfConfig
import proguard.classfile.ClassPool

// A pass that makes no changes to the class pool. Used to exercise the pipeline
// plumbing in tests without any real transformation logic in play.
class NoOpPass : ObfuscationPass {
    override val name = "no-op"
    override fun apply(classPool: ClassPool, config: KobfConfig) = Unit
}
