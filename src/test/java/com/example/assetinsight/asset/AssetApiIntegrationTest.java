package com.example.assetinsight.asset;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AssetApiIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Autowired AssetRepository repository;
    @BeforeEach void clearDatabase() { repository.deleteAll(); }
    private String asset(String tag) throws Exception {
        return mapper.writeValueAsString(new AssetRequest(tag,"Laptop","Computer",AssetStatus.IN_STOCK,null,"HQ",null,null,null));
    }
    @Test void createsAndListsAsset() throws Exception {
        mvc.perform(post("/api/assets").contentType(MediaType.APPLICATION_JSON).content(asset("A-100")))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.assetTag").value("A-100"));
        mvc.perform(get("/api/assets")).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Laptop"));
    }
    @Test void rejectsDuplicateAssetTag() throws Exception {
        mvc.perform(post("/api/assets").contentType(MediaType.APPLICATION_JSON).content(asset("DUP-1"))).andExpect(status().isCreated());
        mvc.perform(post("/api/assets").contentType(MediaType.APPLICATION_JSON).content(asset("DUP-1"))).andExpect(status().isConflict());
    }
    @Test void reportsMissingAssetAsNotFound() throws Exception {
        mvc.perform(get("/api/assets/99999")).andExpect(status().isNotFound());
    }
    @Test void rejectsBlankRequiredFields() throws Exception {
        mvc.perform(post("/api/assets").contentType(MediaType.APPLICATION_JSON).content("{\"assetTag\":\"\"}"))
            .andExpect(status().isBadRequest());
    }
    @Test void updatesAndDeletesAsset() throws Exception {
        String created = mvc.perform(post("/api/assets").contentType(MediaType.APPLICATION_JSON).content(asset("EDIT-1")))
            .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long id = mapper.readTree(created).get("id").asLong();
        String updated = mapper.writeValueAsString(new AssetRequest("EDIT-1", "Updated Laptop", "Computer", AssetStatus.ASSIGNED,
            "Casey", "HQ", null, null, null));
        mvc.perform(put("/api/assets/" + id).contentType(MediaType.APPLICATION_JSON).content(updated))
            .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Updated Laptop"));
        mvc.perform(delete("/api/assets/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/assets/" + id)).andExpect(status().isNotFound());
    }
    @Test void returnsAnalyticsSummary() throws Exception {
        mvc.perform(get("/api/analytics/summary")).andExpect(status().isOk())
            .andExpect(jsonPath("$.totalAssets").exists()).andExpect(jsonPath("$.assetsByStatus.IN_REPAIR").exists());
    }
}
