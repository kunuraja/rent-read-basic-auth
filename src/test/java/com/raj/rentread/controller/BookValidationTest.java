package com.raj.rentread.controller;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureMockMvc
public class BookValidationTest {

    /*@Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookManagementService bookManagementService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testAddBook_WithEmptyTitle_ShouldReturnValidationError() throws Exception {
        AddBookRequest request = AddBookRequest.builder()
                .title("") // Empty title should fail validation
                .author("Test Author")
                .genre("Fiction")
                .availabilityStatus("AVAILABLE")
                .build();

        mockMvc.perform(post("/api/v1/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.details").exists());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testAddBook_WithNullAuthor_ShouldReturnValidationError() throws Exception {
        AddBookRequest request = AddBookRequest.builder()
                .title("Test Book")
                .author(null) // Null author should fail validation
                .genre("Fiction")
                .availabilityStatus("AVAILABLE")
                .build();

        mockMvc.perform(post("/api/v1/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testAddBook_WithAllFieldsEmpty_ShouldReturnMultipleValidationErrors() throws Exception {
        AddBookRequest request = AddBookRequest.builder()
                .title("")
                .author("")
                .genre("")
                .availabilityStatus("")
                .build();

        mockMvc.perform(post("/api/v1/books/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.details").isArray())
                .andExpect(jsonPath("$.details.length()").value(4)); // Should have 4 validation errors
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testUpdateBook_WithInvalidData_ShouldReturnValidationError() throws Exception {
        UpdateBookRequest request = UpdateBookRequest.builder()
                .title("") // Empty title should fail validation
                .author("Valid Author")
                .build();

        mockMvc.perform(put("/api/v1/books/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    public void testAddBook_WithValidData_ShouldSucceed() throws Exception {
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
    }*/
}
