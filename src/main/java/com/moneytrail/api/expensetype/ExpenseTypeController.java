package com.moneytrail.api.expensetype;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moneytrail.api.expensetype.dto.ExpenseTypeRequest;
import com.moneytrail.api.expensetype.dto.ExpenseTypeResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expense-types")
public class ExpenseTypeController {

    private final ExpenseTypeService service;

    public ExpenseTypeController(ExpenseTypeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ExpenseTypeResponse> create(@Valid @RequestBody ExpenseTypeRequest request) {
        ExpenseType created = service.create(request.title(), request.description(), request.color());
        return ResponseEntity.created(URI.create("/api/expense-types/" + created.getId()))
                .body(ExpenseTypeResponse.from(created));
    }

    @GetMapping
    public List<ExpenseTypeResponse> list() {
        return service.findAll().stream().map(ExpenseTypeResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ExpenseTypeResponse getById(@PathVariable UUID id) {
        return ExpenseTypeResponse.from(service.findById(id));
    }

    @PutMapping("/{id}")
    public ExpenseTypeResponse update(@PathVariable UUID id, @Valid @RequestBody ExpenseTypeRequest request) {
        ExpenseType updated = service.update(id, request.title(), request.description(), request.color());
        return ExpenseTypeResponse.from(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
