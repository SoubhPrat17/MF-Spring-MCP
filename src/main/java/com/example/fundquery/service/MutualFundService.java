package com.example.fundquery.service;

import com.example.fundquery.data.entity.MutualFund;
import com.example.fundquery.data.repository.MutualFundRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MutualFundService {
    // Dependency declaration
    private final MutualFundRepository mutualFundRepository;

    // Constructor Injection
    public MutualFundService(MutualFundRepository mutualFundRepository) {
        this.mutualFundRepository = mutualFundRepository;
    }

    public List<MutualFund> getAllFunds() {
        List<MutualFund> allFunds = mutualFundRepository.findAll();
        return allFunds;
    }

    public List<MutualFund> getFundsByClRating(String clFundRating) {
        List<MutualFund> fundsByClRating = mutualFundRepository.findByClFundRating(clFundRating);
        return fundsByClRating;
    }

    public List<MutualFund> getFundsByClCategoryName(String clCategoryName) {
        List<MutualFund> fundsByCategory = mutualFundRepository.findByClCategoryName(clCategoryName);
        return fundsByCategory;
    }

    public List<MutualFund> getFundsByMultipleCriteria(String clFundRating, String clCategoryName) {
        List<MutualFund> fundsByMultipleCriteria = mutualFundRepository
                .findByClFundRatingAndClCategoryName(clFundRating, clCategoryName);
        return fundsByMultipleCriteria;
    }

    public List<MutualFund> getFundsLikeCategory(String clCategoryName) {
        List<MutualFund> fundsLikeCategory = mutualFundRepository
                .findByClCategoryNameContainingIgnoreCase(clCategoryName);
        return fundsLikeCategory;
    }

    public List<MutualFund> getFundsGreaterThan(BigDecimal minAum) {
        List<MutualFund> fundsGreaterThan = mutualFundRepository.findByClAumGreaterThan(minAum);
        return fundsGreaterThan;
    }

    public List<MutualFund> getFundsLikeCategoryAndGreaterThan(String clCategoryName, BigDecimal minAum) {
        List<MutualFund> fundsLikeCategoryAndGreaterThan = mutualFundRepository
                .findByClCategoryNameContainingIgnoreCaseAndClAumGreaterThan(clCategoryName, minAum);
        return fundsLikeCategoryAndGreaterThan;
    }

}
