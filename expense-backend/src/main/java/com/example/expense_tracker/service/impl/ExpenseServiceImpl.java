package com.example.expense_tracker.service.impl;

import com.example.expense_tracker.dto.request.ExpenseRequest;
import com.example.expense_tracker.dto.response.*;
import com.example.expense_tracker.entity.Category;
import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.exception.ResourceNotFoundException;
import com.example.expense_tracker.repository.CategoryRepository;
import com.example.expense_tracker.repository.ExpenseRepository;
import com.example.expense_tracker.service.ExpenseService;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<ExpenseResponse> getAll(String month, Long categoryId) {

        Specification<Expense> spec = (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (month != null) {

                YearMonth ym = YearMonth.parse(month);

                LocalDate start = ym.atDay(1);
                LocalDate end = ym.atEndOfMonth();

                predicates.add(
                        cb.between(root.get("date"), start, end)
                );
            }

            if (categoryId != null) {

                predicates.add(
                        cb.equal(root.get("category").get("id"), categoryId)
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return expenseRepository.findAll(spec)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ExpenseResponse getById(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        return mapToResponse(expense);
    }

    @Override
    public ExpenseResponse create(ExpenseRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Expense expense = new Expense();
        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setCategory(category);

        return mapToResponse(expenseRepository.save(expense));
    }

    @Override
    public ExpenseResponse update(Long id, ExpenseRequest request) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        expense.setDescription(request.getDescription());
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setCategory(category);

        return mapToResponse(expenseRepository.save(expense));
    }

    @Override
    public void delete(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        expenseRepository.delete(expense);
    }

    @Override
    public SummaryResponse getSummary(String month) {

        List<ExpenseResponse> expenses = getAll(month, null);

        BigDecimal total = expenses.stream()
                .map(ExpenseResponse::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<CategorySummary> categorySummary =
                expenses.stream()
                        .collect(Collectors.groupingBy(
                                ExpenseResponse::getCategoryName))
                        .entrySet()
                        .stream()
                        .map(entry -> {

                            BigDecimal amount = entry.getValue()
                                    .stream()
                                    .map(ExpenseResponse::getAmount)
                                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                            ExpenseResponse first = entry.getValue().get(0);

                            return new CategorySummary(
                                    first.getCategoryId(),
                                    first.getCategoryName(),
                                    amount
                            );
                        })
                        .toList();

        return new SummaryResponse(
                month,
                total,
                categorySummary
        );
    }

    private ExpenseResponse mapToResponse(Expense expense) {

        return new ExpenseResponse(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getDate(),
                expense.getCategory().getId(),
                expense.getCategory().getName()
        );
    }
}