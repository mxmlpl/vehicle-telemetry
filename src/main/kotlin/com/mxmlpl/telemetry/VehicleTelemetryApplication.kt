package com.mxmlpl.telemetry

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class VehicleTelemetryApplication

fun main(args: Array<String>) {
	runApplication<VehicleTelemetryApplication>(*args)
}
