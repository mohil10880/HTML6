package com.example.txnsystem.service;

import org.springframework.stereotype.Service;

/**
 * Simple heuristic "AI" module to score a transaction for fraud risk.
 * This is a placeholder to show how you'd integrate AI logic.
 * Replace with a call to an ML model or external AI service for production.
 */
@Service
public class AiService {

    /**
     * Returns a fraud risk score between 0.0 and 1.0 based on a few heuristics.
     */
    public double fraudRiskScore(long fromAccountId, long toAccountId, double amount) {
        double score = 0.0;

        // heuristic 1: high amounts increase risk
        if (amount > 10000) score += 0.6;
        else if (amount > 1000) score += 0.25;
        else score += 0.05;

        // heuristic 2: transfers to different parity account ids slightly riskier
        if ((fromAccountId % 2) != (toAccountId % 2)) score += 0.05;

        // clamp to [0,1]
        if (score > 1.0) score = 1.0;
        return score;
    }
}
