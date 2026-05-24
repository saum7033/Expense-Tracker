package com.example.expense_tracker.service.impl;

import com.example.expense_tracker.dto.request.CategoryRequest;
import com.example.expense_tracker.dto.response.CategoryResponse;
import com.example.expense_tracker.entity.Category;
import com.example.expense_tracker.exception.DuplicateResourceException;
import com.example.expense_tracker.exception.ResourceNotFoundException;
import com.example.expense_tracker.repository.CategoryRepository;
import com.example.expense_tracker.service.CategoryService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl
        implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> getAll() {

        return categoryRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CategoryResponse create(
            CategoryRequest request
    ) {

        if(categoryRepository.existsByName(
                request.getName())) {

            throw new DuplicateResourceException(
                    "Category already exists"
            );
        }

        Category category = new Category();

        category.setName(
                request.getName()
        );

        Category saved =
                categoryRepository.save(category);

        return mapToResponse(saved);
    }

    @Override
    public CategoryResponse update(
            Long id,
            CategoryRequest request
    ) {

        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Category not found"
                                )
                        );

        category.setName(
                request.getName()
        );

        return mapToResponse(
                categoryRepository.save(category)
        );
    }

    @Override
    public void delete(Long id) {

        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Category not found"
                                )
                        );

        categoryRepository.delete(category);
    }

    private CategoryResponse
    mapToResponse(
            Category category) {

        return new CategoryResponse(
                category.getId(),
                category.getName()
        );
    }
}