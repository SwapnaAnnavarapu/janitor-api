package com.example.demoJan_api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class JanitorServiceTest {

    private final JanitorService service = new JanitorService();

    private static List<BigDecimal> bags(String... weights) {
        return Arrays.stream(weights).map(BigDecimal::new).toList();
    }

    @Test
    void mixedBags() {
        assertEquals(3, service.minTrips(bags("1.01", "1.99", "2.50", "1.50", "1.50")));
    }

    @Test
    void singleBag() {
        assertEquals(1, service.minTrips(bags("2.00")));
    }

    @Test
    void pairFitsExactlyAtLimit() {
        assertEquals(1, service.minTrips(bags("1.01", "1.99")));
    }

    @Test
    void pairJustOverLimitNeedsTwoTrips() {
        assertEquals(2, service.minTrips(bags("1.02", "1.99")));
    }

    @Test
    void allHeavyBagsGoAlone() {
        assertEquals(3, service.minTrips(bags("2.50", "2.60", "2.70")));
    }

    @Test
    void evenCountOfLightBags() {
        assertEquals(2, service.minTrips(bags("1.01", "1.01", "1.01", "1.01")));
    }

    @Test
    void oddCountOfLightBags() {
        assertEquals(2, service.minTrips(bags("1.01", "1.01", "1.01")));
    }

    @Test
    void inputOrderDoesNotMatter() {
        assertEquals(
                service.minTrips(bags("1.01", "1.50", "1.50", "1.99", "2.50")),
                service.minTrips(bags("2.50", "1.99", "1.50", "1.01", "1.50")));
    }
}