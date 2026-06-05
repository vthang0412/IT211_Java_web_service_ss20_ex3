package com.bai_03.dto;

import java.util.List;

public record OrderSummaryDTO(double total_spent, List<String> purchased_items) {}