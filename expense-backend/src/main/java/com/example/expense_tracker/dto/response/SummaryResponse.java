package com.example.expense_tracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SummaryResponse {

    private String month;
    private BigDecimal total;
    private List<CategorySummary> byCategory;
}