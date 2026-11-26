package com.example.demoJan_api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JanitorService {

    private static final int LIMIT = 300; // 3.00 lbs in hundredths

    public int minTrips(List<BigDecimal> weights) {
        int[] w = weights.stream()
                .mapToInt(b -> b.setScale(2, RoundingMode.HALF_UP).movePointRight(2).intValue())
                .sorted()
                .toArray();

        int left = 0;
        int right = w.length - 1;
        int trips = 0;

        while (left <= right) {
            if (left < right && w[left] + w[right] <= LIMIT) {
                left++;
            }
            right--;
            trips++;
        }
        return trips;
    }
}