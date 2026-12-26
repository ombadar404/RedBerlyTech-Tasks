package com.campus.parking;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ParkingController.class)
class ParkingControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ParkingService parkingService;

    @Test
    void returnsAvailability() throws Exception {
        when(parkingService.availability(7L))
                .thenReturn(Optional.of(new ZoneAvailability(7L, 10, 4)));

        mockMvc.perform(get("/parking/zones/7/availability"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.zoneId").value(7))
                .andExpect(jsonPath("$.total").value(10))
                .andExpect(jsonPath("$.free").value(4));
        verify(parkingService).availability(7L);
    }

    @Test
    void returnsNotFoundForAbsentZone() throws Exception {
        when(parkingService.availability(9L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/parking/zones/9/availability"))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectsInvalidIdsWithoutCallingService() throws Exception {
        for (String id : new String[] {"0", "-1", "abc", "9223372036854775808"}) {
            mockMvc.perform(get("/parking/zones/{id}/availability", id))
                    .andExpect(status().isBadRequest());
        }
        verifyNoInteractions(parkingService);
    }
}
