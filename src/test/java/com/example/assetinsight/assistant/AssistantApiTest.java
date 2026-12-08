package com.example.assetinsight.assistant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AssistantApiTest {
    @Autowired MockMvc mvc;
    @Test void statusReportsUnconfiguredConnector() throws Exception {
        mvc.perform(get("/api/assistant/status")).andExpect(status().isOk()).andExpect(jsonPath("$.configured").value(false));
    }
    @Test void askingWithoutConnectorReturnsHelpfulServiceUnavailable() throws Exception {
        mvc.perform(post("/api/assistant/ask").contentType(MediaType.APPLICATION_JSON).content("{\"question\":\"What is in repair?\"}"))
            .andExpect(status().isServiceUnavailable()).andExpect(jsonPath("$.detail").value(org.hamcrest.Matchers.containsString("not connected")));
    }
}
