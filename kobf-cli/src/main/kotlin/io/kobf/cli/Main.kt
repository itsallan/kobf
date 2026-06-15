package io.kobf.cli

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required

class KobfCommand : CliktCommand(name = "kobf") {
    private val input  by option("--input",  help = "Input JAR").required()
    private val output by option("--output", help = "Output JAR").required()
    private val config by option("--config", help = "Rules file").required()

    override fun run() {
        TODO("Wire up Obfuscator — coming in a later step")
    }
}

fun main(args: Array<String>) = KobfCommand().main(args.toList())
