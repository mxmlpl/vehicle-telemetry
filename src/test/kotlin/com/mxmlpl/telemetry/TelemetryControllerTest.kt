package com.mxmlpl.telemetry

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Bean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@WebMvcTest(TelemetryController::class)
class TelemetryControllerTest {

    @TestConfiguration
    class Config {
        @Bean
        fun repository(): TelemetryRepository = InMemoryTelemetryRepository()
    }

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `POST valid event returns 201 with vehicleId echoed`() {
        mockMvc.perform(
            post("/api/v1/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"vehicleId":"car-1","signal":"speed","value":87.5}""")
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.vehicleId").value("car-1"))
    }

    @Test
    fun `POST with empty vehicleId returns 400`() {
        mockMvc.perform(
            post("/api/v1/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"vehicleId":"","signal":"speed","value":87.5}""")
        )
            .andExpect(status().isBadRequest)
    }

    @Test
    fun `POST then GET returns list with one element`() {
        mockMvc.perform(
            post("/api/v1/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"vehicleId":"car-2","signal":"rpm","value":3000.0}""")
        )
            .andExpect(status().isCreated)

        mockMvc.perform(get("/api/v1/vehicles/car-2/events"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].vehicleId").value("car-2"))
    }
}
