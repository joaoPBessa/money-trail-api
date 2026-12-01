package com.moneytrail.api.expensetype;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.moneytrail.api.expensetype.exception.DuplicateExpenseTypeTitleException;
import com.moneytrail.api.expensetype.exception.ExpenseTypeNotFoundException;

@Service
public class ExpenseTypeServiceImpl implements ExpenseTypeService {

    private final ExpenseTypeRepository repository;

    public ExpenseTypeServiceImpl(ExpenseTypeRepository repository) {
        this.repository = repository;
    }

    @Override
    public ExpenseType create(String title, String description, String color) {
        String normalizedTitle = title.trim();
        if (repository.existsByTitleIgnoreCase(normalizedTitle)) {
            throw new DuplicateExpenseTypeTitleException(
                    "An expense type titled '" + normalizedTitle + "' already exists");
        }
        ExpenseType expenseType = new ExpenseType(normalizedTitle, description, color);
        repository.save(expenseType);
        return expenseType;
    }

    @Override
    public List<ExpenseType> findAll() {
        return repository.findAllByOrderByCreatedAtAsc();
    }

    @Override
    public ExpenseType findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ExpenseTypeNotFoundException("No expense type found with id " + id));
    }

    @Override
    public ExpenseType update(UUID id, String title, String description, String color) {
        ExpenseType existing = findById(id);
        String normalizedTitle = title.trim();
        if (repository.existsByTitleIgnoreCaseAndIdNot(normalizedTitle, id)) {
            throw new DuplicateExpenseTypeTitleException(
                    "An expense type titled '" + normalizedTitle + "' already exists");
        }
        existing.setTitle(normalizedTitle);
        existing.setDescription(description);
        existing.setColor(color);
        repository.save(existing);
        return existing;
    }

    @Override
    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ExpenseTypeNotFoundException("No expense type found with id " + id);
        }
        repository.deleteById(id);
    }
}
