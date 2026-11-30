package com.moneytrail.api.expensetype;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.nullValue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import tools.jackson.databind.ObjectMapper;

/**
 * Acceptance suite: runs the full Spring context against the real Postgres instance (started via
 * docker-compose locally, provided as a CI service), through the actual
 * controller -&gt; service -&gt; repository -&gt; DB stack. {@code @Transactional} rolls back every
 * test's writes, so the table is empty at the start of every test (no seed data for this feature).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@Transactional
class ExpenseTypeAcceptanceTest {

    private static final String BASE_URL = "/api/expense-types";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ExpenseTypeRepository repository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void createExpenseType_persistsAndReturns201WithLocation() throws Exception {
        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Compras do mês", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Mercado"))
                .andExpect(jsonPath("$.description").value("Compras do mês"))
                .andExpect(jsonPath("$.color").value("#FF5733"))
                .andReturn();

        String location = result.getResponse().getHeader("Location");
        assertThat(location).startsWith(BASE_URL + "/");
        UUID id = UUID.fromString(location.substring((BASE_URL + "/").length()));
        ExpenseType persisted = repository.findById(id).orElseThrow();
        assertThat(persisted.getTitle()).isEqualTo("Mercado");
        assertThat(persisted.getDescription()).isEqualTo("Compras do mês");
        assertThat(persisted.getColor()).isEqualTo("#FF5733");
    }

    @Test
    void createExpenseType_returns400_whenTitleBlank() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request(" ", "Desc", "#FF5733"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns400_whenTitleExceeds100Chars() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("a".repeat(101), "Desc", "#FF5733"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns400_whenDescriptionExceeds500Chars() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "a".repeat(501), "#FF5733"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns400_whenColorMissingHash() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Desc", "FF5733"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns400_whenColorIsShorthandThreeDigits() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Desc", "#ABC"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns400_whenColorHasNonHexCharacter() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Desc", "#FF57ZZ"))))
                .andExpect(status().isBadRequest());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void createExpenseType_returns201_whenColorIsLowercaseAndStoredAsSubmitted() throws Exception {
        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Desc", "#ff5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.color").value("#ff5733"))
                .andReturn();

        String location = result.getResponse().getHeader("Location");
        UUID id = UUID.fromString(location.substring((BASE_URL + "/").length()));
        assertThat(repository.findById(id).orElseThrow().getColor()).isEqualTo("#ff5733");
    }

    @Test
    void createExpenseType_storesNullDescription_whenDescriptionAbsent() throws Exception {
        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new RequestNoDescription("Mercado", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(nullValue()))
                .andReturn();

        String location = result.getResponse().getHeader("Location");
        UUID id = UUID.fromString(location.substring((BASE_URL + "/").length()));
        assertThat(repository.findById(id).orElseThrow().getDescription()).isNull();
    }

    @Test
    void createExpenseType_storesNullDescription_whenDescriptionBlank() throws Exception {
        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "   ", "#FF5733"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(nullValue()))
                .andReturn();

        String location = result.getResponse().getHeader("Location");
        UUID id = UUID.fromString(location.substring((BASE_URL + "/").length()));
        assertThat(repository.findById(id).orElseThrow().getDescription()).isNull();
    }

    @Test
    void createExpenseType_returns409_whenTitleDuplicatesExistingCaseInsensitive() throws Exception {
        createExpenseType("Mercado", "Desc", "#FF5733");
        long countBefore = repository.count();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("MERCADO", "Outra desc", "#000000"))))
                .andExpect(status().isConflict());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void listExpenseTypes_returns200WithAllPersistedTypes() throws Exception {
        createExpenseType("Mercado", "Desc", "#FF5733");
        createExpenseType("Lazer", "Desc", "#00FF00");

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].title", hasItems("Mercado", "Lazer")));
    }

    @Test
    void getExpenseType_returns200_whenExists() throws Exception {
        UUID id = createExpenseType("Mercado", "Compras do mês", "#FF5733");

        mockMvc.perform(get(BASE_URL + "/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Mercado"))
                .andExpect(jsonPath("$.description").value("Compras do mês"))
                .andExpect(jsonPath("$.color").value("#FF5733"));
    }

    @Test
    void getExpenseType_returns404_whenMissing() throws Exception {
        mockMvc.perform(get(BASE_URL + "/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateExpenseType_returns200AndPersistsChange_whenValid() throws Exception {
        UUID id = createExpenseType("Original", "Desc original", "#111111");

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Atualizado", "Desc atualizada", "#222222"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Atualizado"))
                .andExpect(jsonPath("$.description").value("Desc atualizada"))
                .andExpect(jsonPath("$.color").value("#222222"));

        ExpenseType persisted = repository.findById(id).orElseThrow();
        assertThat(persisted.getTitle()).isEqualTo("Atualizado");
        assertThat(persisted.getDescription()).isEqualTo("Desc atualizada");
        assertThat(persisted.getColor()).isEqualTo("#222222");
    }

    @Test
    void updateExpenseType_returns404_whenIdMissing() throws Exception {
        long countBefore = repository.count();

        mockMvc.perform(put(BASE_URL + "/" + UUID.randomUUID())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Novo Título", "Desc", "#FF5733"))))
                .andExpect(status().isNotFound());

        assertThat(repository.count()).isEqualTo(countBefore);
    }

    @Test
    void updateExpenseType_returns409_whenTitleDuplicatesDifferentType() throws Exception {
        createExpenseType("Primeiro", "Desc", "#111111");
        UUID secondId = createExpenseType("Segundo", "Desc", "#222222");

        mockMvc.perform(put(BASE_URL + "/" + secondId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("primeiro", "Desc", "#333333"))))
                .andExpect(status().isConflict());

        assertThat(repository.findById(secondId).orElseThrow().getTitle()).isEqualTo("Segundo");
    }

    @Test
    void updateExpenseType_isAccepted_whenKeepingOwnTitle() throws Exception {
        UUID id = createExpenseType("Mercado", "Desc original", "#111111");

        mockMvc.perform(put(BASE_URL + "/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request("Mercado", "Desc nova", "#222222"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Mercado"))
                .andExpect(jsonPath("$.description").value("Desc nova"));

        assertThat(repository.findById(id).orElseThrow().getDescription()).isEqualTo("Desc nova");
    }

    @Test
    void deleteExpenseType_returns204AndRemovesRecord_whenExists() throws Exception {
        UUID id = createExpenseType("Temporário", "Desc", "#FF5733");

        mockMvc.perform(delete(BASE_URL + "/" + id))
                .andExpect(status().isNoContent());

        assertThat(repository.existsById(id)).isFalse();
    }

    @Test
    void deleteExpenseType_returns404_whenIdMissing() throws Exception {
        mockMvc.perform(delete(BASE_URL + "/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void createExpenseType_ignoresClientSuppliedId_andGeneratesServerSideId() throws Exception {
        UUID clientSuppliedId = UUID.randomUUID();
        String body = """
                {"id":"%s","title":"Mercado","description":"Desc","color":"#FF5733"}
                """.formatted(clientSuppliedId);

        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andReturn();

        String location = result.getResponse().getHeader("Location");
        UUID generatedId = UUID.fromString(location.substring((BASE_URL + "/").length()));
        assertThat(generatedId).isNotEqualTo(clientSuppliedId);
        assertThat(repository.existsById(clientSuppliedId)).isFalse();
        assertThat(repository.existsById(generatedId)).isTrue();
    }

    @Test
    void expenseTypesTable_rejectsDuplicateTitleAtDatabaseLevel_whenUniqueIndexViolated() {
        repository.saveAndFlush(new ExpenseType("Mercado", null, "#111111"));

        assertThrows(DataIntegrityViolationException.class,
                () -> repository.saveAndFlush(new ExpenseType("MERCADO", null, "#222222")));
    }

    private UUID createExpenseType(String title, String description, String color) throws Exception {
        MvcResult result = mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new Request(title, description, color))))
                .andExpect(status().isCreated())
                .andReturn();
        String location = result.getResponse().getHeader("Location");
        return UUID.fromString(location.substring((BASE_URL + "/").length()));
    }

    private record Request(String title, String description, String color) {
    }

    private record RequestNoDescription(String title, String color) {
    }
}
