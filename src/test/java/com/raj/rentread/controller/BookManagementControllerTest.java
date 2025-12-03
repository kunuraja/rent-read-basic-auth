package com.raj.rentread.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.raj.rentread.exchange.AddBookRequest;
import com.raj.rentread.exchange.UpdateBookRequest;
import com.raj.rentread.service.BookManagementService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class BookManagementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookManagementService bookManagementService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testAddBook_WithAdminRole_ShouldSucceed() throws Exception {
        AddBookRequest request = AddBookRequest.builder()
                .title("Test Book")
                .author("Test Author")
                .genre("Fiction")
                .availabilityStatus("AVAILABLE")
                .build();

        mockMvc.perform(post("/api/v1/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(roles = "USER")
    public void testAddBook_WithUserRole_ShouldFail() throws Exception {
        AddBookRequest request = AddBookRequest.builder()
                .title("Test Book")
                .author("Test Author")
                .genre("Fiction")
                .availabilityStatus("AVAILABLE")
                .build();

        mockMvc.perform(post("/api/v1/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testGetAllBooks_WithAdminRole_ShouldSucceed() throws Exception {
        mockMvc.perform(get("/api/v1/books"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testGetBookById_WithAdminRole_ShouldSucceed() throws Exception {
        mockMvc.perform(get("/api/v1/books/1"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testUpdateBook_WithAdminRole_ShouldSucceed() throws Exception {
        UpdateBookRequest request = UpdateBookRequest.builder()
                .title("Updated Book")
                .author("Updated Author")
                .build();

        mockMvc.perform(put("/api/v1/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testDeleteBook_WithAdminRole_ShouldSucceed() throws Exception {
        mockMvc.perform(delete("/api/v1/books/1"))
                .andExpect(status().isOk());
    }

  /*  @Test
    @WithMockUser(roles = "ADMIN")
    public void testSearchBooks_WithAdminRole_ShouldSucceed() throws Exception {
        mockMvc.perform(get("/api/v1/books/search")
                        .param("title", "Test"))
                .andExpect(status().isOk());
    }*/
}
