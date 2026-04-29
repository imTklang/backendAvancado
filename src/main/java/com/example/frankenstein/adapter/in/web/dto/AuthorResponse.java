package com.example.frankenstein.adapter.in.web.dto;

import java.util.List;

public record AuthorResponse(Long id, String name, Double annualIncome, List<String> bookTitles) {}
