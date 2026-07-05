
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ReportData {
    private final String inputFileName;
    private final LocalDateTime generatedAt;
    private final int processedRows;
    private final int skippedRows;
    private final List<CsvError> errors;
    private final int totalTransactions;
    private final double totalRevenue;
    private final double averageTransactionAmount;
    private final Transaction highestTransaction;
    private final Transaction lowestTransaction;
    private final Map<LocalDate, Summary> dailySummary;
    private final Map<YearMonth, Summary> monthlySummary;
    private final Map<String, Summary> categorySummary;

    public ReportData(String inputFileName,
                      int processedRows, int skippedRows, List<CsvError> errors, int totalTransactions,
                      double totalRevenue, double averageTransactionAmount, Transaction highestTransaction,
                      Transaction lowestTransaction, Map<LocalDate, Summary> dailySummary, Map<YearMonth,Summary>monthlySummary, Map<String,
                      Summary> categorySummary) {

        this.inputFileName = inputFileName;
        this.generatedAt = LocalDateTime.now();
        this.processedRows = processedRows;
        this.skippedRows = skippedRows;
        this.errors = new ArrayList<>(errors);
        this.totalTransactions = totalTransactions;
        this.totalRevenue = totalRevenue;
        this.averageTransactionAmount = averageTransactionAmount;
        this.highestTransaction = highestTransaction;
        this.lowestTransaction = lowestTransaction;
        this.dailySummary = new TreeMap<>(dailySummary);
        this.monthlySummary = new TreeMap<>(monthlySummary);
        this.categorySummary = new TreeMap<>(categorySummary);
    }

    public String getInputFileName() {
        return inputFileName;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public int getProcessedRows() {
        return processedRows;
    }

    public List<CsvError> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public int getSkippedRows() {
        return skippedRows;
    }

    public int getTotalTransactions() {
        return totalTransactions;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public double getAverageTransactionAmount() {
        return averageTransactionAmount;
    }

    public Transaction getHighestTransaction() {
        return highestTransaction;
    }

    public Transaction getLowestTransaction() {
        return lowestTransaction;
    }

    public Map<LocalDate, Summary> getDailySummary() {
        return Collections.unmodifiableMap(dailySummary);
    }
    public Map<YearMonth, Summary> getMonthlySummary(){
        return Collections.unmodifiableMap(monthlySummary);
    }

    public Map<String, Summary> getCategorySummary() {
        return Collections.unmodifiableMap(categorySummary);
    }

    @Override
    public String toString() {

            return "ReportData{" +
                    "\n  inputFileName='" + inputFileName + '\'' +
                    ",\n  generatedAt=" + generatedAt +
                    ",\n  processedRows=" + processedRows +
                    ",\n  skippedRows=" + skippedRows +
                    ",\n  totalTransactions=" + totalTransactions +
                    ",\n  totalRevenue=" + totalRevenue +
                    ",\n  averageTransactionAmount=" + averageTransactionAmount +
                    ",\n  highestTransaction=" + highestTransaction +
                    ",\n  lowestTransaction=" + lowestTransaction +
                    ",\n  dailySummary=" + dailySummary +
                    ",\n  monthlySummary=" + monthlySummary +
                    ",\n  categorySummary=" + categorySummary +
                    "\n}";
        }
    }

