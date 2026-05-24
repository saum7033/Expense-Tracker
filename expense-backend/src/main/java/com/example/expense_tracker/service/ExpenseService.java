package com.example.expense_tracker.service;

import com.example.expense_tracker.dto.request.ExpenseRequest;
import com.example.expense_tracker.dto.response.ExpenseResponse;
import com.example.expense_tracker.dto.response.SummaryResponse;

import java.util.List;

public interface ExpenseService {

    List<ExpenseResponse> getAll(
            String month,
            Long categoryId
    );

    ExpenseResponse getById(Long id);

    ExpenseResponse create(
            ExpenseRequest request
    );

    ExpenseResponse update(
            Long id,
            ExpenseRequest request
    );

    void delete(Long id);

    SummaryResponse getSummary(
            String month
    );
}