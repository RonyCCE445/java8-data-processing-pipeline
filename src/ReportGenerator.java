import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class ReportGenerator {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss");

    public void generateReport(ReportData reportData, String outputFile) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            writeHeader(writer, reportData);
            writeFileProcessingSummary(writer, reportData);
            writeOverallSummary(writer, reportData);
            writeHighestTransaction(writer, reportData);
            writeLowestTransaction(writer, reportData);
            writeDailySummary(writer, reportData);
            writeMonthlySummary(writer, reportData);
            writeCategorySummary(writer, reportData);
            writeInvalidRecords(writer, reportData);

        }
    }

    private void writeHeader(BufferedWriter writer,
                             ReportData reportData) throws IOException {

        writeLine(writer, "==================================================");
        writeLine(writer, "          TRANSACTION SUMMARY REPORT");
        writeLine(writer, "==================================================");
        blankLine(writer);

        writeField(writer, "Generated At",
                reportData.getGeneratedAt().format(DATE_TIME_FORMATTER));

        writeField(writer, "Input File",
                reportData.getInputFileName());

        blankLine(writer);
    }

    private void writeFileProcessingSummary(BufferedWriter writer,
                                            ReportData reportData) throws IOException {

        writeSectionTitle(writer, "FILE PROCESSING SUMMARY");

        writeField(writer, "Processed Rows",
                String.valueOf(reportData.getProcessedRows()));

        writeField(writer, "Skipped Rows",
                String.valueOf(reportData.getSkippedRows()));

        blankLine(writer);
    }

    private void writeOverallSummary(BufferedWriter writer,
                                     ReportData reportData) throws IOException {

        writeSectionTitle(writer, "OVERALL SUMMARY");

        writeField(writer, "Total Transactions",
                String.valueOf(reportData.getTotalTransactions()));

        writeField(writer, "Total Revenue",
                formatCurrency(reportData.getTotalRevenue()));

        writeField(writer, "Average Amount",
                formatCurrency(reportData.getAverageTransactionAmount()));

        blankLine(writer);
    }

    private void writeHighestTransaction(BufferedWriter writer,
                                         ReportData reportData) throws IOException {

        writeSectionTitle(writer, "HIGHEST TRANSACTION");

        Transaction highest = reportData.getHighestTransaction();

        if (highest == null) {

            writeLine(writer, "No valid transactions found.");

        } else {

            writeField(writer, "Transaction ID",
                    highest.getTransactionId());

            writeField(writer, "Customer",
                    highest.getCustomerName());

            writeField(writer, "Category",
                    highest.getCategory());

            writeField(writer, "Amount",
                    formatCurrency(highest.getAmount()));

            writeField(writer, "Date",
                    highest.getTransactionDate().toString());

        }

        blankLine(writer);
    }

    private void writeLowestTransaction(BufferedWriter writer,
                                        ReportData reportData) throws IOException {

        writeSectionTitle(writer, "LOWEST TRANSACTION");

        Transaction lowest = reportData.getLowestTransaction();

        if (lowest == null) {

            writeLine(writer, "No valid transactions found.");

        } else {

            writeField(writer, "Transaction ID",
                    lowest.getTransactionId());

            writeField(writer, "Customer",
                    lowest.getCustomerName());

            writeField(writer, "Category",
                    lowest.getCategory());

            writeField(writer, "Amount",
                    formatCurrency(lowest.getAmount()));

            writeField(writer, "Date",
                    lowest.getTransactionDate().toString());

        }

        blankLine(writer);
    }

    private void writeDailySummary(BufferedWriter writer,
                                   ReportData reportData) throws IOException {

        writeSectionTitle(writer, "DAILY SUMMARY");

        Map<LocalDate, Summary> dailySummary = reportData.getDailySummary();

        if (dailySummary.isEmpty()) {

            writeLine(writer, "No daily summary available.");

        } else {

            for (Map.Entry<LocalDate, Summary> entry : dailySummary.entrySet()) {

                Summary summary = entry.getValue();

                writeField(writer, "Date",
                        entry.getKey().toString());

                writeField(writer, "Transactions",
                        String.valueOf(summary.getTransactionCount()));

                writeField(writer, "Revenue",
                        formatCurrency(summary.getTotalRevenue()));

                writeLine(writer,
                        "----------------------------------------");

            }

        }

        blankLine(writer);
    }

    private void writeMonthlySummary(BufferedWriter writer,
                                     ReportData reportData) throws IOException {

        writeSectionTitle(writer, "MONTHLY SUMMARY");

        Map<YearMonth, Summary> monthlySummary = reportData.getMonthlySummary();

        if (monthlySummary.isEmpty()) {

            writeLine(writer, "No monthly summary available.");

        } else {

            for (Map.Entry<YearMonth, Summary> entry : monthlySummary.entrySet()) {

                Summary summary = entry.getValue();

                writeField(writer, "Month",
                        entry.getKey().toString());

                writeField(writer, "Transactions",
                        String.valueOf(summary.getTransactionCount()));

                writeField(writer, "Revenue",
                        formatCurrency(summary.getTotalRevenue()));

                writeLine(writer,
                        "----------------------------------------");

            }

        }

        blankLine(writer);
    }

    private void writeCategorySummary(BufferedWriter writer,
                                      ReportData reportData) throws IOException {

        writeSectionTitle(writer, "CATEGORY SUMMARY");

        Map<String, Summary> categorySummary = reportData.getCategorySummary();

        if (categorySummary.isEmpty()) {

            writeLine(writer, "No category summary available.");

        } else {

            for (Map.Entry<String, Summary> entry : categorySummary.entrySet()) {

                Summary summary = entry.getValue();

                writeField(writer, "Category",
                        entry.getKey());

                writeField(writer, "Transactions",
                        String.valueOf(summary.getTransactionCount()));

                writeField(writer, "Revenue",
                        formatCurrency(summary.getTotalRevenue()));

                writeLine(writer,
                        "----------------------------------------");

            }

        }

        blankLine(writer);
    }

    private void writeInvalidRecords(BufferedWriter writer,
                                     ReportData reportData) throws IOException {

        writeSectionTitle(writer, "INVALID RECORDS");

        List<CsvError> errors = reportData.getErrors();

        if (errors.isEmpty()) {

            writeLine(writer, "No invalid records.");

        } else {

            for (CsvError error : errors) {

                writeField(writer, "Line Number",
                        String.valueOf(error.getLineNumber()));

                writeField(writer, "Reason",
                        error.getReason());

                writeField(writer, "Raw Data",
                        error.getRawData());

                writeLine(writer,
                        "----------------------------------------");

            }

        }

        blankLine(writer);
    }

    private void writeSectionTitle(BufferedWriter writer,
                                   String title) throws IOException {

        writeLine(writer, title);

        for (int i = 0; i < title.length(); i++) {
            writer.write("-");
        }

        writer.newLine();
    }

    private void writeField(BufferedWriter writer,
                            String label,
                            String value) throws IOException {

        writer.write(String.format("%-18s : %s", label, value));
        writer.newLine();
    }

    private String formatCurrency(double amount) {

        return String.format("%.2f", amount);

    }

    private void blankLine(BufferedWriter writer) throws IOException {

        writer.newLine();

    }

    private void writeLine(BufferedWriter writer,
                           String text) throws IOException {

        writer.write(text);
        writer.newLine();

    }
}