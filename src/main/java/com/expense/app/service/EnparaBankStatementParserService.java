package com.expense.app.service;

import com.expense.app.entity.Expense;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@Slf4j
public class EnparaBankStatementParserService implements BankStatementParserService {

    private static final String TRANSACTION_REGEX = "^(\\d{2}/\\d{2}/\\d{4})\\s+(.+?)\\s+([\\d\\.]+,\\d{2})\\s*TL$";
    private static final Pattern PATTERN = Pattern.compile(TRANSACTION_REGEX);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public boolean isApplicable(String rawText) {
        return rawText.contains("Enpara Bank A.Ş");
    }

    @Override
    public List<Expense> parse(String rawText) {
        List<Expense> expenses = new ArrayList<>();
        String[] lines = rawText.split("\\r?\\n");

        for (String line : lines) {
            Matcher matcher = PATTERN.matcher(line.trim());

            if (matcher.matches()) {
                String dateStr = matcher.group(1);
                String description = matcher.group(2).trim();
                String amountStr = matcher.group(3);

                if (description.startsWith("Ödeme - Enpara")) {
                    continue;
                }

                String cleanAmount = amountStr.replace(".", "").replace(",", ".");

                expenses.add(Expense.builder()
                        .expenseDate(LocalDate.parse(dateStr, DATE_FORMATTER))
                        .description(description)
                        .amount(new BigDecimal(cleanAmount))
                        .build());
            }
        }

        log.info("Enpara servisi çalıştı: {} adet harcama bulundu.", expenses.size());
        return expenses;
    }
}
