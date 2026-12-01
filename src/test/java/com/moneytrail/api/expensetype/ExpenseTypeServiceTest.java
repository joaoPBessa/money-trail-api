package com.moneytrail.api.expensetype;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.moneytrail.api.expensetype.exception.DuplicateExpenseTypeTitleException;
import com.moneytrail.api.expensetype.exception.ExpenseTypeNotFoundException;

@ExtendWith(MockitoExtension.class)
class ExpenseTypeServiceTest {

    @Mock
    private ExpenseTypeRepository repository;

    private ExpenseTypeService service;

    @BeforeEach
    void setUp() {
        service = new ExpenseTypeServiceImpl(repository);
    }

    @Test
    void create_savesAndReturnsType_whenValidAndTitleUnique() {
        when(repository.existsByTitleIgnoreCase("Mercado")).thenReturn(false);

        ExpenseType result = service.create("Mercado", "Compras do mês", "#FF5733");

        ArgumentCaptor<ExpenseType> captor = ArgumentCaptor.forClass(ExpenseType.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getTitle()).isEqualTo("Mercado");
        assertThat(captor.getValue().getDescription()).isEqualTo("Compras do mês");
        assertThat(captor.getValue().getColor()).isEqualTo("#FF5733");
        assertThat(result).isSameAs(captor.getValue());
    }

    @Test
    void create_throwsDuplicate_whenTitleExistsCaseInsensitive() {
        when(repository.existsByTitleIgnoreCase("Mercado")).thenReturn(true);

        assertThrows(DuplicateExpenseTypeTitleException.class,
                () -> service.create("Mercado", "Compras do mês", "#FF5733"));

        verify(repository).existsByTitleIgnoreCase("Mercado");
        verifyNoMoreInteractions(repository);
    }

    @Test
    void create_throwsDuplicate_whenTitleDiffersOnlyByWhitespace() {
        when(repository.existsByTitleIgnoreCase("Mercado")).thenReturn(true);

        assertThrows(DuplicateExpenseTypeTitleException.class,
                () -> service.create("  Mercado  ", "Compras do mês", "#FF5733"));

        verify(repository).existsByTitleIgnoreCase("Mercado");
        verifyNoMoreInteractions(repository);
    }

    @Test
    void create_savesWithNullDescription_whenDescriptionNull() {
        when(repository.existsByTitleIgnoreCase("Mercado")).thenReturn(false);

        ExpenseType result = service.create("Mercado", null, "#FF5733");

        ArgumentCaptor<ExpenseType> captor = ArgumentCaptor.forClass(ExpenseType.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getDescription()).isNull();
        assertThat(result.getDescription()).isNull();
    }

    @Test
    void findAll_returnsAllOrderedByCreatedAtAscending() {
        ExpenseType first = new ExpenseType("Mercado", null, "#FF5733");
        ExpenseType second = new ExpenseType("Lazer", null, "#00FF00");
        when(repository.findAllByOrderByCreatedAtAsc()).thenReturn(List.of(first, second));

        List<ExpenseType> result = service.findAll();

        assertThat(result).containsExactly(first, second);
    }

    @Test
    void findById_returnsType_whenExists() {
        UUID id = UUID.randomUUID();
        ExpenseType expenseType = new ExpenseType("Mercado", null, "#FF5733");
        when(repository.findById(id)).thenReturn(Optional.of(expenseType));

        ExpenseType result = service.findById(id);

        assertThat(result).isSameAs(expenseType);
    }

    @Test
    void findById_throwsNotFound_whenIdMissing() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ExpenseTypeNotFoundException.class, () -> service.findById(id));
    }

    @Test
    void update_savesChangesAndReturnsType_whenExistsAndValid() {
        UUID id = UUID.randomUUID();
        ExpenseType existing = new ExpenseType("Old", "Old description", "#000000");
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.existsByTitleIgnoreCaseAndIdNot("New", id)).thenReturn(false);

        ExpenseType result = service.update(id, "New", "New description", "#FFFFFF");

        assertThat(result).isSameAs(existing);
        assertThat(result.getTitle()).isEqualTo("New");
        assertThat(result.getDescription()).isEqualTo("New description");
        assertThat(result.getColor()).isEqualTo("#FFFFFF");
        verify(repository).save(existing);
    }

    @Test
    void update_throwsNotFound_whenIdMissing() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ExpenseTypeNotFoundException.class, () -> service.update(id, "T", "D", "#FFFFFF"));

        verify(repository).findById(id);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void update_throwsDuplicate_whenTitleUsedByDifferentType() {
        UUID id = UUID.randomUUID();
        ExpenseType existing = new ExpenseType("Old", null, "#000000");
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.existsByTitleIgnoreCaseAndIdNot("Dup", id)).thenReturn(true);

        assertThrows(DuplicateExpenseTypeTitleException.class,
                () -> service.update(id, "Dup", null, "#000000"));

        verify(repository).findById(id);
        verify(repository).existsByTitleIgnoreCaseAndIdNot("Dup", id);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void update_allowsSameTypeKeepingItsOwnTitle() {
        UUID id = UUID.randomUUID();
        ExpenseType existing = new ExpenseType("Same", null, "#000000");
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.existsByTitleIgnoreCaseAndIdNot("Same", id)).thenReturn(false);

        ExpenseType result = service.update(id, "Same", null, "#000000");

        assertThat(result.getTitle()).isEqualTo("Same");
        verify(repository).save(existing);
    }

    @Test
    void update_savesNullDescription_whenDescriptionClearedToNull() {
        UUID id = UUID.randomUUID();
        ExpenseType existing = new ExpenseType("Mercado", "Old description", "#FF5733");
        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.existsByTitleIgnoreCaseAndIdNot("Mercado", id)).thenReturn(false);

        ExpenseType result = service.update(id, "Mercado", null, "#FF5733");

        assertThat(result.getDescription()).isNull();
        verify(repository).save(existing);
    }

    @Test
    void delete_removesType_whenExists() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(true);

        service.delete(id);

        verify(repository).deleteById(id);
    }

    @Test
    void delete_throwsNotFound_whenIdMissing() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(false);

        assertThrows(ExpenseTypeNotFoundException.class, () -> service.delete(id));

        verify(repository).existsById(id);
        verifyNoMoreInteractions(repository);
    }
}
