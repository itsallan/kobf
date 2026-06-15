package io.kobf.core.config

data class KobfConfig(
    val stringTargets: List<String> = emptyList(),
    val constantTargets: List<String> = emptyList(),
)
