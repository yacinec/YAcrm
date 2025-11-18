package com.yacinec.YAcrm.infrastructure.adapter.in.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.CompanyRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CompanyControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateCompany() throws Exception {
        String uniqueName = "Acme Corp " + System.currentTimeMillis();
        String uniquePhone = "+123456" + System.currentTimeMillis() % 10000;

        CompanyRequest request = CompanyRequest.builder()
                .name(uniqueName)
                .industry("Technology")
                .website("https://acme.com")
                .phone(uniquePhone)
                .address("123 Main St")
                .city("New York")
                .country("USA")
                .build();

        mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value(uniqueName))
                .andExpect(jsonPath("$.industry").value("Technology"))
                .andExpect(jsonPath("$.website").value("https://acme.com"))
                .andExpect(jsonPath("$.phone").value(uniquePhone))
                .andExpect(jsonPath("$.address").value("123 Main St"))
                .andExpect(jsonPath("$.city").value("New York"))
                .andExpect(jsonPath("$.country").value("USA"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists());
    }

    @Test
    void shouldReturnBadRequestWhenNameIsMissing() throws Exception {
        CompanyRequest request = CompanyRequest.builder()
                .industry("Technology")
                .build();

        mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenPhoneIsInvalid() throws Exception {
        CompanyRequest request = CompanyRequest.builder()
                .name("Test Company")
                .phone("invalid-phone")
                .build();

        mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldGetAllCompanies() throws Exception {
        long timestamp = System.currentTimeMillis();
        CompanyRequest request1 = CompanyRequest.builder()
                .name("Company One " + timestamp)
                .industry("Tech")
                .build();

        CompanyRequest request2 = CompanyRequest.builder()
                .name("Company Two " + timestamp)
                .industry("Finance")
                .build();

        mockMvc.perform(post("/api/companies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1)));

        mockMvc.perform(post("/api/companies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2)));

        mockMvc.perform(get("/api/companies"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))))
                .andExpect(jsonPath("$[0].name").exists())
                .andExpect(jsonPath("$[1].name").exists());
    }

    @Test
    void shouldGetCompanyById() throws Exception {
        String companyName = "Test Company " + System.currentTimeMillis();
        CompanyRequest request = CompanyRequest.builder()
                .name(companyName)
                .industry("Healthcare")
                .build();

        String response = mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/api/companies/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value(companyName))
                .andExpect(jsonPath("$.industry").value("Healthcare"));
    }

    @Test
    void shouldReturnNotFoundWhenCompanyDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/companies/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldUpdateCompany() throws Exception {
        long timestamp = System.currentTimeMillis();
        CompanyRequest createRequest = CompanyRequest.builder()
                .name("Original Company " + timestamp)
                .industry("Tech")
                .build();

        String createResponse = mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(createResponse).get("id").asLong();

        CompanyRequest updateRequest = CompanyRequest.builder()
                .name("Updated Company " + timestamp)
                .industry("Finance")
                .website("https://updated.com")
                .build();

        mockMvc.perform(put("/api/companies/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Updated Company " + timestamp))
                .andExpect(jsonPath("$.industry").value("Finance"))
                .andExpect(jsonPath("$.website").value("https://updated.com"));
    }

    @Test
    void shouldDeleteCompany() throws Exception {
        CompanyRequest request = CompanyRequest.builder()
                .name("Company To Delete " + System.currentTimeMillis())
                .build();

        String response = mockMvc.perform(post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/api/companies/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/companies/" + id))
                .andExpect(status().isNotFound());
    }
}
