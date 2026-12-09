package com.mxmlpl.telemetry

import jakarta.validation.constraints.NotBlank
import java.time.Instant

data class TelemetryEvent(
    @field:NotBlank val vehicleId: String,
    @field:NotBlank val signal: String,
    val value: Double,
    val timestamp: Instant = Instant.now()
)