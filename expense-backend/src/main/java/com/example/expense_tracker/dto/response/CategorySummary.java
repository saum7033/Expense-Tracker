package com.example.expense_tracker.dto.response;

import lombok.*;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategorySummary {

    private Long categoryId;
    private String categoryName;
    private BigDecimal total;
}