package com.mxmlpl.telemetry

import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1")
class TelemetryController(private val repository: TelemetryRepository) {

    @PostMapping("/events")
    @ResponseStatus(HttpStatus.CREATED)
    fun ingest(@Valid @RequestBody event: TelemetryEvent): TelemetryEvent {
        repository.save(event)
        return event
    }

    @GetMapping("/vehicles/{vehicleId}/events")
    fun events(@PathVariable vehicleId: String): List<TelemetryEvent> =
        repository.findByVehicle(vehicleId)
}