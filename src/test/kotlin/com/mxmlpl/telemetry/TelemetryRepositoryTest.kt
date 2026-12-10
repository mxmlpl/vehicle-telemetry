package com.mxmlpl.telemetry

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TelemetryRepositoryTest {

    private val repository = InMemoryTelemetryRepository()

    @Test
    fun `saved event is returned for its own vehicleId`() {
        val event = TelemetryEvent(vehicleId = "car-1", signal = "speed", value = 87.5)
        repository.save(event)

        val results = repository.findByVehicle("car-1")

        assertEquals(1, results.size)
        assertEquals("car-1", results[0].vehicleId)
        assertEquals("speed", results[0].signal)
        assertEquals(87.5, results[0].value)
    }

    @Test
    fun `events are not returned for a different vehicleId`() {
        val event = TelemetryEvent(vehicleId = "car-1", signal = "speed", value = 87.5)
        repository.save(event)

        val results = repository.findByVehicle("car-2")

        assertTrue(results.isEmpty())
    }

    @Test
    fun `unknown vehicleId returns empty list`() {
        val results = repository.findByVehicle("unknown")

        assertTrue(results.isEmpty())
    }
}
