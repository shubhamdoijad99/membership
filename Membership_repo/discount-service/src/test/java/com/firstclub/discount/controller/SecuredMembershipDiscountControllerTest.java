package com.firstclub.discount.controller;

import com.firstclub.discount.config.DiscountAdminProperties;
import com.firstclub.discount.config.DiscountWebConfig;
import com.firstclub.discount.exception.GlobalExceptionHandler;
import com.firstclub.discount.security.AdminApiKeyInterceptor;
import com.firstclub.discount.service.MembershipDiscountConfigService;
import com.firstclub.discount.store.MembershipDiscountConfigStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = SecuredMembershipDiscountController.class)
@Import({
        MembershipDiscountConfigService.class,
        MembershipDiscountConfigStore.class,
        DiscountWebConfig.class,
        AdminApiKeyInterceptor.class,
        GlobalExceptionHandler.class
})
@EnableConfigurationProperties(DiscountAdminProperties.class)
@TestPropertySource(properties = "discount.admin.api-key=dev-admin-key")
class SecuredMembershipDiscountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void rejectsMissingApiKey() throws Exception {
        mockMvc.perform(put("/api/v1/secured/membership-discounts/GOLD")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"discounts":[{"type":"EXTRA_DISCOUNT_PERCENT","description":"10%","config":{"percent":"10"}}]}
                                """))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void configuresWithValidApiKey() throws Exception {
        mockMvc.perform(put("/api/v1/secured/membership-discounts/GOLD")
                        .header(AdminApiKeyInterceptor.ADMIN_API_KEY_HEADER, "dev-admin-key")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"discounts":[{"type":"EXTRA_DISCOUNT_PERCENT","description":"10%","config":{"percent":"10"}}]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tierLevel").value("GOLD"))
                .andExpect(jsonPath("$.discounts[0].config.percent").value("10"));

        mockMvc.perform(get("/api/v1/secured/membership-discounts/GOLD")
                        .header(AdminApiKeyInterceptor.ADMIN_API_KEY_HEADER, "dev-admin-key"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.discounts[0].type").value("EXTRA_DISCOUNT_PERCENT"));
    }
}
