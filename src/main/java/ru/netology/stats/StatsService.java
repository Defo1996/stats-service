package ru.netology.stats;


public class StatsService {

    /**
     * Возвращает сумму всех продаж
     */

    public long sumSales(long[] sales) {
        long sum = 0;
        for (long sale : sales) {
            sum += sale;
        }
        return sum;
    }

    /**
     * Возвращает среднюю сумму продаж в месяц
     * Округляется вниз (целочисленное деление).
     */
    public long avgSales(long[] sales) {
        return sumSales(sales) / sales.length;
    }

    /**
     * Возвращает номер месяца с пиком продаж
     * Нумерация месяцев с 1-го
     */

    public int maxSalesMonth(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    /**
     * Возвращает номер месяца с минимумом продаж
     * Нумерация месяцев с 1-го
     */

    public int minSalesMonth(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    /**
     * Возвращает количество месяцев, где продажи ниже среднего
     */

    public int monthsBelowAvg(long[] sales) {
        long avg = avgSales(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < avg) {
                count++;
            }
        }
        return count;
    }

    /**
     * Возвращает кол-во месяцев, где продажи выше среднего
     */

    public int monthsAboveAvg(long[] sales) {
        long avg = avgSales(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > avg) {
                count++;
            }
        }
        return count;
    }
}
