package com.example.rewardsapi.controller;

import com.example.rewardsapi.dto.CustomerRewardsResponse;
import com.example.rewardsapi.service.RewardsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsService rewardsService;

    public RewardsController(RewardsService rewardsService) {
        this.rewardsService = rewardsService;
    }

    @GetMapping
    public List<CustomerRewardsResponse> getRewards() {
        return rewardsService.calculateRewards();
    }
}
