package com.example.demoJan_api.controller;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demoJan_api.service.JanitorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(JanitorController.class)
class JanitorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JanitorService service;

    @Test
    void validRequestReturnsTrips() throws Exception {
        when(service.minTrips(anyList())).thenReturn(3);

        mockMvc.perform(post("/api/janitor/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"weights\":[1.01,1.99,2.5,1.5,1.5]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.bags").value(5))
                .andExpect(jsonPath("$.trips").value(3));
    }

    @Test
    void weightOutOfRangeReturns400() throws Exception {
        mockMvc.perform(post("/api/janitor/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"weights\":[0.5,3.5]}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Validation failed"));
    }

    @Test
    void emptyListReturns400() throws Exception {
        mockMvc.perform(post("/api/janitor/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"weights\":[]}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void tooManyDecimalPlacesReturns400() throws Exception {
        mockMvc.perform(post("/api/janitor/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"weights\":[1.505]}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void missingBodyReturns400() throws Exception {
        mockMvc.perform(post("/api/janitor/trips")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}