package com.firstclub.membership;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MembershipIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void subscribeAndGetStatus() throws Exception {
        mockMvc.perform(put("/api/v1/users/user-1/activity")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userId":"user-1","totalOrderCount":15,"monthlyOrderValue":6000,"cohorts":[]}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/v1/memberships/subscribe")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userId":"user-1","planId":"plan-monthly","tierLevel":"GOLD"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.tier.level").value("GOLD"))
                .andExpect(jsonPath("$.active").value(true));

        mockMvc.perform(get("/api/v1/memberships/users/user-1/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.plan.id").value("plan-monthly"));
    }

    @Test
    void subscribeYearlyPlan() throws Exception {
        mockMvc.perform(put("/api/v1/users/user-yearly/activity")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userId":"user-yearly","totalOrderCount":15,"monthlyOrderValue":6000,"cohorts":[]}
                                """))
                .andExpect(status().isOk());

        mockMvc.perform(post("/api/v1/memberships/subscribe")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"userId":"user-yearly","planId":"plan-yearly","tierLevel":"GOLD"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.plan.id").value("plan-yearly"))
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    void catalogReturnsPlansAndTiers() throws Exception {
        mockMvc.perform(get("/api/v1/memberships/catalog"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.plans.length()").value(3))
                .andExpect(jsonPath("$.tiers.length()").value(3));
    }
}
