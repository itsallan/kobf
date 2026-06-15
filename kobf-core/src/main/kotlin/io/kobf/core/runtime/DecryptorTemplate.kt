package io.kobf.core.runtime

// This whole object is copied into the target app at obfuscation time.
// It must stay dependency-free — it runs on the user's device, not in the tool.
object DecryptorTemplate {
    @JvmStatic
    fun decrypt(data: ByteArray, key: Int): String {
        val out = ByteArray(data.size)
        for (i in data.indices) {
            // Position-dependent key so identical strings don't encrypt to the same bytes.
            out[i] = (data[i].toInt() xor (key + i)).toByte()
        }
        return String(out, Charsets.UTF_8)
    }
}