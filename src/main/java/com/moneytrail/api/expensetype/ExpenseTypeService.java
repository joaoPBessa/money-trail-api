package com.moneytrail.api.expensetype;

import java.util.List;
import java.util.UUID;

public interface ExpenseTypeService {

    ExpenseType create(String title, String description, String color);

    List<ExpenseType> findAll();

    ExpenseType findById(UUID id);

    ExpenseType update(UUID id, String title, String description, String color);

    void delete(UUID id);
}
