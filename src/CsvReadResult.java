import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CsvReadResult {
    private final List<Transaction> transactions;
    private final List<CsvError> errors;
    private final int processedRows;
    private final int skippedRows;

    public CsvReadResult(List<Transaction> transactions, List<CsvError> errors, int processedRows, int skippedRows) {
        this.transactions = new ArrayList<>(transactions);
        this.errors = new ArrayList<>(errors);
        this.processedRows = processedRows;
        this.skippedRows = skippedRows;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public List<CsvError> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public int getProcessedRows() {
        return processedRows;
    }

    public int getSkippedRows() {
        return skippedRows;
    }

    @Override
    public String toString(){
        return "Results { "+"\n transactions: "+transactions+"\n errors: "+errors + "\n processedRows: "+processedRows+
                "\n skippedRows: "+skippedRows+"\n }";
    }

}
