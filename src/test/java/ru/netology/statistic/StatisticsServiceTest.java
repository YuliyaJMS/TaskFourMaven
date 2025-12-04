package ru.netology.statistic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class StatisticsServiceTest {

    @Test
    void shouldReturnMaxWhenInMiddle() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {12, 5, 8, 4, 5, 3, 8, 6, 11, 11, 12};
        long expected = 12;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMaxWhenOnlyOneElement() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {7};
        long expected = 7;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMaxWhenAtStart() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {20, 5, 8, 4};
        long expected = 20;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMaxWhenAtEnd() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {5, 8, 4, 25};
        long expected = 25;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMaxWhenAllEqual() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {10, 10, 10};
        long expected = 10;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldHandleNegativeValues() {
        StatisticsService service = new StatisticsService();
        long[] incomes = {-5, -2, -10};
        long expected = -2;
        long actual = service.findMax(incomes);
        Assertions.assertEquals(expected, actual);
    }
}