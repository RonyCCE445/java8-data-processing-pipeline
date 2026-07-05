import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class TransactionProcessor {

    public ReportData process(CsvReadResult csvReadResult, String inputFileName) {

        List<Transaction> transactions = csvReadResult.getTransactions();

        // Overall Statistics
        int totalTransactions = transactions.size();

        double totalRevenue = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        double averageTransactionAmount = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .average()
                .orElse(0.0);

        Transaction highestTransaction = transactions.stream()
                .max(Comparator.comparing(Transaction::getAmount))
                .orElse(null);

        Transaction lowestTransaction = transactions.stream()
                .min(Comparator.comparing(Transaction::getAmount))
                .orElse(null);

        // -----------------------------
        // Daily Summary
        // -----------------------------
        Map<LocalDate, List<Transaction>> dailyGroups =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getTransactionDate));

        Map<LocalDate, Summary> dailySummary = new TreeMap<>();

        for (Map.Entry<LocalDate, List<Transaction>> entry : dailyGroups.entrySet()) {

            List<Transaction> dailyTransactions = entry.getValue();

            int count = dailyTransactions.size();

            double revenue = dailyTransactions.stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();

            dailySummary.put(
                    entry.getKey(),
                    new Summary(count, revenue)
            );
        }

        // -----------------------------
        // Monthly Summary
        // -----------------------------
        Map<YearMonth, List<Transaction>> monthlyGroups =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                transaction -> YearMonth.from(transaction.getTransactionDate())
                        ));

        Map<YearMonth, Summary> monthlySummary = new TreeMap<>();

        for (Map.Entry<YearMonth, List<Transaction>> entry : monthlyGroups.entrySet()) {

            List<Transaction> monthlyTransactions = entry.getValue();

            int count = monthlyTransactions.size();

            double revenue = monthlyTransactions.stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();

            monthlySummary.put(
                    entry.getKey(),
                    new Summary(count, revenue)
            );
        }

        // -----------------------------
        // Category Summary
        // -----------------------------
        Map<String, List<Transaction>> categoryGroups =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getCategory));

        Map<String, Summary> categorySummary = new TreeMap<>();

        for (Map.Entry<String, List<Transaction>> entry : categoryGroups.entrySet()) {

            List<Transaction> categoryTransactions = entry.getValue();

            int count = categoryTransactions.size();

            double revenue = categoryTransactions.stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();

            categorySummary.put(
                    entry.getKey(),
                    new Summary(count, revenue)
            );
        }

        return new ReportData(
                inputFileName,
                csvReadResult.getProcessedRows(),
                csvReadResult.getSkippedRows(),
                csvReadResult.getErrors(),
                totalTransactions,
                totalRevenue,
                averageTransactionAmount,
                highestTransaction,
                lowestTransaction,
                dailySummary,
                monthlySummary,
                categorySummary
        );
    }
}