package com.expense.app.service;

import com.expense.app.entity.Expense;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StatementRooterService {
    private final List<BankStatementParserService> parsers;

    public List<Expense> processText(String rawText){
        return parsers.stream()
                .filter(parser -> parser.isApplicable(rawText))
                .findFirst()
                .map(parser -> {
                    log.info("Doğru banka servisi bulundu {}", parser.getClass().getSimpleName());
                    return parser.parse(rawText);
                    }
                ).orElseThrow(() -> new RuntimeException("Sistemde bu PDF'i tanıyacak bir banka sistemi bulunmuyor"));
    }

}
