package com.example.expense_tracker.controller;

import com.example.expense_tracker.dto.request.ExpenseRequest;
import com.example.expense_tracker.dto.response.ExpenseResponse;
import com.example.expense_tracker.dto.response.SummaryResponse;
import com.example.expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;


    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getAll(

            @RequestParam(required = false)
            String month,

            @RequestParam(required = false)
            Long categoryId
    ) {

        return ResponseEntity.ok(
                expenseService.getAll(
                        month,
                        categoryId
                )
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                expenseService.getById(id)
        );
    }


    @PostMapping
    public ResponseEntity<ExpenseResponse> create(

            @Valid
            @RequestBody
            ExpenseRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        expenseService.create(request)
                );
    }


    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> update(

            @PathVariable Long id,

            @Valid
            @RequestBody
            ExpenseRequest request
    ) {

        return ResponseEntity.ok(
                expenseService.update(
                        id,
                        request
                )
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        expenseService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }


    @GetMapping("/summary")
    public ResponseEntity<SummaryResponse> summary(

            @RequestParam String month
    ) {

        return ResponseEntity.ok(
                expenseService.getSummary(month)
        );
    }

}