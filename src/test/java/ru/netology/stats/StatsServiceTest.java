package ru.netology.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class StatsServiceTest {

    private final StatsService service = new StatsService();

    @Test
    public void testSumSales() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(180, service.sumSales(sales));
    }

    @Test
    public void testAvgSales() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(15, service.avgSales(sales)); // 190 / 12 = 15 (целочисленно)
    }

    @Test
    public void testMaxSalesMonth() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(8, service.maxSalesMonth(sales)); // последний месяц с 20
    }

    @Test
    public void testMinSalesMonth() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(9, service.minSalesMonth(sales)); // месяц с 7 (индекс 8 → 9)
    }

    @Test
    public void testMonthsBelowAvg() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(5, service.monthsBelowAvg(sales)); // 8,13,7,14,14 < 15
    }

    @Test
    public void testMonthsAboveAvg() {
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        assertEquals(5, service.monthsAboveAvg(sales)); // 17,20,19,20,18 > 15 (но 15 не > 15)
    }
}