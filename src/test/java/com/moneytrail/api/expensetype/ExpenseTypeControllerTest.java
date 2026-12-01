package com.moneytrail.api.expensetype;

import static org.hamcrest.Matchers.nullValue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.moneytrail.api.error.GlobalExceptionHandler;
import com.moneytrail.api.expensetype.ExpenseTypeTestRequests.Request;
import com.moneytrail.api.expensetype.ExpenseTypeTestRequests.RequestNoDescription;
import com.moneytrail.api.expensetype.exception.DuplicateExpenseTypeTitleException;
import com.moneytrail.api.expensetype.exception.ExpenseTypeNotFoundException;

import tools.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class ExpenseTypeControllerTest {

    private static final String BASE_URL = "/api/expense-types";

    @Mock
    private ExpenseTypeService service;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        ExpenseTypeController controller = new ExpenseTypeController(service);
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createType_returns201WithLocationHeader_whenServiceSucceeds() throws Exception {
        UUID id = UUID.randomUUID();
        ExpenseType created = new ExpenseType("Mercado", "Compras do mês", "#FF5733");
        when(service.create("Mercado", "Compras do mês", "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Compras do mês", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/expense-types/" + created.getId()))
                .andExpect(jsonPath("$.title").value("Mercado"))
                .andExpect(jsonPath("$.description").value("Compras do mês"))
                .andExpect(jsonPath("$.color").value("#FF5733"));
    }

    @Test
    void createType_returns400_whenTitleBlank() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request(" ", "desc", "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns400_whenTitleTooLong() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("a".repeat(101), "desc", "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns201_whenTitleIsExactly100CharsAfterTrim() throws Exception {
        String trimmedTitle = "a".repeat(100);
        ExpenseType created = new ExpenseType(trimmedTitle, "desc", "#FF5733");
        when(service.create(trimmedTitle, "desc", "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request(" " + trimmedTitle + " ", "desc", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value(trimmedTitle));
    }

    @Test
    void createType_returns400_whenTitleIs101CharsAfterTrim() throws Exception {
        String tooLongTitle = "a".repeat(101);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request(" " + tooLongTitle + " ", "desc", "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns400_whenDescriptionTooLong() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Mercado", "d".repeat(501), "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns201_whenDescriptionIsExactly500CharsAfterTrim() throws Exception {
        String trimmedDescription = "d".repeat(500);
        ExpenseType created = new ExpenseType("Mercado", trimmedDescription, "#FF5733");
        when(service.create("Mercado", trimmedDescription, "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Mercado", " " + trimmedDescription + " ", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(trimmedDescription));
    }

    @Test
    void createType_returns400_whenDescriptionIs501CharsAfterTrim() throws Exception {
        String tooLongDescription = "d".repeat(501);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Mercado", " " + tooLongDescription + " ", "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns201WithNullDescription_whenDescriptionAbsent() throws Exception {
        ExpenseType created = new ExpenseType("Mercado", null, "#FF5733");
        when(service.create("Mercado", null, "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new RequestNoDescription("Mercado", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(nullValue()));
    }

    @Test
    void createType_returns201WithNullDescription_whenDescriptionBlank() throws Exception {
        ExpenseType created = new ExpenseType("Mercado", null, "#FF5733");
        when(service.create("Mercado", null, "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "   ", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(nullValue()));
    }

    @Test
    void createType_returns400_whenColorMissing() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new RequestNoColor("Mercado", "desc"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns400_whenColorMalformed() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "desc", "FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createType_returns201_whenColorHasSurroundingWhitespace() throws Exception {
        ExpenseType created = new ExpenseType("Mercado", "desc", "#FF5733");
        when(service.create("Mercado", "desc", "#FF5733")).thenReturn(created);

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "desc", " #FF5733 "))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.color").value("#FF5733"));
    }

    @Test
    void createType_returns409_whenServiceThrowsDuplicate() throws Exception {
        when(service.create("Mercado", "desc", "#FF5733"))
                .thenThrow(new DuplicateExpenseTypeTitleException("title already exists"));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "desc", "#FF5733"))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("title already exists"));
    }

    @Test
    void createType_returns409_whenServiceThrowsDataIntegrityViolationForUniqueConstraintRace() throws Exception {
        when(service.create("Mercado", "desc", "#FF5733"))
                .thenThrow(new DataIntegrityViolationException("duplicate key value violates unique constraint",
                        new SQLException("duplicate key value violates unique constraint", "23505")));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "desc", "#FF5733"))))
                .andExpect(status().isConflict());
    }

    @Test
    void createType_returns400_whenServiceThrowsDataIntegrityViolationForCheckConstraint() throws Exception {
        when(service.create("Mercado", "desc", "#FF5733"))
                .thenThrow(new DataIntegrityViolationException("new row violates check constraint",
                        new SQLException("new row violates check constraint", "23514")));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "desc", "#FF5733"))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listTypes_returns200WithAllTypes_whenServiceReturnsThem() throws Exception {
        ExpenseType expenseType = new ExpenseType("Mercado", "desc", "#FF5733");
        when(service.findAll()).thenReturn(List.of(expenseType));

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Mercado"));
    }

    @Test
    void listTypes_returns200WithEmptyArray_whenNoneExist() throws Exception {
        when(service.findAll()).thenReturn(List.of());

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void getType_returns200WithBody_whenExists() throws Exception {
        UUID id = UUID.randomUUID();
        ExpenseType expenseType = new ExpenseType("Mercado", "desc", "#FF5733");
        when(service.findById(id)).thenReturn(expenseType);

        mockMvc.perform(get(BASE_URL + "/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Mercado"));
    }

    @Test
    void getType_returns404_whenServiceThrowsNotFound() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.findById(id)).thenThrow(new ExpenseTypeNotFoundException("not found"));

        mockMvc.perform(get(BASE_URL + "/" + id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("not found"));
    }

    @Test
    void updateType_returns200WithUpdatedBody_whenServiceSucceeds() throws Exception {
        UUID id = UUID.randomUUID();
        ExpenseType updated = new ExpenseType("Novo Título", "Nova descrição", "#000000");
        when(service.update(id, "Novo Título", "Nova descrição", "#000000")).thenReturn(updated);

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Novo Título", "Nova descrição", "#000000"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Novo Título"))
                .andExpect(jsonPath("$.description").value("Nova descrição"))
                .andExpect(jsonPath("$.color").value("#000000"));
    }

    @Test
    void updateType_returns404_whenServiceThrowsNotFound() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.update(id, "Novo Título", "Nova descrição", "#000000"))
                .thenThrow(new ExpenseTypeNotFoundException("not found"));

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Novo Título", "Nova descrição", "#000000"))))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateType_returns409_whenServiceThrowsDuplicate() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.update(id, "Novo Título", "Nova descrição", "#000000"))
                .thenThrow(new DuplicateExpenseTypeTitleException("title already exists"));

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new Request("Novo Título", "Nova descrição", "#000000"))))
                .andExpect(status().isConflict());
    }

    @Test
    void deleteType_returns204_whenServiceSucceeds() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete(BASE_URL + "/" + id))
                .andExpect(status().isNoContent());

        verify(service).delete(id);
    }

    @Test
    void deleteType_returns404_whenServiceThrowsNotFound() throws Exception {
        UUID id = UUID.randomUUID();
        Mockito.doThrow(new ExpenseTypeNotFoundException("not found"))
                .when(service).delete(id);

        mockMvc.perform(delete(BASE_URL + "/" + id))
                .andExpect(status().isNotFound());
    }

    private record RequestNoColor(String title, String description) {
    }
}
