import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public CsvReadResult readTransactions(String filePath) throws IOException {

        List<Transaction> transactions = new ArrayList<>();
        List<CsvError> errors = new ArrayList<>();

        int processedRows = 0;
        int skippedRows = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            // Skip the header row
            reader.readLine();

            String line;
            int lineNumber = 1; // Header is line 1

            while ((line = reader.readLine()) != null) {

                lineNumber++;
                processedRows++;

                try {

                    String[] parts = line.split(",");

                    // Check if all required columns are present
                    if (parts.length != 5) {
                        errors.add(new CsvError(
                                lineNumber,
                                "Invalid number of columns",
                                line
                        ));
                        skippedRows++;
                        continue;
                    }

                    String transactionId = parts[0].trim();
                    String customerName = parts[1].trim();
                    double amount = Double.parseDouble(parts[2].trim());
                    String category = parts[3].trim();
                    LocalDate transactionDate = LocalDate.parse(parts[4].trim());

                    Transaction transaction = new Transaction(
                            transactionId,
                            customerName,
                            amount,
                            category,
                            transactionDate
                    );

                    transactions.add(transaction);

                } catch (NumberFormatException e) {

                    errors.add(new CsvError(
                            lineNumber,
                            "Invalid amount",
                            line
                    ));
                    skippedRows++;

                } catch (DateTimeParseException e) {

                    errors.add(new CsvError(
                            lineNumber,
                            "Invalid date",
                            line
                    ));
                    skippedRows++;

                }

            }

        }

        return new CsvReadResult(
                transactions,
                errors,
                processedRows,
                skippedRows
        );
    }
}