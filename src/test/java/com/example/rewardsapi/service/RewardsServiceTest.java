package com.example.rewardsapi.service;

import com.example.rewardsapi.dto.CustomerRewardsResponse;
import com.example.rewardsapi.repository.TransactionRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RewardsServiceTest {

    private final RewardsService rewardsService = new RewardsService(new TransactionRepository());

    @Test
    void shouldCalculatePointsForSingleTransactionAmounts() {
        assertEquals(0, rewardsService.calculatePoints(BigDecimal.valueOf(45)));
        assertEquals(0, rewardsService.calculatePoints(BigDecimal.valueOf(50)));
        assertEquals(1, rewardsService.calculatePoints(BigDecimal.valueOf(51)));
        assertEquals(25, rewardsService.calculatePoints(BigDecimal.valueOf(75)));
        assertEquals(50, rewardsService.calculatePoints(BigDecimal.valueOf(100)));
        assertEquals(52, rewardsService.calculatePoints(BigDecimal.valueOf(101)));
        assertEquals(90, rewardsService.calculatePoints(BigDecimal.valueOf(120)));
        assertEquals(150, rewardsService.calculatePoints(BigDecimal.valueOf(150)));
    }

    @Test
    void shouldCalculateMonthlyAndTotalRewardsPerCustomer() {
        List<CustomerRewardsResponse> results = rewardsService.calculateRewards();

        assertEquals(3, results.size());

        CustomerRewardsResponse alice = results.get(0);
        assertEquals("C101", alice.getCustomerId());
        assertEquals(225, alice.getTotalPoints());
        assertEquals(115, alice.getMonthlyRewards().get(0).getPoints());
        assertEquals(0, alice.getMonthlyRewards().get(1).getPoints());
        assertEquals(110, alice.getMonthlyRewards().get(2).getPoints());

        CustomerRewardsResponse bob = results.get(1);
        assertEquals("C102", bob.getCustomerId());
        assertEquals(261, bob.getTotalPoints());

        CustomerRewardsResponse charlie = results.get(2);
        assertEquals("C103", charlie.getCustomerId());
        assertEquals(351, charlie.getTotalPoints());
    }
}
