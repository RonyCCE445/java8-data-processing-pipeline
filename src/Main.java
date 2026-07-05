import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.println("=========================================");
            System.out.println(" Java 8 Data Processing Pipeline");
            System.out.println("=========================================");

            System.out.print("Enter CSV file path: ");
            String inputFile = scanner.nextLine();

            String outputFile = "summary_report.txt";

            // Step 1: Read CSV
            CsvReader csvReader = new CsvReader();
            CsvReadResult csvReadResult = csvReader.readTransactions(inputFile);

            // Step 2: Process Transactions
            TransactionProcessor transactionProcessor = new TransactionProcessor();
            ReportData reportData =
                    transactionProcessor.process(csvReadResult, inputFile);

            // Step 3: Generate Report
            ReportGenerator reportGenerator = new ReportGenerator();
            reportGenerator.generateReport(reportData, outputFile);

            System.out.println();
            System.out.println("=========================================");
            System.out.println(" Report generated successfully!");
            System.out.println(" Output File : " + outputFile);
            System.out.println("=========================================");

        } catch (IOException e) {

            System.out.println("Error while processing the file.");
            System.out.println(e.getMessage());

        } finally {

            scanner.close();

        }

    }

}