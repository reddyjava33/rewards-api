package com.example.rewardsapi.service;

import com.example.rewardsapi.dto.CustomerRewardsResponse;
import com.example.rewardsapi.dto.MonthlyReward;
import com.example.rewardsapi.model.Transaction;
import com.example.rewardsapi.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardsService {

    private final TransactionRepository transactionRepository;

    public RewardsService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<CustomerRewardsResponse> calculateRewards() {
        List<Transaction> transactions = transactionRepository.findAll();

        List<YearMonth> monthsInScope = transactions.stream()
                .map(transaction -> YearMonth.from(transaction.getTransactionDate()))
                .distinct()
                .sorted()
                .toList();

        Map<String, List<Transaction>> transactionsByCustomer = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getCustomerId));

        List<CustomerRewardsResponse> results = new ArrayList<>();

        for (Map.Entry<String, List<Transaction>> customerEntry : transactionsByCustomer.entrySet()) {
            List<Transaction> customerTransactions = customerEntry.getValue();
            Transaction firstTransaction = customerTransactions.get(0);

            Map<YearMonth, Integer> monthlyPoints = new LinkedHashMap<>();
            for (YearMonth month : monthsInScope) {
                monthlyPoints.put(month, 0);
            }

            customerTransactions.forEach(transaction -> {
                YearMonth month = YearMonth.from(transaction.getTransactionDate());
                int points = calculatePoints(transaction.getAmount());
                monthlyPoints.merge(month, points, Integer::sum);
            });

            List<MonthlyReward> monthlyRewards = monthlyPoints.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(entry -> new MonthlyReward(
                            entry.getKey().getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH),
                            entry.getValue()))
                    .toList();

            int totalPoints = monthlyRewards.stream()
                    .mapToInt(MonthlyReward::getPoints)
                    .sum();

            results.add(new CustomerRewardsResponse(
                    firstTransaction.getCustomerId(),
                    firstTransaction.getCustomerName(),
                    monthlyRewards,
                    totalPoints
            ));
        }

        return results.stream()
                .sorted(Comparator.comparing(CustomerRewardsResponse::getCustomerId))
                .toList();
    }

    int calculatePoints(BigDecimal amount) {
        int dollars = amount.intValue();

        if (dollars <= 50) {
            return 0;
        }
        if (dollars <= 100) {
            return dollars - 50;
        }
        return 50 + ((dollars - 100) * 2);
    }
}
