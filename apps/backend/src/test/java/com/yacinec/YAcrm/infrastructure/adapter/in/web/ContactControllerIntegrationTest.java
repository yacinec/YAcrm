package com.yacinec.YAcrm.infrastructure.adapter.in.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yacinec.YAcrm.infrastructure.adapter.in.web.dto.ContactRequest;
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
class ContactControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateContact() throws Exception {
        long timestamp = System.currentTimeMillis();
        String email = "john.doe" + timestamp + "@test.com";
        String phone = "+123456" + timestamp % 10000;

        ContactRequest request = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email(email)
                .phone(phone)
                .jobTitle("CEO")
                .build();

        mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.phone").value(phone))
                .andExpect(jsonPath("$.jobTitle").value("CEO"))
                .andExpect(jsonPath("$.createdAt").exists())
                .andExpect(jsonPath("$.updatedAt").exists());
    }

    @Test
    void shouldReturnBadRequestWhenFirstNameIsMissing() throws Exception {
        ContactRequest request = ContactRequest.builder()
                .lastName("Doe")
                .email("john.doe@test.com")
                .build();

        mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenEmailIsInvalid() throws Exception {
        ContactRequest request = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email("invalid-email")
                .build();

        mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldGetAllContacts() throws Exception {
        long timestamp = System.currentTimeMillis();
        ContactRequest request1 = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john1" + timestamp + "@test.com")
                .build();

        ContactRequest request2 = ContactRequest.builder()
                .firstName("Jane")
                .lastName("Smith")
                .email("jane" + timestamp + "@test.com")
                .build();

        mockMvc.perform(post("/api/contacts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request1)));

        mockMvc.perform(post("/api/contacts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request2)));

        mockMvc.perform(get("/api/contacts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))))
                .andExpect(jsonPath("$[0].firstName").exists())
                .andExpect(jsonPath("$[1].firstName").exists());
    }

    @Test
    void shouldGetContactById() throws Exception {
        String email = "john2" + System.currentTimeMillis() + "@test.com";
        ContactRequest request = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email(email)
                .build();

        String response = mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/api/contacts/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"));
    }

    @Test
    void shouldReturnNotFoundWhenContactDoesNotExist() throws Exception {
        mockMvc.perform(get("/api/contacts/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldUpdateContact() throws Exception {
        long timestamp = System.currentTimeMillis();
        ContactRequest createRequest = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john3" + timestamp + "@test.com")
                .build();

        String createResponse = mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(createResponse).get("id").asLong();

        String updatedEmail = "john.updated" + timestamp + "@test.com";
        ContactRequest updateRequest = ContactRequest.builder()
                .firstName("John")
                .lastName("Updated")
                .email(updatedEmail)
                .jobTitle("CTO")
                .build();

        mockMvc.perform(put("/api/contacts/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Updated"))
                .andExpect(jsonPath("$.email").value(updatedEmail))
                .andExpect(jsonPath("$.jobTitle").value("CTO"));
    }

    @Test
    void shouldDeleteContact() throws Exception {
        ContactRequest request = ContactRequest.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john4" + System.currentTimeMillis() + "@test.com")
                .build();

        String response = mockMvc.perform(post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/api/contacts/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/contacts/" + id))
                .andExpect(status().isNotFound());
    }
}
