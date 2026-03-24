package com.expense.app.service;

import com.expense.app.entity.Expense;

import java.util.List;

public interface BankStatementParserService {

    boolean isApplicable(String rawText);

    List<Expense> parse(String rawText);
}
