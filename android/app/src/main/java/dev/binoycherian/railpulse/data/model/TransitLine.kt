package dev.binoycherian.railpulse.data.model
enum class NetworkType(val label: String) { RER("RER"), METRO("Métro") }
data class TransitLine(
    val id: String, val name: String, val network: NetworkType, val colorHex: Long,
    val startLabel: String, val endLabel: String, val intermediateStops: Int
)
