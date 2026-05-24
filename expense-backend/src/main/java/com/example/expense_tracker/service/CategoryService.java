package com.example.expense_tracker.service;

import com.example.expense_tracker.dto.request.CategoryRequest;
import com.example.expense_tracker.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    CategoryResponse create(
            CategoryRequest request
    );

    CategoryResponse update(
            Long id,
            CategoryRequest request
    );

    void delete(Long id);
}