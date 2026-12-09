package com.mxmlpl.telemetry

import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

interface TelemetryRepository {
    fun save(event: TelemetryEvent)
    fun findByVehicle(vehicleId: String): List<TelemetryEvent>
}

@Repository
class InMemoryTelemetryRepository : TelemetryRepository {
    private val store = ConcurrentHashMap<String, CopyOnWriteArrayList<TelemetryEvent>>()

    override fun save(event: TelemetryEvent) {
        store.computeIfAbsent(event.vehicleId) { CopyOnWriteArrayList() }.add(event)
    }

    override fun findByVehicle(vehicleId: String): List<TelemetryEvent> =
        store[vehicleId]?.toList() ?: emptyList()
}